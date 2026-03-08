SUMMARY = "Python library for AWS Cognito authentication"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://PKG-INFO;beginline=8;endline=8;md5=7145f7cdd263359b62d342a02f005515"
SRC_URI = "https://files.pythonhosted.org/packages/17/e7/1c9d428ce92e21f44f3778e1d4c505b4cc41165ef3d10e7b2c21e68cf719/warrant-0.6.1.tar.gz"
SRC_URI[sha256sum] = "749bde7f775c077a64edfe21464654e0a39fc93dd76e27d5d2a61997b6dcaa0a"

inherit pypi setuptools3

DEPENDS = "python3-setuptools"
DEPENDS += "python3-setuptools-native"

RDEPENDS:${PN} += " \
    python3-requests \
    python3-six \
    python3-boto3 \
    python3-python-jose \
    python3-envs \
"

S = "${WORKDIR}/warrant-0.6.1"

# Fix the setup.py to work with newer pip versions
do_configure:prepend() {
    # Replace the outdated pip.req import with a more modern approach
    sed -i "s/from pip.req import parse_requirements/from setuptools import setup, find_packages/" ${S}/setup.py
    
    # Create a new setup.py file with fixed requirements
    cat > ${S}/setup.py << EOF
from setuptools import setup, find_packages

setup(
    name='warrant',
    version='0.6.1',
    description='Python class to integrate Boto3\'s Cognito client so it is easy to login users. With SRP support.',
    author='Brian Jinwright',
    author_email='opensource@capless.io',
    url='https://github.com/capless/warrant',
    packages=find_packages(),
    install_requires=[
        'boto3>=1.17.51',
        'envs>=0.3.0',
        'python-jose>=1.3.2',
        'requests>=2.13.0',
    ],
    keywords='aws,cognito,api,gateway,capless',
    classifiers=[
        'Programming Language :: Python :: 2.7',
        'Programming Language :: Python :: 3.6',
        'Topic :: Software Development :: Libraries :: Python Modules',
        'Environment :: Web Environment',
    ]
)
EOF
}
