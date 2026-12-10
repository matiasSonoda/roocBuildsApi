package com.roocbuilds.api.repository.specification;

import com.roocbuilds.api.model.dto.CharacterBuildFilter;
import com.roocbuilds.api.model.entity.CharacterBuild;
import org.springframework.data.jpa.domain.Specification;

public class CharacterBuildSpecifications {

    public static Specification<CharacterBuild> buildSpecification(CharacterBuildFilter filter){
        Specification<CharacterBuild> spec = Specification.unrestricted();

        if (filter.jobClass() != null) {
            spec = spec.and((root, query, builder)
                    -> builder.equal(root.get("jobClass"), filter.jobClass()));
        }

        if (filter.buildType() != null) {
            spec = spec.and((root,query,builder)
            -> builder.equal(root.get("buildType"), filter.buildType()));
        }

        if (filter.language() != null && !filter.language().isBlank()) {
            spec = spec.and((root,query, builder)
            -> builder.equal(root.get("language"), filter.language()));
        }

        if (filter.server() != null && !filter.server().isBlank()) {
            spec = spec.and((root,query,builder)
            -> builder.equal(root.get("server"), filter.server()));
        }

        if (filter.isVideo() != null) {
            spec = spec.and((root,query,builder)
            -> builder.equal(root.get("isVideo"), filter.isVideo()));
        }

        return spec;
    }
}
