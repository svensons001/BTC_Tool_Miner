# Reads SPV_FILE (SPIR-V binary) and writes OUT_FILE (C header with byte array).
# Required: SPV_FILE, OUT_FILE
# Optional: ARRAY_NAME (default g_miner_spv), HEADER_GUARD (default MINER_SPV_H)
if(NOT DEFINED ARRAY_NAME)
    set(ARRAY_NAME "g_miner_spv")
endif()
if(NOT DEFINED HEADER_GUARD)
    set(HEADER_GUARD "MINER_SPV_H")
endif()

file(READ "${SPV_FILE}" SPV_DATA HEX)
string(LENGTH "${SPV_DATA}" SPV_HEX_LEN)
math(EXPR SPV_BYTE_LEN "${SPV_HEX_LEN} / 2")

# Convert the complete hex stream in one regex pass. The previous byte-by-byte
# CMake loop became prohibitively slow for the 0.5 MB Vulkan shader blobs.
string(REGEX REPLACE "([0-9A-Fa-f][0-9A-Fa-f])" "0x\\1, " OUT_LINES "${SPV_DATA}")
string(REGEX REPLACE ", $" "" OUT_LINES "${OUT_LINES}")

set(LEN_NAME "${ARRAY_NAME}_len")
set(CONTENT "/* Auto-generated from ${SPV_FILE} - do not edit */\n#ifndef ${HEADER_GUARD}\n#define ${HEADER_GUARD}\nstatic const unsigned char ${ARRAY_NAME}[] = {\n${OUT_LINES}};\nstatic const unsigned int ${LEN_NAME} = ${SPV_BYTE_LEN};\n#endif\n")
file(WRITE "${OUT_FILE}" "${CONTENT}")
