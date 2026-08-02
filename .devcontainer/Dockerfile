FROM mcr.microsoft.com/devcontainers/java:21

RUN apt-get update && \
    apt-get install -y \
        git \
        curl \
        wget \
        unzip \
        zip \
        vim \
        nano \
        jq \
        tree && \
    apt-get clean && \
    rm -rf /var/lib/apt/lists/*