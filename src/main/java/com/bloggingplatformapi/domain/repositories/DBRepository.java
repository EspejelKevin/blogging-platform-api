package com.bloggingplatformapi.domain.repositories;

import com.bloggingplatformapi.domain.models.Post;

import java.util.List;
import java.util.Optional;

public interface DBRepository {
    Post save(Post post);
    List<Post> findAll();
    Optional<Post> findById(String id);
    Optional<Post> findByTitle(String title);
    Post update(Post post);
    void deleteById(String id);
}
