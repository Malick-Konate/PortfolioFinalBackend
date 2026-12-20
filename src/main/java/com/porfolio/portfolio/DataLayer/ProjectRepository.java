package com.porfolio.portfolio.DataLayer;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Project findByProjectIdentifier_ProjectIdentifier(String projectIdentifierProjectIdentifier);
}
