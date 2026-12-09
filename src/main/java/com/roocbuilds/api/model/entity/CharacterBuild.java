package com.roocbuilds.api.model.entity;

import com.roocbuilds.api.model.dto.CharacterBuildRequestDTO;
import com.roocbuilds.api.model.enums.BuildType;
import com.roocbuilds.api.model.enums.JobClass;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jdk.jfr.BooleanFlag;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Table(name="character_builds")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CharacterBuild {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, length = 100)
    private String author;

    @Enumerated(EnumType.STRING)
    @Column(name = "job_class", nullable = false)
    private JobClass jobClass;

    @Enumerated(EnumType.STRING)
    @Column(name="build_type", nullable = false)
    private BuildType buildType;

    @Column(nullable = false)
    private Integer votes = 0;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDate createdAt;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(nullable = true, length = 100)
    private String language;

    @Column(nullable = true, length = 100)
    private String server;

    @Column(name= "is_video", nullable = true)
    private Boolean isVideo;

    public CharacterBuild(CharacterBuildRequestDTO dto){
        this.title = dto.title();
        this.author = dto.author();
        this.jobClass = dto.jobClass();
        this.buildType = dto.buildType();
        this.content = dto.content();
        this.language = dto.language();
        this.server = dto.server();
        this.isVideo = dto.isVideo();
    }
}
