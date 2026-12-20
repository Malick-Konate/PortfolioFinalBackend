package com.porfolio.portfolio.MappingLayer;

import com.porfolio.portfolio.DataLayer.Project;
import com.porfolio.portfolio.DataLayer.ProjectIdentifier;
import com.porfolio.portfolio.PresentationLayer.ProjectRequestModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ProjectRequestMapper {
    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(source = "requestModel.description", target = "description"),
            @Mapping(source = "requestModel.techStack", target = "techStack"),
            @Mapping(source = "requestModel.name", target = "name"),
            @Mapping(source = "requestModel.githubUrl", target = "githubUrl"),
            @Mapping(expression = "java(projectIdentifier)", target = "projectIdentifier")



    })
    Project toEntity(ProjectRequestModel requestModel, ProjectIdentifier projectIdentifier);
}
