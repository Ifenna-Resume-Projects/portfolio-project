package com.ifenna.portfolio.project;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/api/projects")
    public List<ProjectSummary> getProjects(@RequestParam(required = false) String tag) {
        return projectService.getProjects(tag);
    }

    @GetMapping("/api/projects/{slug}")
    public Project getProject(@PathVariable String slug) {
        return projectService.getProject(slug).orElseThrow(() -> notFound(slug));
    }

    @GetMapping("/api/projects/{slug}/journal")
    public List<JournalEntry> getProjectJournal(@PathVariable String slug) {
        return projectService.getJournal(slug).orElseThrow(() -> notFound(slug));
    }

    @GetMapping("/api/journal")
    public List<JournalEntry> getJournal() {
        return projectService.getJournal();
    }

    private static ResponseStatusException notFound(String slug) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "No project named '" + slug + "'");
    }
}
