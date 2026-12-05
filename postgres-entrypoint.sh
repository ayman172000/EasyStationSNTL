#!/bin/sh
set -eu

if [ -f "$PGDATA/PG_VERSION" ]; then
    # Git does not preserve the empty directories in the database snapshot.
    for directory in \
        pg_commit_ts pg_dynshmem pg_logical/mappings pg_logical/snapshots \
        pg_notify pg_replslot pg_serial pg_snapshots pg_stat pg_stat_tmp \
        pg_tblspc pg_twophase pg_wal/archive_status; do
        if [ ! -d "$PGDATA/$directory" ]; then
            printf 'Creating missing PostgreSQL directory: %s\n' "$directory" >&2
            mkdir -p -m 700 "$PGDATA/$directory"
        fi
    done
fi

exec docker-entrypoint.sh "$@"
