package com.bloggingplatformapi.application.usecases;

import com.bloggingplatformapi.domain.exceptions.PostNotFoundException;
import com.bloggingplatformapi.domain.repositories.DBRepository;
import org.springframework.stereotype.Service;

@Service
public class DeletePostUseCase {
    private final DBRepository dbRepository;

    public DeletePostUseCase(DBRepository dbRepository) {
        this.dbRepository = dbRepository;
    }

    public void execute(String id) {
        this.dbRepository.findById(id).
                orElseThrow(() -> new PostNotFoundException("Post not found with id: " + id));

        this.dbRepository.deleteById(id);
    }
}
