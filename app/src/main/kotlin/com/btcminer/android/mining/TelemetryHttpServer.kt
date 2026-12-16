package com.btcminer.android.mining

import android.os.Build
import android.os.SystemClock
import com.btcminer.android.BuildConfig
import com.btcminer.android.config.MiningConfigRepository
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean

/** Small LAN-only read-only endpoint for the SV2 monitoring bridge. */
class TelemetryHttpServer(
    private val configRepository: MiningConfigRepository,
    private val statusProvider: () -> MiningStatus,
    private val batteryTempProvider: () -> Double?,
    private val port: Int = 8088,
) {
    private val running = AtomicBoolean(false)
    private val workers = Executors.newCachedThreadPool()
    @Volatile private var serverSocket: ServerSocket? = null

    fun start() {
        if (!running.compareAndSet(false, true)) return
        workers.execute {
            try {
                ServerSocket(port).use { server ->
                    serverSocket = server
                    while (running.get()) {
                        runCatching { server.accept() }.getOrNull()?.let { socket ->
                            workers.execute { handle(socket) }
                        }
                    }
                }
            } finally {
                serverSocket = null
                running.set(false)
            }
        }
    }

    fun stop() {
        running.set(false)
        runCatching { serverSocket?.close() }
        serverSocket = null
    }

    private fun handle(socket: Socket) {
        socket.use { client ->
            client.soTimeout = 2_000
            val request = BufferedReader(InputStreamReader(client.getInputStream())).readLine() ?: return
            val path = request.split(' ').getOrNull(1) ?: "/"
            val body = when {
                path == "/" || path == "/api/v1/telemetry" -> telemetryJson().toString()
                else -> JSONObject().put("error", "not_found").toString()
            }
            val status = if (path == "/" || path == "/api/v1/telemetry") "200 OK" else "404 Not Found"
            PrintWriter(client.getOutputStream()).use { out ->
                out.print("HTTP/1.1 $status\r\n")
                out.print("Content-Type: application/json\r\n")
                out.print("Cache-Control: no-store\r\n")
                out.print("Content-Length: ${body.toByteArray(Charsets.UTF_8).size}\r\n")
                out.print("Connection: close\r\n\r\n")
                out.print(body)
                out.flush()
            }
        }
    }

    private fun telemetryJson(): JSONObject {
        val config = configRepository.getConfig()
        val status = statusProvider()
        val mining = status.state == MiningStatus.State.Mining
        val result = JSONObject()
            .put("make", "Android")
            .put("model", Build.MODEL)
            .put("firmware_version", BuildConfig.VERSION_NAME)
            .put("reported_hashrate_hs", status.hashrateHs + status.gpuHashrateHs)
            .put("average_temperature_c", batteryTempProvider())
            .put("uptime_secs", SystemClock.elapsedRealtime() / 1000L)
            .put("is_mining", mining)
            .put("worker", config.workerName)
            .put("pool_host", config.stratumUrl)
            .put("pool_port", config.stratumPort)
            .put("best_difficulty", status.bestDifficulty)
            .put("stratum_difficulty", status.stratumDifficulty)
        return result
    }
}
