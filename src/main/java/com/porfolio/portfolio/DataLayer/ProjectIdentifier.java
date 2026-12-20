package com.porfolio.portfolio.DataLayer;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;

import java.util.UUID;

@Embeddable
@Getter
public class ProjectIdentifier {
    @Column(name = "project_id")
    private String projectIdentifier;

    public ProjectIdentifier(){
        this.projectIdentifier = UUID.randomUUID().toString();
    }

    public ProjectIdentifier(String projectIdentifier){
        this.projectIdentifier = projectIdentifier;
    }
}
