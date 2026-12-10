package com.roocbuilds.api.controller;

import com.roocbuilds.api.model.dto.CharacterBuildFilter;
import com.roocbuilds.api.model.dto.CharacterBuildRequestDTO;
import com.roocbuilds.api.model.dto.CharacterBuildResponseDTO;
import com.roocbuilds.api.model.enums.BuildType;
import com.roocbuilds.api.model.enums.JobClass;
import com.roocbuilds.api.service.ICharacterBuildService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/builds")
@RequiredArgsConstructor
public class CharacterBuildController {

    private final ICharacterBuildService buildService;

    @Value("${admin.admin.token}")
    private String secretAdminToken;


    @GetMapping("")
    public ResponseEntity<Page<CharacterBuildResponseDTO>> getAllBuildCharacter(
            @RequestParam(required = false)JobClass jobClass,
            @RequestParam(required = false) BuildType buildType,
            @RequestParam(required = false) String language,
            @RequestParam(required = false) String server,
            @RequestParam(required = false) Boolean isVideo,
            @RequestParam(defaultValue = "0") int page){
        CharacterBuildFilter filter = new CharacterBuildFilter(jobClass, buildType, language, server, isVideo);

        return ResponseEntity.status(HttpStatus.OK).body(buildService.getAllBuildCharacter(filter, page, 10));

    }

    @GetMapping("/{id}")
    public ResponseEntity<CharacterBuildResponseDTO> getOneBuildCharacter(@PathVariable Long id){

        CharacterBuildResponseDTO response = buildService.getOneBuildCharacter(id);

        if (response == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @PostMapping("")
    public ResponseEntity<CharacterBuildResponseDTO> createBuild
            (@Valid @RequestBody CharacterBuildRequestDTO requestDTO) {

        // Delegamos la lógica al servicio
        CharacterBuildResponseDTO response = buildService.createBuild(requestDTO);

        // Devolvemos el código 201 (Created) y el objeto creado
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/vote/{id}")
    public ResponseEntity<Integer> patchVote(@PathVariable Long id) {

        CharacterBuildResponseDTO build = buildService.getOneBuildCharacter(id);

        if (build == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Integer newTotalVotes = buildService.patchVote(id);
        return ResponseEntity.ok(newTotalVotes);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBuild(@PathVariable Long id,
                                            @RequestHeader(value="X-Admin-Token", required = true) String token) {

        if (!token.equals(secretAdminToken)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        CharacterBuildResponseDTO build = buildService.getOneBuildCharacter(id);
        if (build == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        buildService.deleteBuild(id);
        return ResponseEntity.noContent().build();

    }

    @DeleteMapping("")
    public ResponseEntity<Void> deleteAllBuild(
            @RequestHeader(value="X-Admin-Token", required = true) String token) {

        if (!token.equals(secretAdminToken)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        List<CharacterBuildResponseDTO> buildList = buildService.getAllBuildCharacter();
        if (buildList.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        buildService.deleteAllBuilds();
        return ResponseEntity.noContent().build();

    }
}
