cmake_minimum_required(VERSION 3.22.1)
project(chmp4_native CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

add_library(hookProxy SHARED hook_proxy.cpp)
target_compile_options(hookProxy PRIVATE -O2 -fvisibility=hidden)
target_link_libraries(hookProxy log dl)

find_package(shadowhook REQUIRED CONFIG)
find_package(ffmpeg REQUIRED CONFIG)

get_filename_component(REPO_ROOT "${CMAKE_CURRENT_SOURCE_DIR}/../../../.." ABSOLUTE)
if(ANDROID_ABI STREQUAL "arm64-v8a")
    set(CAMERA_ASSET_DIR "${REPO_ROOT}/build/generated/nativeAssets/bin64")
elseif(ANDROID_ABI STREQUAL "armeabi-v7a")
    set(CAMERA_ASSET_DIR "${REPO_ROOT}/build/generated/nativeAssets/bin")
else()
    message(FATAL_ERROR "Unsupported ABI for camera runtime: ${ANDROID_ABI}")
endif()

add_library(camhook SHARED
    engine/hook.cpp
    engine/libyuv_runtime.cpp
    engine/ready_frame_cache.cpp
    engine/video2camera_ndk.cpp
    engine/video2camera_service.cpp
)
set_target_properties(camhook PROPERTIES OUTPUT_NAME CHMP4)
target_include_directories(camhook PRIVATE engine)
target_compile_options(camhook PRIVATE -O3)
target_compile_definitions(camhook PRIVATE NDEBUG)
target_link_options(camhook PRIVATE -Wl,-rpath,/data/camera)
target_link_libraries(camhook shadowhook::shadowhook log dl)

add_executable(camplayer
    engine/awesomecam_player.cpp
    engine/libyuv_runtime.cpp
    engine/video2camera_ndk.cpp
)
set_target_properties(camplayer PROPERTIES
    OUTPUT_NAME CHMP4
    RUNTIME_OUTPUT_DIRECTORY "${CAMERA_ASSET_DIR}"
)
target_include_directories(camplayer PRIVATE engine)
target_compile_options(camplayer PRIVATE -O3)
target_compile_definitions(camplayer PRIVATE NDEBUG)
target_link_options(camplayer PRIVATE -Wl,-rpath,/data/camera)
target_link_libraries(camplayer log dl android mediandk ffmpeg::ffmpeg)

add_executable(caminjector
    engine/injector.cpp
    engine/injector_main.cpp
    engine/ptrace_utils.cpp
    engine/remote_call.cpp
    engine/proc_maps.cpp
    engine/elf_parser.cpp
)
set_target_properties(caminjector PROPERTIES
    OUTPUT_NAME injector_helper
    RUNTIME_OUTPUT_DIRECTORY "${CAMERA_ASSET_DIR}"
)
target_include_directories(caminjector PRIVATE engine)
target_compile_options(caminjector PRIVATE -O2 -fno-exceptions -fno-rtti)
target_link_libraries(caminjector log dl m)
