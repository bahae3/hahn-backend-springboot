package com.example.taskmanager.service;

import com.example.taskmanager.dto.ProjectDTO;
import com.example.taskmanager.entity.Project;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.User;
import com.example.taskmanager.repository.ProjectRepository;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProjectService {


    @Autowired
    ProjectRepository projectRepository;

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    UserRepository userRepository;

    public List<ProjectDTO> getAllProjects(Long userId) {
        List<Project> projects = projectRepository.findByUser_Id(userId);
        return projects.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public ProjectDTO getProjectById(Long id, Long userId) {
        Project project = projectRepository.findByIdAndUser_Id(id, userId)
                .orElseThrow(() -> new RuntimeException("Project not found or access denied"));
        return convertToDTO(project);
    }

    public ProjectDTO createProject(ProjectDTO projectDTO, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Project project = new Project();
        project.setTitle(projectDTO.getTitle());
        project.setDescription(projectDTO.getDescription());
        project.setUser(user);

        Project savedProject = projectRepository.save(project);
        return convertToDTO(savedProject);
    }

    public ProjectDTO updateProject(Long id, ProjectDTO projectDTO, Long userId) {
        Project project = projectRepository.findByIdAndUser_Id(id, userId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        project.setTitle(projectDTO.getTitle());
        project.setDescription(projectDTO.getDescription());

        Project updatedProject = projectRepository.save(project);
        return convertToDTO(updatedProject);
    }

    public void deleteProject(Long id, Long userId) {
        Project project = projectRepository.findByIdAndUser_Id(id, userId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        taskRepository.deleteByProject_Id(id);
        projectRepository.delete(project);
    }

    private ProjectDTO convertToDTO(Project project) {
        ProjectDTO dto = new ProjectDTO();
        dto.setId(project.getId());
        dto.setTitle(project.getTitle());
        dto.setDescription(project.getDescription());
        dto.setCreatedAt(project.getCreatedAt());
        
        // Calculate progress
        List<Task> tasks = taskRepository.findByProject_Id(project.getId());
        if (tasks.isEmpty()) {
            dto.setProgressPercentage(0.0);
        } else {
            long completedCount = tasks.stream().filter(Task::isCompleted).count();
            double progress = ((double) completedCount / tasks.size()) * 100;
            dto.setProgressPercentage(progress);
        }
        
        return dto;
    }
}
