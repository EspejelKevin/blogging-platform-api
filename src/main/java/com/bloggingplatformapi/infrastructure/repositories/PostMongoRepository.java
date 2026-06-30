package com.bloggingplatformapi.infrastructure.repositories;

import com.bloggingplatformapi.domain.models.Post;
import com.bloggingplatformapi.domain.repositories.DBRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PostMongoRepository implements DBRepository {
    private final MongoDBRepository mongoDBRepository;

    public PostMongoRepository(MongoDBRepository mongoDBRepository) {
        this.mongoDBRepository = mongoDBRepository;
    }

    @Override
    public Post save(Post post) {
        return this.mongoDBRepository.save(post);
    }

    @Override
    public List<Post> findAll() {
        return this.mongoDBRepository.findAll();
    }

    @Override
    public Optional<Post> findById(String id) {
        return this.mongoDBRepository.findById(id);
    }

    @Override
    public Optional<Post> findByTitle(String title) {
        return this.mongoDBRepository.findByTitle(title);
    }

    @Override
    public Post update(Post post) {
        return this.mongoDBRepository.save(post);
    }

    @Override
    public void deleteById(String id) {
        this.mongoDBRepository.deleteById(id);
    }
}
