package com.porfolio.portfolio.PresentationLayer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectResponseModel {
    String projectIdentifier;
    String name;

    String description;

    String techStack;

    String githubUrl;
}
