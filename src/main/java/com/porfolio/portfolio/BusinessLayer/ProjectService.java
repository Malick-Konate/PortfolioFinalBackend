package com.porfolio.portfolio.BusinessLayer;

import com.porfolio.portfolio.PresentationLayer.ProjectRequestModel;
import com.porfolio.portfolio.PresentationLayer.ProjectResponseModel;

import java.util.List;

public interface ProjectService {

    List<ProjectResponseModel> getAllProjects();

    ProjectResponseModel getProjectById(String identifier);

    void deleteProject(String identifier);

    ProjectResponseModel createProject(ProjectRequestModel requestModel);

    ProjectResponseModel updateProject(String identifier, ProjectRequestModel requestModel);
}
