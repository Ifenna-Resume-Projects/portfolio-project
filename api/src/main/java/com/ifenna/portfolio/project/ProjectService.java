package com.ifenna.portfolio.project;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class ProjectService {

    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    /** Project summaries, limited to one tag (ignoring case) unless {@code tag} is null or blank. */
    public List<ProjectSummary> getProjects(String tag) {
        return repository.findAll().stream()
                .filter(project -> tag == null || tag.isBlank()
                        || project.tags().stream().anyMatch(tag.strip()::equalsIgnoreCase))
                .map(Project::toSummary)
                .toList();
    }

    public Optional<Project> getProject(String slug) {
        return repository.findBySlug(slug);
    }

    public List<JournalEntry> getJournal() {
        return repository.findJournal();
    }

    /** One project's entries, or empty if there is no such project. */
    public Optional<List<JournalEntry>> getJournal(String slug) {
        return repository.findBySlug(slug).map(project -> repository.findJournal().stream()
                .filter(entry -> entry.projectSlug().equals(slug))
                .toList());
    }
}
