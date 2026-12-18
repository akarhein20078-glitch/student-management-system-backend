package org.demo.studentmanagementsystem.dtos;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClassRequestDto {
    @NotBlank(message = "Class name is required")
    private String name;

    @NotEmpty(message = "Batch list cannot be empty")
    private List<@NotNull @Positive Integer> batches;

    @NotEmpty(message = "Subject list cannot be empty")
    private List<@NotBlank String> subjects;
}
