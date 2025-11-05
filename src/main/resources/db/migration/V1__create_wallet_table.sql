CREATE TABLE IF NOT EXISTS "wallet" (
    "id" uuid DEFAULT gen_random_uuid(),
    "address" VARCHAR(100) NOT NULL,
    "balance" bigint,
    "received" bigint,
    "sent" bigint,
    "number_of_transactions" bigint,
    "last_sync" timestamp,
    "sync_status" VARCHAR(50),
    "created_at" timestamp NOT NULL
);