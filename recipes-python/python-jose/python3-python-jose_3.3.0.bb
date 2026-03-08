SUMMARY = "JOSE implementation in Python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1b2f485d31051eb5916a93212174c041"
SRC_URI = "https://files.pythonhosted.org/packages/e4/19/b2c86504116dc5f0635d29f802da858404d77d930a25633d2e86a64a35b3/python-jose-3.3.0.tar.gz"
SRC_URI[sha256sum] = "55779b5e6ad599c6336191246e95eb2293a9ddebd555f796a65f838f07e5d78a"

inherit pypi setuptools3

DEPENDS = "python3-setuptools"
DEPENDS += "python3-setuptools-native"
DEPENDS += "python3-pytest-runner-native"

RDEPENDS:${PN} += " \
    python3-cryptography \
    python3-ecdsa \
    python3-pycryptodome \
    python3-six \
"

S = "${WORKDIR}/python-jose-3.3.0"

# Skip the pytest-runner setup requirement
SETUPTOOLS_SETUP_ARGS += "--skip-build-deps"
