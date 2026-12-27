package com.ifenna.portfolio.project;

import java.util.List;

import com.ifenna.portfolio.content.Link;

public record Project(String slug, String title, String summary, List<String> tags, ProjectStatus status,
                      List<Link> links, String body) {

    ProjectSummary toSummary() {
        return new ProjectSummary(slug, title, summary, tags, status);
    }
}
