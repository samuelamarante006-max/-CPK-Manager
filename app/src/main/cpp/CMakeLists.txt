cmake_minimum_required(VERSION 3.22.1)

project("cpkmanager")

add_library(
    cpkmanager
    SHARED
    native-lib.c
)

find_library(
    log-lib
    log
)

target_link_libraries(
    cpkmanager
    ${log-lib}
)
