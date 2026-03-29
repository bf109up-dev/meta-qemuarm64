SUMMARY = "Simple Hello World Kernel Module"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://hello-mod.c;md5=68bb90680a6f87f9788f87f9788f87f9"

inherit module

SRC_URI = "file://hello-mod.c \
           file://Makefile"

S = "${WORKDIR}"

# The inherit of module.bbclass will take care of the rest.
RPROVIDES:${PN} += "kernel-module-hello-mod"
