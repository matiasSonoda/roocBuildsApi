package com.roocbuilds.api.model.dto;

import com.roocbuilds.api.model.entity.CharacterBuild;
import com.roocbuilds.api.model.enums.BuildType;
import com.roocbuilds.api.model.enums.JobClass;

import java.time.LocalDate;

public record CharacterBuildResponseDTO(
        Long id,
        String title,
        String author,
        JobClass jobClass,
        BuildType buildType,
        Integer votes,
        String content,
        LocalDate createdAt,
        String language,
        String server,
        Boolean isVideo
) {
    public CharacterBuildResponseDTO(CharacterBuild build) {
        this(
                build.getId(),
                build.getTitle(),
                build.getAuthor(),
                build.getJobClass(),
                build.getBuildType(),
                build.getVotes(),
                build.getContent(),
                build.getCreatedAt(),
                build.getLanguage(),
                build.getServer(),
                build.getIsVideo()
        );
    }
}
