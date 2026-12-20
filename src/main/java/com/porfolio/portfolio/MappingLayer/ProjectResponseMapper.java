package com.porfolio.portfolio.MappingLayer;

import com.porfolio.portfolio.DataLayer.Project;
import com.porfolio.portfolio.PresentationLayer.ProjectResponseModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectResponseMapper {
    @Mappings({

            @Mapping(source = "name", target = "name"),
            @Mapping(source = "projectIdentifier.projectIdentifier", target = "projectIdentifier"),
            @Mapping(source = "description", target = "description"),
            @Mapping(source = "techStack", target = "techStack"),
            @Mapping(source = "githubUrl", target = "githubUrl")

    })
    ProjectResponseModel toResponseModel(Project project);

    List<ProjectResponseModel> entityListToResponseList(List<Project> projects);
}
