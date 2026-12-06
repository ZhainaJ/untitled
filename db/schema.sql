-- Tables used by the console app (PostgreSQL).
CREATE TABLE IF NOT EXISTS users_socialmedia (
    id       SERIAL       PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    email    VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS posts_socialmedia (
    id      SERIAL  PRIMARY KEY,
    content TEXT    NOT NULL,
    likes   INT     NOT NULL DEFAULT 0 CHECK (likes >= 0),
    user_id INT     NOT NULL REFERENCES users_socialmedia (id) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS ix_posts_user ON posts_socialmedia (user_id);
