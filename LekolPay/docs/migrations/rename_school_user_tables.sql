-- LekolPay: rename existing school-user tables without copying or deleting data.
-- Stop Spring Boot before running this script in pgAdmin against lekolpay.
-- If both old and new objects exist, PostgreSQL rejects the rename and the
-- transaction rolls back. Inspect the duplicate objects before proceeding.
BEGIN;

ALTER TABLE IF EXISTS public.school_membership RENAME TO school_user;
ALTER TABLE IF EXISTS public.membership_role RENAME TO school_user_role;

ALTER SEQUENCE IF EXISTS public.seq_school_membership RENAME TO seq_school_user;
ALTER SEQUENCE IF EXISTS public.seq_membership_role RENAME TO seq_school_user_role;

DO $$
DECLARE
    change_record record;
BEGIN
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_schema = 'public' AND table_name = 'school_user_role'
          AND column_name = 'membership_id'
    ) THEN
        ALTER TABLE public.school_user_role RENAME COLUMN membership_id TO school_user_id;
    END IF;

    FOR change_record IN
        SELECT * FROM (VALUES
            ('school_user', 'unique_membership_school_account', 'unique_school_user_account'),
            ('school_user', 'school_membership_school_fk', 'school_user_school_fk'),
            ('school_user', 'school_membership_account_fk', 'school_user_account_fk'),
            ('school_user_role', 'unique_membership_role', 'unique_school_user_role'),
            ('school_user_role', 'membership_role_membership_fk', 'school_user_role_school_user_fk')
        ) AS changes(table_name, old_name, new_name)
    LOOP
        IF EXISTS (
            SELECT 1 FROM pg_constraint
            WHERE conrelid = to_regclass('public.' || change_record.table_name)
              AND conname = change_record.old_name
        ) THEN
            EXECUTE format('ALTER TABLE public.%I RENAME CONSTRAINT %I TO %I',
                change_record.table_name, change_record.old_name, change_record.new_name);
        END IF;
    END LOOP;
END;
$$;

COMMIT;
