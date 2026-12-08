package dev.taskflow.task;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service 
@Transactional(readOnly = true)
public class ProjectService {
    
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<ProjectResponse> findAll() { //hides the findAll() problem query count.
        return projectRepository.findAll(Sort.by("id")).stream().map(ProjectResponse::from).toList();
    }

    public List<ProjectResponse> findAllWithTasks() {
        return projectRepository.findAllWithTasks(Sort.by("id")).stream().map(ProjectResponse::from).toList();
    }
}
