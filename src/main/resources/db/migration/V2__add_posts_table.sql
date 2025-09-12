CREATE TABLE posts (
    id SERIAL PRIMARY KEY,
    user_id SERIAL NOT NULL,
    content TEXT NOT NULL,
    CONSTRAINT fk_user FOREIGN KEY(user_id) REFERENCES users(id)
)