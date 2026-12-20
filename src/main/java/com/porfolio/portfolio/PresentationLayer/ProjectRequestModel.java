package com.porfolio.portfolio.PresentationLayer;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectRequestModel {

    @NotBlank
    String name;

    String description;

    String techStack;

    String githubUrl;



}
