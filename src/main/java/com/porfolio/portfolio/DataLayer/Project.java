package com.porfolio.portfolio.DataLayer;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Project")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private ProjectIdentifier projectIdentifier;

    @NotBlank
    @Column(name = "name")
    private String name;

    @Column(length = 2000, name = "description")
    private String description;

    @Column(name = "techStack")
    private String techStack;   // e.g. "Java, Spring Boot, PostgreSQL"

    @Column(name = "githubUrl")
    private String githubUrl;
}
