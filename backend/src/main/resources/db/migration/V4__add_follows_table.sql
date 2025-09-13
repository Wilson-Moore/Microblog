CREATE TABLE follows (
    id SERIAL PRIMARY KEY,
    user_id INT NOT NULL,
    following_id INT NOT NULL,
    followed_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_user_like FOREIGN KEY(user_id) REFERENCES users(id),
    CONSTRAINT fk_followed_like FOREIGN KEY(following_id) REFERENCES users(id),
    CONSTRAINT unique_following UNIQUE(user_id, following_id)
)