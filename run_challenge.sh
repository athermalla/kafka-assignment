#!/bin/bash
# Start Docker Compose
docker-compose up -d

# Wait for Kafka brokers to be ready
echo "Waiting 10 seconds for Kafka brokers..."
sleep 10

# Produce 1000 messages
docker-compose run --rm producer

# Run MirrorMaker replication
docker-compose run --rm mirror

# Simulate log truncation / topic reset manually if needed
# docker exec -it kafka-pr kafka-topics --delete --topic commit-log --bootstrap-server kafka-pr:9092
# docker exec -it kafka-pr kafka-topics --create --topic commit-log --partitions 1 --replication-factor 1 --config retention.ms=60000 --bootstrap-server kafka-pr:9092
