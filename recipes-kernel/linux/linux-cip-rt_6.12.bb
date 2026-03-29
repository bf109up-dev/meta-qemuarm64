SUMMARY = "Linux CIP Real-Time kernel for QEMU ARM64"
SECTION = "kernel"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

inherit kernel

# CIP-RT 6.12.57-cip13
# Commit Hash: b3b7da3e4cc2c45898146ce9f79147f0ae820e4c
SRCREV = "b3b7da3e4cc2c45898146ce9f79147f0ae820e4c"
LINUX_VERSION = "6.12.57"
LINUX_VERSION_EXTENSION = "-cip13-rt"

FILESEXTRAPATHS:prepend := "${THISDIR}/builtin:"

SRC_URI = "git://gitlab.com/cip-project/cip-kernel/linux-cip.git;protocol=https;branch=linux-6.12.y-cip \
           file://defconfig \
           file://0001-add-i2c-dummy-driver.patch"

S = "${WORKDIR}/git"

# Meta-data for kernel configuration
KBUILD_DEFCONFIG:qemuarm64 = "defconfig"
KCONFIG_MODE = "--alldefconfig"

COMPATIBLE_MACHINE = "qemuarm64"
