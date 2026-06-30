package com.bloggingplatformapi.infrastructure.repositories;

import com.bloggingplatformapi.domain.models.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface MongoDBRepository extends MongoRepository<Post, String> {
    Optional<Post> findByTitle(String title);
}
