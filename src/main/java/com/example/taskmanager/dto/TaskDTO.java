package com.example.taskmanager.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDate dueDate;

    @JsonProperty("isCompleted")
    private boolean isCompleted;

    private Long projectId;
}

