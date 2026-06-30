package com.bloggingplatformapi.application.usecases;

import com.bloggingplatformapi.domain.dto.PostRequest;
import com.bloggingplatformapi.domain.dto.PostResponse;
import com.bloggingplatformapi.domain.exceptions.PostAlreadyExistsException;
import com.bloggingplatformapi.domain.models.Post;
import com.bloggingplatformapi.domain.repositories.DBRepository;
import org.springframework.stereotype.Service;

@Service
public class CreatePostUseCase {
    private final DBRepository dbRepository;

    public CreatePostUseCase(DBRepository dbRepository) {
        this.dbRepository = dbRepository;
    }

    public PostResponse execute(PostRequest post) {
        String title = post.getTitle();

        this.dbRepository.findByTitle(title)
                .ifPresent(postDB -> {
                    throw new PostAlreadyExistsException("Post already exists with title: " + title);
                });

        Post newPost = new Post(post.getTitle(), post.getContent(), post.getCategory(), post.getTags());
        newPost = this.dbRepository.save(newPost);

        return new PostResponse(newPost.getId(), newPost.getTitle(),
                newPost.getContent(), newPost.getCategory(), newPost.getTags(),
                newPost.getCreatedAt(), newPost.getUpdatedAt());
    }
}
