package com.roocbuilds.api.model.dto;

import com.roocbuilds.api.model.enums.BuildType;
import com.roocbuilds.api.model.enums.JobClass;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record CharacterBuildRequestDTO(
        @NotBlank(message = "The title is required")
        @Size(max = 100, message = "The title cannot exceed 100 characters")
        String title,
        @NotBlank(message = "The author is required")
        String author,
        @NotNull(message = "You must specify the job class")
        JobClass jobClass,
        @NotNull(message = "You must specify the build type")
        BuildType buildType,
        @NotBlank(message = "The build content cannot be  empty")
        String content,
        @NotBlank(message = "Language is required")
        String language,
        @NotBlank(message = "Server is required")
        String server,
        @NotNull(message = "isVideo is required")
        Boolean isVideo) {
}
