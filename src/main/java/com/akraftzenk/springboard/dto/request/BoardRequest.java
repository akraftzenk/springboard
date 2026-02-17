package com.akraftzenk.springboard.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;

@Data
public class BoardRequest {
    @NotBlank(message = "Board name is required.")
    private String name;
}
