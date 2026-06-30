package com.bloggingplatformapi.infrastructure.routes;

import com.bloggingplatformapi.application.usecases.*;
import com.bloggingplatformapi.domain.dto.PostRequest;
import com.bloggingplatformapi.domain.dto.PostResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class PostController {
    private final CreatePostUseCase createPostUseCase;
    private final GetPostsUseCase getPostsUseCase;
    private final GetPostUseCase getPostUseCase;
    private final UpdatePostUseCase updatePostUseCase;
    private final DeletePostUseCase deletePostUseCase;

    public PostController(CreatePostUseCase createPostUseCase, GetPostUseCase getPostUseCase,
                          GetPostsUseCase getPostsUseCase, UpdatePostUseCase updatePostUseCase,
                          DeletePostUseCase deletePostUseCase) {
        this.createPostUseCase = createPostUseCase;
        this.getPostsUseCase = getPostsUseCase;
        this.getPostUseCase = getPostUseCase;
        this.updatePostUseCase = updatePostUseCase;
        this.deletePostUseCase = deletePostUseCase;
    }

    @PostMapping("/posts")
    public ResponseEntity<PostResponse> create(@Valid @RequestBody PostRequest request) {
        PostResponse response = this.createPostUseCase.execute(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/posts")
    public ResponseEntity<List<PostResponse>> getPosts(@RequestParam(name = "term", required = false,
            defaultValue = "") String term) {
        List<PostResponse> response = this.getPostsUseCase.execute(term);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<PostResponse> getPost(@PathVariable String id) {
        PostResponse response = this.getPostUseCase.execute(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/posts/{id}")
    public ResponseEntity<PostResponse> updatePost(@PathVariable String id, @Valid @RequestBody PostRequest request) {
        PostResponse response = this.updatePostUseCase.execute(id, request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<PostResponse> deletePost(@PathVariable String id) {
        this.deletePostUseCase.execute(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
