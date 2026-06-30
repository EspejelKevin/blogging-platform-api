package com.bloggingplatformapi.application.usecases;

import com.bloggingplatformapi.domain.dto.PostResponse;
import com.bloggingplatformapi.domain.repositories.DBRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetPostsUseCase {
    private final DBRepository dbRepository;

    public GetPostsUseCase(DBRepository dbRepository) {
        this.dbRepository  = dbRepository;
    }

    public List<PostResponse> execute(String term) {
        return this.dbRepository.findAll().stream()
                .filter(postDB -> {
                    return postDB.getTitle().toLowerCase().contains(term) ||
                            postDB.getContent().toLowerCase().contains(term) ||
                            postDB.getCategory().toLowerCase().contains(term);

                })
                .map(postDB -> {
                    return new PostResponse(postDB.getId(), postDB.getTitle(),
                            postDB.getContent(), postDB.getCategory(), postDB.getTags(),
                            postDB.getCreatedAt(), postDB.getUpdatedAt());
                })
                .toList();
    }
}
