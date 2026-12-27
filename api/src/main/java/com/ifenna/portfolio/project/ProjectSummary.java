package com.ifenna.portfolio.project;

import java.util.List;

public record ProjectSummary(String slug, String title, String summary, List<String> tags, ProjectStatus status) {
}
