#!/bin/sh
set -eu
umask 077

seed_dir=/seed
volume_dir=/var/lib/postgresql/data
data_dir=$volume_dir/pgdata
pending_dir=$volume_dir/.pgdata-import-in-progress

if [ -e "$data_dir" ]; then
    if [ ! -f "$data_dir/PG_VERSION" ] || [ ! -s "$data_dir/global/pg_control" ]; then
        echo "Existing PostgreSQL volume is incomplete; inspect it before proceeding." >&2
        exit 1
    fi
    version=$(tr -d '\r\n' < "$data_dir/PG_VERSION")
    if [ "$version" != "$PG_MAJOR" ]; then
        echo "Existing PostgreSQL volume has an incompatible major version." >&2
        exit 1
    fi
    echo "Using existing PostgreSQL volume; the snapshot will not be imported again."
    exit 0
fi

if [ -e "$pending_dir" ]; then
    echo "A PostgreSQL import is incomplete; inspect the volume before retrying." >&2
    exit 1
fi

existing=$(find "$volume_dir" -mindepth 1 -maxdepth 1 -print -quit)
if [ -n "$existing" ]; then
    echo "PostgreSQL volume contains unexpected data; nothing was overwritten." >&2
    exit 1
fi

if [ ! -r "$seed_dir/PG_VERSION" ] || [ ! -s "$seed_dir/global/pg_control" ]; then
    echo "The PostgreSQL snapshot in conf/pg_data is missing or incomplete." >&2
    exit 1
fi

version=$(tr -d '\r\n' < "$seed_dir/PG_VERSION")
if [ "$version" != "$PG_MAJOR" ]; then
    echo "The PostgreSQL snapshot has an incompatible major version." >&2
    exit 1
fi

special=$(find "$seed_dir" ! -type d ! -type f -print -quit)
if [ -n "$special" ]; then
    echo "The PostgreSQL snapshot contains a link or special file and cannot be imported automatically." >&2
    exit 1
fi

if ! mkdir "$pending_dir"; then
    echo "Another PostgreSQL import is running or needs inspection." >&2
    exit 1
fi

echo "Importing the PostgreSQL snapshot into the Docker volume."
cp -R "$seed_dir/." "$pending_dir/"
find "$pending_dir" -type d -exec chmod 700 {} +
find "$pending_dir" -type f -exec chmod 600 {} +
chown -R postgres:postgres "$pending_dir"
mv "$pending_dir" "$data_dir"
echo "PostgreSQL snapshot imported; subsequent changes stay in the Docker volume."
