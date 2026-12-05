FROM postgres:16-bookworm

COPY postgres-entrypoint.sh /usr/local/bin/easy-station-postgres-entrypoint.sh
COPY seed-postgres.sh /usr/local/bin/easy-station-seed-postgres.sh
RUN sed -i 's/\r$//' /usr/local/bin/easy-station-postgres-entrypoint.sh /usr/local/bin/easy-station-seed-postgres.sh \
    && chmod 0755 /usr/local/bin/easy-station-postgres-entrypoint.sh /usr/local/bin/easy-station-seed-postgres.sh

ENTRYPOINT ["/usr/local/bin/easy-station-postgres-entrypoint.sh"]
