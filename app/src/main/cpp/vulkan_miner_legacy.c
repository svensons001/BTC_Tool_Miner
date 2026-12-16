/* CPU-only Vulkan stubs for armeabi-v7a/API 17.
 *
 * Android 4.2 has no Vulkan loader. Keeping these JNI entry points lets the
 * Kotlin mining engine disable GPU cleanly without putting libvulkan.so in
 * the legacy library's DT_NEEDED list.
 */
#include <jni.h>

static void clear_out(JNIEnv *env, jlongArray out) {
    if (!out || (*env)->GetArrayLength(env, out) < 2) return;
    jlong values[2] = {0, 0};
    (*env)->SetLongArrayRegion(env, out, 0, 2, values);
}

JNIEXPORT jboolean JNICALL
Java_com_btcminer_android_mining_NativeMiner_gpuShaVulkanSelftest(JNIEnv *env, jclass clazz, jint mode) {
    (void)env; (void)clazz; (void)mode;
    return JNI_FALSE;
}

JNIEXPORT void JNICALL
Java_com_btcminer_android_mining_NativeMiner_gpuRequestInterrupt(JNIEnv *env, jclass clazz) {
    (void)env; (void)clazz;
}

JNIEXPORT void JNICALL
Java_com_btcminer_android_mining_NativeMiner_gpuPipelineSessionBegin(JNIEnv *env, jclass clazz,
                                                                      jbyteArray header, jbyteArray target,
                                                                      jint localSize, jint hashes, jint mode) {
    (void)env; (void)clazz; (void)header; (void)target;
    (void)localSize; (void)hashes; (void)mode;
}

JNIEXPORT jint JNICALL
Java_com_btcminer_android_mining_NativeMiner_gpuPipelineFlush(JNIEnv *env, jclass clazz,
                                                              jlongArray out, jint maxPending) {
    (void)clazz; (void)maxPending; clear_out(env, out); return 0;
}

JNIEXPORT void JNICALL
Java_com_btcminer_android_mining_NativeMiner_gpuPipelineSessionEnd(JNIEnv *env, jclass clazz) {
    (void)env; (void)clazz;
}

JNIEXPORT jint JNICALL
Java_com_btcminer_android_mining_NativeMiner_getVulkanRuntimeEnv(JNIEnv *env, jclass clazz) {
    (void)env; (void)clazz; return -1;
}

JNIEXPORT jboolean JNICALL
Java_com_btcminer_android_mining_NativeMiner_gpuIsAvailable(JNIEnv *env, jclass clazz) {
    (void)env; (void)clazz; return JNI_FALSE;
}

JNIEXPORT jint JNICALL
Java_com_btcminer_android_mining_NativeMiner_getMaxComputeWorkGroupSize(JNIEnv *env, jclass clazz) {
    (void)env; (void)clazz; return 0;
}

JNIEXPORT jint JNICALL
Java_com_btcminer_android_mining_NativeMiner_getMaxGpuLocalSizeX(JNIEnv *env, jclass clazz) {
    (void)env; (void)clazz; return 0;
}

JNIEXPORT jint JNICALL
Java_com_btcminer_android_mining_NativeMiner_getMaxComputeWorkGroupCount(JNIEnv *env, jclass clazz) {
    (void)env; (void)clazz; return 0;
}

JNIEXPORT jstring JNICALL
Java_com_btcminer_android_mining_NativeMiner_getVulkanGpuInfo(JNIEnv *env, jclass clazz) {
    (void)clazz; return (*env)->NewStringUTF(env, "|");
}

JNIEXPORT jboolean JNICALL
Java_com_btcminer_android_mining_NativeMiner_gpuPipelineReady(JNIEnv *env, jclass clazz,
                                                              jint localSize, jint hashes, jint mode) {
    (void)env; (void)clazz; (void)localSize; (void)hashes; (void)mode; return JNI_FALSE;
}

JNIEXPORT void JNICALL
Java_com_btcminer_android_mining_NativeMiner_gpuScanNoncesInto(JNIEnv *env, jclass clazz,
                                                               jbyteArray header, jint start, jint end,
                                                               jbyteArray target, jint localSize, jint hashes,
                                                               jint mode, jlongArray out) {
    (void)clazz; (void)header; (void)start; (void)end; (void)target;
    (void)localSize; (void)hashes; (void)mode; clear_out(env, out);
}
