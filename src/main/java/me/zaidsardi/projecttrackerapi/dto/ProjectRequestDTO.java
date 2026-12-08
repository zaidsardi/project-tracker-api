package me.zaidsardi.projecttrackerapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import me.zaidsardi.projecttrackerapi.model.ProjectStatus;

public record ProjectRequestDTO(@NotBlank(message = "the title is required") String title,
                                @NotBlank(message = "the tech stack is required") String techStack,
                                @NotNull(message = "the status is required") ProjectStatus status){}