package com.bloggingplatformapi.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PostRequest {
    @NotBlank(message = "title must not be empty or null")
    private String title;

    @NotBlank(message = "content must not be empty or null")
    private String content;

    @NotBlank(message = "category must not be empty or null")
    private String category;

    @NotEmpty(message = "tags must not be null and its size is greater than zero")
    private List<String> tags;
}
