package com.bloggingplatformapi.application.usecases;

import com.bloggingplatformapi.domain.dto.PostRequest;
import com.bloggingplatformapi.domain.dto.PostResponse;
import com.bloggingplatformapi.domain.exceptions.PostNotFoundException;
import com.bloggingplatformapi.domain.models.Post;
import com.bloggingplatformapi.domain.repositories.DBRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdatePostUseCase {
    private final DBRepository dbRepository;

    public UpdatePostUseCase(DBRepository dbRepository) {
        this.dbRepository = dbRepository;
    }

    public PostResponse execute(String id, PostRequest request) {
        Post postDB = this.dbRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException("Post not found with id: " + id));

        postDB.setTitle(request.getTitle());
        postDB.setContent(request.getContent());
        postDB.setCategory(request.getCategory());
        postDB.setTags(request.getTags());

        Post updatedPost = this.dbRepository.save(postDB);

        return new PostResponse(updatedPost.getId(), updatedPost.getTitle(),
                updatedPost.getContent(), updatedPost.getCategory(), updatedPost.getTags(),
                updatedPost.getCreatedAt(), updatedPost.getUpdatedAt());
    }
}
