
CREATE TABLE public.users
(
    id          BIGSERIAL PRIMARY KEY,
    last_name   VARCHAR(100) NOT NULL,
    first_name  VARCHAR(100) NOT NULL,
    middle_name VARCHAR(100)
);


CREATE TABLE public.qr_codes
(
    id         BIGSERIAL PRIMARY KEY,
    user_id    BIGINT    NOT NULL,
    code       UUID      NOT NULL UNIQUE,
    used       BOOLEAN   NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    used_at    TIMESTAMP,

    CONSTRAINT chk_qr_codes_used_at
        CHECK (
            (used = FALSE AND used_at IS NULL)
                OR
            (used = TRUE AND used_at IS NOT NULL)
            ),

    CONSTRAINT fk_qr_user
        FOREIGN KEY (user_id)
            REFERENCES public.users (id)
            ON DELETE CASCADE
);


CREATE UNIQUE INDEX uq_qr_codes_active_user
    ON public.qr_codes (user_id) WHERE used = FALSE;
