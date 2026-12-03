package me.zaidsardi.projecttrackerapi.dto;

import jakarta.validation.constraints.NotNull;
import me.zaidsardi.projecttrackerapi.model.ProjectStatus;

public record ProjectRequestDTO(@NotNull String title, @NotNull String techStack,@NotNull ProjectStatus status){}