package me.zaidsardi.projecttrackerapi.service;

import lombok.extern.slf4j.Slf4j;
import me.zaidsardi.projecttrackerapi.dto.ProjectResponseDTO;
import me.zaidsardi.projecttrackerapi.exception.ResourceNotFoundException;
import me.zaidsardi.projecttrackerapi.mapper.ProjectMapper;
import me.zaidsardi.projecttrackerapi.model.Project;
import me.zaidsardi.projecttrackerapi.dto.ProjectRequestDTO;
import me.zaidsardi.projecttrackerapi.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @Slf4j
public class ProjectService {
    final ProjectRepository projectRepository;
    final ProjectMapper mapper;
    public ProjectService(ProjectRepository projectRepository, ProjectMapper mapper) {
        this.projectRepository = projectRepository;
        this.mapper = mapper;
    }

    public List<ProjectResponseDTO> getProjects() {
             return projectRepository.findAll()
                     .stream().map(mapper::toDTO)
                     .toList();
    }

    public ProjectResponseDTO getProjectById(int id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("project not found"));
        return mapper.toDTO(project);
    }

    public ProjectResponseDTO addProject(ProjectRequestDTO requestDTO) {
        Project entity = mapper.toEntity(requestDTO);
        log.info("Creating new project with title: '{}'", requestDTO.title());
        Project savedEntity = projectRepository.save(entity);
        log.info("Project created successfully with ID: {}", savedEntity.getId());
         return mapper.toDTO(savedEntity);
    }

    public ProjectResponseDTO updateProject(int id, ProjectRequestDTO requestDTO) {
        log.info("Updating a project with ID: '{}'", id);
        Project existingProject = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("project not found"));
        existingProject.setTitle(requestDTO.title());
        existingProject.setTechStack(requestDTO.techStack());
        existingProject.setStatus(requestDTO.status());
        log.info("Project Updated successfully with ID: {}",id);
        return mapper.toDTO(projectRepository.save(existingProject));
    }

    public void deleteProject(int id) {
        log.info("Deleting a Project with ID: {}",id);
        if (!projectRepository.existsById(id))
             throw new ResourceNotFoundException("project not found");
        projectRepository.deleteById(id);
        log.info("Project deleted successfully with ID: {}",id);
    }

    public List<ProjectResponseDTO> searchProjects(String title) {
        return projectRepository.searchProjects(title)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }
}
