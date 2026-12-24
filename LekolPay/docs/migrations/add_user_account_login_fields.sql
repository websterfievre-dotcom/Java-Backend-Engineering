-- Run against the lekolpay database before restarting Spring Boot.
-- Existing accounts keep their data; tokens are initially null.
BEGIN;

ALTER TABLE IF EXISTS public.user_account
    ADD COLUMN IF NOT EXISTS session_token_hash VARCHAR(64),
    ADD COLUMN IF NOT EXISTS refresh_token_hash VARCHAR(64),
    ADD COLUMN IF NOT EXISTS failed_login_attempts INTEGER NOT NULL DEFAULT 0,
    ADD COLUMN IF NOT EXISTS locked_until TIMESTAMPTZ;

COMMIT;
