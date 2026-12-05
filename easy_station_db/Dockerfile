FROM postgres:16-bookworm

COPY postgres-entrypoint.sh /usr/local/bin/easy-station-postgres-entrypoint.sh
RUN sed -i 's/\r$//' /usr/local/bin/easy-station-postgres-entrypoint.sh \
    && chmod 0755 /usr/local/bin/easy-station-postgres-entrypoint.sh

ENTRYPOINT ["/usr/local/bin/easy-station-postgres-entrypoint.sh"]
