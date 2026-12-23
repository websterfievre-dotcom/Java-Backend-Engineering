-- Stop Spring Boot before running in pgAdmin against lekolpay.
-- Run rename_school_user_tables.sql first if the old school membership tables exist.
BEGIN;

DO $$
DECLARE
    change_record record;
BEGIN
    IF to_regclass('public.school_membership') IS NOT NULL THEN
        RAISE EXCEPTION 'Run rename_school_user_tables.sql first';
    END IF;

    FOR change_record IN
        SELECT * FROM (VALUES
            ('people', 'membership_id', 'school_user_id'),
            ('teaching_assignment', 'teacher_membership_id', 'teacher_school_user_id'),
            ('guardian_access', 'membership_id', 'school_user_id'),
            ('audit_event', 'actor_membership_id', 'actor_school_user_id')
        ) AS changes(table_name, old_name, new_name)
    LOOP
        IF EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public'
              AND table_name = change_record.table_name
              AND column_name = change_record.old_name
        ) THEN
            EXECUTE format('ALTER TABLE public.%I RENAME COLUMN %I TO %I',
                change_record.table_name, change_record.old_name, change_record.new_name);
        END IF;
    END LOOP;

    IF to_regclass('public.people') IS NOT NULL
        AND to_regclass('public.school_user') IS NOT NULL
        AND EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'people'
              AND column_name = 'school_user_id'
        )
    THEN
        IF EXISTS (
            SELECT 1 FROM public.people p
            JOIN public.school_user su ON su.id = p.school_user_id
            WHERE p.school_id <> su.school_id
        ) THEN
            RAISE EXCEPTION 'Existing person and school user belong to different schools';
        END IF;

        IF NOT EXISTS (
            SELECT 1 FROM pg_constraint
            WHERE conrelid = to_regclass('public.people')
              AND conname = 'people_school_user_fk'
        ) THEN
            ALTER TABLE public.people ADD CONSTRAINT people_school_user_fk
                FOREIGN KEY (school_user_id) REFERENCES public.school_user(id);
        END IF;
    END IF;
END;
$$;

COMMIT;
