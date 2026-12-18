package org.demo.studentmanagementsystem.dtos;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClassResponseDto {
    private Long id;
    private String name;
    private List<Integer> batches;
    private List<String> subjects;
}
