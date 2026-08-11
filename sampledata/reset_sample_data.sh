#!/bin/bash

set -e

MIGRATION_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

docker exec -i postgres psql -U postgres -d future-retail -f /dev/stdin < "$MIGRATION_DIR/01-permissions.sql" && \
docker exec -i postgres psql -U postgres -d future-retail -f /dev/stdin < "$MIGRATION_DIR/02-roles.sql" && \
docker exec -i postgres psql -U postgres -d future-retail -f /dev/stdin < "$MIGRATION_DIR/03-users.sql" && \
docker exec -i postgres psql -U postgres -d future-retail -f /dev/stdin < "$MIGRATION_DIR/04-identities.sql" && \
echo "All migrations completed successfully!"
