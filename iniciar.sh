#!/usr/bin/env bash
set -e
cd -- "$(dirname -- "$0")"
if [ -f .env.local ]; then
    set -a
    . ./.env.local
    set +a
fi
if [ -z "${DB_PASSWORD:-}" ]; then
    echo 'Configura DB_PASSWORD en .env.local usando .env.example como referencia.' >&2
    exit 1
fi
if [ -d /usr/lib/jvm/java-21-openjdk-amd64 ]; then
    export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
    export PATH="$JAVA_HOME/bin:$PATH"
fi
exec bash ./mvnw spring-boot:run "$@"
