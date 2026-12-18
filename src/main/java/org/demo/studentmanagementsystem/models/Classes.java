package org.demo.studentmanagementsystem.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Classes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ElementCollection
    @CollectionTable(name = "class_subjects", joinColumns = @JoinColumn(name = "class_id"))
    @Column(name = "subject")
    private List<String> subjects = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "class_batches", joinColumns = @JoinColumn(name = "class_id"))
    @Column(name = "batch")
    private List<Integer> batches = new ArrayList<>();

    @OneToMany(mappedBy = "studentClass")
    private List<Students> students = new ArrayList<>();

    @OneToMany(mappedBy = "teacherClass")
    private List<Teachers> teachers = new ArrayList<>();
}
