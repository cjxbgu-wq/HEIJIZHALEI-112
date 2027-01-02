cmake_minimum_required(VERSION 3.22.1)
project(chmp4_native CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

add_library(hookProxy SHARED hook_proxy.cpp)
target_compile_options(hookProxy PRIVATE -O2 -fvisibility=hidden)
target_link_libraries(hookProxy log dl)
