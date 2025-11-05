CREATE TABLE IF NOT EXISTS "transaction" (
    "transaction_id" uuid DEFAULT gen_random_uuid(),
    "hash" VARCHAR(100) NOT NULL,
    "wallet_address" VARCHAR(100) NOT NULL,
    "created_at" timestamp NOT NULL
);