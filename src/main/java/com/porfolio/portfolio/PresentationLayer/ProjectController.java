package com.porfolio.portfolio.PresentationLayer;

import com.porfolio.portfolio.BusinessLayer.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

     @Autowired
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseModel>> getAll() {
        return ResponseEntity.status(HttpStatus.OK).body(projectService.getAllProjects());
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponseModel> getOne(@PathVariable String projectId) {
        return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectById(projectId));
    }

    @PostMapping
    public ResponseEntity<ProjectResponseModel> create(@Valid @RequestBody ProjectRequestModel requestModel) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(projectService.createProject(requestModel));
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectResponseModel> update(@PathVariable String projectId,
                                                       @Valid @RequestBody ProjectRequestModel requestModel) {
        return ResponseEntity.status(HttpStatus.OK).body(projectService.updateProject(projectId, requestModel));
    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> delete(@PathVariable String projectId) {
        projectService.deleteProject(projectId);
        return ResponseEntity.noContent().build();
    }
}