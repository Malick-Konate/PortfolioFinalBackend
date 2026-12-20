package com.porfolio.portfolio.BusinessLayer;

import com.porfolio.portfolio.DataLayer.Project;
import com.porfolio.portfolio.DataLayer.ProjectIdentifier;
import com.porfolio.portfolio.DataLayer.ProjectRepository;
import com.porfolio.portfolio.Exceptions.Exception.InvalidInputException;
import com.porfolio.portfolio.Exceptions.Exception.ProjectNotFoundException;
import com.porfolio.portfolio.MappingLayer.ProjectRequestMapper;
import com.porfolio.portfolio.MappingLayer.ProjectResponseMapper;
import com.porfolio.portfolio.PresentationLayer.ProjectRequestModel;
import com.porfolio.portfolio.PresentationLayer.ProjectResponseModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository repository;

    private final ProjectRequestMapper requestMapper;

    private final ProjectResponseMapper responseMapper;

    public ProjectServiceImpl(ProjectRepository repository, ProjectRequestMapper requestMapper, ProjectResponseMapper responseMapper) {
        this.repository = repository;
        this.requestMapper = requestMapper;
        this.responseMapper = responseMapper;
    }


    @Override
    public List<ProjectResponseModel> getAllProjects() {
        return responseMapper.entityListToResponseList(repository.findAll());
    }

    @Override
    public ProjectResponseModel getProjectById(String identifier) {
        Project found = repository.findByProjectIdentifier_ProjectIdentifier(identifier);

        if (found == null)
            throw new ProjectNotFoundException("the project is not found: " + identifier);

        return responseMapper.toResponseModel(found);
    }

    @Override
    public void deleteProject(String identifier) {
        Project found = repository.findByProjectIdentifier_ProjectIdentifier(identifier);

        if (found == null)
            throw new ProjectNotFoundException("the project is not found: " + identifier);
        repository.delete(found);
    }

    @Override
    public ProjectResponseModel createProject(ProjectRequestModel requestModel) {
        if (requestModel == null)
            throw new InvalidInputException("the project cannot be null. Try again");

        Project project = requestMapper.toEntity(requestModel, new ProjectIdentifier());
        Project saved = repository.save(project);

        return responseMapper.toResponseModel(saved);
    }

    @Override
    public ProjectResponseModel updateProject(String identifier, ProjectRequestModel requestModel) {
        Project found = repository.findByProjectIdentifier_ProjectIdentifier(identifier);

        if (found == null)
            throw new ProjectNotFoundException("the project is not found: " + identifier);

        found.setName(requestModel.getName());
        found.setDescription(requestModel.getDescription());
        found.setGithubUrl(requestModel.getGithubUrl());
        found.setTechStack(requestModel.getTechStack());

        Project updatedProject = repository.save(found);
        return responseMapper.toResponseModel(updatedProject);
    }
}
