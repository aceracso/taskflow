package dev.taskflow.task;

import java.util.List;

public record ProjectResponse(long id, String name, List<TaskResponse> tasks) {

    static ProjectResponse from(Project project) {
        return new ProjectResponse(project.id(), project.name(), project.tasks().stream().map(TaskResponse::from).toList());
    }
    
}
