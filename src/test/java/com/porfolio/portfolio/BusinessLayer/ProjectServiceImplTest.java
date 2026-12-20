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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjectServiceImplTest {

    private static final String ID = "abc-123";

    @Mock
    private ProjectRepository repository;

    @Mock
    private ProjectRequestMapper requestMapper;

    @Mock
    private ProjectResponseMapper responseMapper;

    @InjectMocks
    private ProjectServiceImpl service;

    @Test
    void getAllProjects_returnsMappedList() {
        List<Project> entities = List.of(new Project());
        List<ProjectResponseModel> expected = List.of(new ProjectResponseModel());
        when(repository.findAll()).thenReturn(entities);
        when(responseMapper.entityListToResponseList(entities)).thenReturn(expected);

        List<ProjectResponseModel> result = service.getAllProjects();

        assertSame(expected, result);
    }

    @Test
    void getProjectById_whenFound_returnsResponse() {
        Project entity = new Project();
        ProjectResponseModel response = new ProjectResponseModel();
        when(repository.findByProjectIdentifier_ProjectIdentifier(ID)).thenReturn(entity);
        when(responseMapper.toResponseModel(entity)).thenReturn(response);

        assertSame(response, service.getProjectById(ID));
    }

    @Test
    void getProjectById_whenMissing_throwsNotFound() {
        when(repository.findByProjectIdentifier_ProjectIdentifier(ID)).thenReturn(null);

        assertThrows(ProjectNotFoundException.class, () -> service.getProjectById(ID));
    }

    @Test
    void createProject_savesAndReturnsResponse() {
        ProjectRequestModel request = new ProjectRequestModel();
        request.setName("New project");
        Project mapped = new Project();
        Project saved = new Project();
        ProjectResponseModel response = new ProjectResponseModel();

        when(requestMapper.toEntity(eq(request), any(ProjectIdentifier.class))).thenReturn(mapped);
        when(repository.save(mapped)).thenReturn(saved);
        when(responseMapper.toResponseModel(saved)).thenReturn(response);

        ProjectResponseModel result = service.createProject(request);

        assertSame(response, result);
        verify(repository).save(mapped);
    }

    @Test
    void createProject_withNull_throwsInvalidInput() {
        assertThrows(InvalidInputException.class, () -> service.createProject(null));

        verify(repository, never()).save(any());
    }

    @Test
    void updateProject_whenFound_updatesFields() {
        Project existing = new Project();
        existing.setName("Old name");

        ProjectRequestModel request = new ProjectRequestModel();
        request.setName("New name");
        request.setDescription("New description");
        request.setTechStack("Java");
        request.setGithubUrl("https://github.com/me/repo");

        ProjectResponseModel response = new ProjectResponseModel();
        when(repository.findByProjectIdentifier_ProjectIdentifier(ID)).thenReturn(existing);
        when(repository.save(existing)).thenReturn(existing);
        when(responseMapper.toResponseModel(existing)).thenReturn(response);

        ProjectResponseModel result = service.updateProject(ID, request);

        assertSame(response, result);
        assertEquals("New name", existing.getName());
        assertEquals("New description", existing.getDescription());
        assertEquals("Java", existing.getTechStack());
        assertEquals("https://github.com/me/repo", existing.getGithubUrl());
    }

    @Test
    void updateProject_whenMissing_throwsNotFound() {
        when(repository.findByProjectIdentifier_ProjectIdentifier(ID)).thenReturn(null);

        assertThrows(ProjectNotFoundException.class,
                () -> service.updateProject(ID, new ProjectRequestModel()));

        verify(repository, never()).save(any());
    }

    @Test
    void deleteProject_whenFound_deletesIt() {
        Project entity = new Project();
        when(repository.findByProjectIdentifier_ProjectIdentifier(ID)).thenReturn(entity);

        service.deleteProject(ID);

        verify(repository).delete(entity);
    }

    @Test
    void deleteProject_whenMissing_throwsNotFound() {
        when(repository.findByProjectIdentifier_ProjectIdentifier(ID)).thenReturn(null);

        assertThrows(ProjectNotFoundException.class, () -> service.deleteProject(ID));

        verify(repository, never()).delete(any());
    }
}