# shedlock-demo

Demo project to test [ShedLock](https://github.com/lukas-krecan/ShedLock) with Redis as the lock provider, built with Kotlin and Spring Boot.

The domain is an e-commerce shopping cart used purely as a realistic context — the focus is on the distributed lock behavior.

## What this demonstrates

In a multi-instance deployment, scheduled jobs can execute concurrently across nodes. ShedLock solves this by acquiring a distributed lock before each execution, ensuring only one instance runs the job at a time.

This project configures ShedLock with a Redis lock provider and wires it to a `@Scheduled` job that cleans up abandoned carts every minute.

## How it works

```
CartCleanUpJob  ─── @Scheduled (every minute)
                ─── @SchedulerLock (lockAtMostFor=30s, lockAtLeastFor=10s)
                    │
                    ├── CartCleanUpService.markAbandonedCarts()
                    │     Marks ACTIVE carts not updated in the last 1 min as ABANDONED
                    │
                    └── CartCleanUpService.deleteAbandonedCarts()
                          Deletes ABANDONED carts that have been abandoned for 1+ min
```

The lock is stored in Redis under the key `cartClenUpJob`. While the lock is held, any other instance that fires the same job skips execution.

## Stack

- Kotlin 2.3 / Java 25
- Spring Boot 4.0
- ShedLock 7.0 (`shedlock-spring` + `shedlock-provider-redis-spring`)
- PostgreSQL 16 (cart data)
- Redis 7 (distributed lock)

## Running locally

**1. Start infrastructure**

```bash
docker compose up -d
```

This brings up PostgreSQL on `:5432` and Redis on `:6379`.

**2. Run the application**

```bash
./gradlew bootRun
```

The app starts on `http://localhost:8080`. Hibernate will create the `carts` table automatically (`ddl-auto=update`).

## API

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/carts/{userId}/items` | Add an item to the cart |
| `GET` | `/carts/{userId}` | Get the user's cart |
| `DELETE` | `/carts/{userId}/items/{itemId}` | Remove an item |
| `POST` | `/carts/{userId}/checkout` | Check out the cart |

Sample requests are available in [`requests/`](requests/).

## Observing the lock

Run two application instances on different ports and watch the logs. Only one instance will log `Starting cart cleanup job` per minute — the other will silently skip due to the lock.

```bash
# Instance 1
./gradlew bootRun

# Instance 2
SERVER_PORT=8081 ./gradlew bootRun
```

To inspect the lock directly in Redis:

```bash
docker exec -it abandoned-cart-redis redis-cli keys "shedlock*"
```
