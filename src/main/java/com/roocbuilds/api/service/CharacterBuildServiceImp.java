package com.roocbuilds.api.service;

import com.roocbuilds.api.model.dto.CharacterBuildFilter;
import com.roocbuilds.api.model.dto.CharacterBuildRequestDTO;
import com.roocbuilds.api.model.dto.CharacterBuildResponseDTO;
import com.roocbuilds.api.model.entity.CharacterBuild;
import com.roocbuilds.api.repository.ICharacterBuildRepository;
import com.roocbuilds.api.repository.specification.CharacterBuildSpecifications;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CharacterBuildServiceImp implements  ICharacterBuildService{

    private final ICharacterBuildRepository buildRepository;



    public List<CharacterBuildResponseDTO> getAllBuildCharacter(){

        return buildRepository.findAll().stream()
                .map(CharacterBuildResponseDTO::new)
                .toList();

    }

    @Override
    @Transactional(readOnly = true)
    public Page<CharacterBuildResponseDTO> getAllBuildCharacter(CharacterBuildFilter filter, int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC,"votes","id"));

        Specification<CharacterBuild> spec = CharacterBuildSpecifications.buildSpecification(filter);

        Page<CharacterBuild> builds =  buildRepository.findAll(spec, pageable);

        return builds.map(CharacterBuildResponseDTO::new);
    }

    @Override
    public CharacterBuildResponseDTO getOneBuildCharacter(Long id) {
        CharacterBuild foundBuild =  buildRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("The build with ID " + id + " does not exist")
        );
        return new CharacterBuildResponseDTO(foundBuild);
    }

    @Override
    public void deleteAllBuilds() {
        buildRepository.deleteAll();
    }

    public CharacterBuildResponseDTO createBuild( CharacterBuildRequestDTO requestDTO) {
        CharacterBuild characterBuild = new CharacterBuild(requestDTO);

        CharacterBuild saveBuild = buildRepository.save(characterBuild);

        return new CharacterBuildResponseDTO(saveBuild);
    }

    @Override
    public void deleteBuild(Long id) {
        buildRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Integer patchVote(Long id) {
        CharacterBuild build = buildRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("The build with ID " + id + "does not exist"));

        build.setVotes(build.getVotes() + 1);
        buildRepository.save(build);
        return build.getVotes();
    }
}
