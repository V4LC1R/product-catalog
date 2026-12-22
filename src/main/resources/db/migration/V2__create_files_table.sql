CREATE TYPE file_status AS ENUM (
    'TEMP',
    'UPLOADED',
    'CONFIRMED',
    'REMOVED',
    'FAILED'
);

CREATE TABLE public.files (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    original_name VARCHAR(255) NOT NULL,
    mime_type VARCHAR(150) NOT NULL,
    size BIGINT NOT NULL,
    kind  VARCHAR(255) NOT NULL,
    kind_id UUID,
    status file_status NOT NULL DEFAULT 'TEMP',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);