CREATE TABLE likes (
    id SERIAL PRIMARY KEY,
    user_id INT NOT NULL,
    post_id INT NOT NULL,
    liked_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_user_like FOREIGN KEY(user_id) REFERENCES users(id),
    CONSTRAINT fk_post_like FOREIGN KEY(post_id) REFERENCES posts(id),
    CONSTRAINT unique_user_like_per_post UNIQUE(user_id, post_id)
)