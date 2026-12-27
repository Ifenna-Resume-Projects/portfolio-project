package com.ifenna.portfolio.project;

import java.time.LocalDate;

public record JournalEntry(String id, String projectSlug, String projectTitle, LocalDate date, String title,
                           String body) {
}
