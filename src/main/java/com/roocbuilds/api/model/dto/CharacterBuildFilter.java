package com.roocbuilds.api.model.dto;

import com.roocbuilds.api.model.enums.BuildType;
import com.roocbuilds.api.model.enums.JobClass;

public record CharacterBuildFilter (
        JobClass jobClass,
        BuildType buildType,
        String language,
        String server,
        Boolean isVideo
) {

}
