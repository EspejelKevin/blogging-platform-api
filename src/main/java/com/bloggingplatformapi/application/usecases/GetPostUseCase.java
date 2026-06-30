package com.bloggingplatformapi.application.usecases;

import com.bloggingplatformapi.domain.dto.PostResponse;
import com.bloggingplatformapi.domain.exceptions.PostNotFoundException;
import com.bloggingplatformapi.domain.models.Post;
import com.bloggingplatformapi.domain.repositories.DBRepository;
import org.springframework.stereotype.Service;

@Service
public class GetPostUseCase {
    private final DBRepository dbRepository;

    public GetPostUseCase(DBRepository dbRepository) {
        this.dbRepository = dbRepository;
    }

    public PostResponse execute(String id) {
        Post postDB = this.dbRepository.findById(id).
                orElseThrow(() -> new PostNotFoundException("Post not found with id: " + id));

        return new PostResponse(postDB.getId(), postDB.getTitle(),
                postDB.getContent(), postDB.getCategory(), postDB.getTags(),
                postDB.getCreatedAt(), postDB.getUpdatedAt());
    }
}
