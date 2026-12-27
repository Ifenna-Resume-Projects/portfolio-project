package com.ifenna.portfolio.project;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Repository;

import com.ifenna.portfolio.content.ContentException;
import com.ifenna.portfolio.content.ContentFiles;
import com.ifenna.portfolio.content.Link;
import com.ifenna.portfolio.content.MarkdownFile;

/** Loads every project and journal entry once, at startup. An invalid file stops the app from starting. */
@Repository
public class ProjectRepository {

    private static final Pattern SLUG = Pattern.compile("[a-z0-9]+(-[a-z0-9]+)*");
    private static final Pattern ENTRY_FILE = Pattern.compile("(\\d{4}-\\d{2}-\\d{2})-[a-z0-9-]+\\.md");
    private static final int LAST = Integer.MAX_VALUE;

    private final Map<String, Project> projects;
    private final List<JournalEntry> journal;

    public ProjectRepository(ContentFiles files) {
        this.projects = loadProjects(files);
        this.journal = loadJournal(files);
    }

    /** All projects, in display order. */
    public List<Project> findAll() {
        return List.copyOf(projects.values());
    }

    public Optional<Project> findBySlug(String slug) {
        return Optional.ofNullable(projects.get(slug));
    }

    /** All journal entries, newest first. */
    public List<JournalEntry> findJournal() {
        return journal;
    }

    private static Map<String, Project> loadProjects(ContentFiles files) {
        record Ordered(int order, Project project) {
        }
        List<Ordered> loaded = new ArrayList<>();
        files.readAll("projects", "*/project.md").forEach((path, text) -> {
            String source = "projects/" + path;
            String slug = path.substring(0, path.indexOf('/'));
            if (!SLUG.matcher(slug).matches()) {
                throw new ContentException(source, "folder name must be lowercase words joined by hyphens");
            }
            MarkdownFile file = MarkdownFile.parse(source, text);
            var fields = file.fields();
            loaded.add(new Ordered(fields.number("order", LAST), new Project(
                    slug,
                    fields.text("title"),
                    fields.text("summary"),
                    fields.texts("tags"),
                    ProjectStatus.from(source, fields.text("status")),
                    fields.objects("links", Link::from),
                    file.body())));
        });
        loaded.sort(Comparator.comparingInt(Ordered::order).thenComparing(item -> item.project().title()));

        Map<String, Project> bySlug = new LinkedHashMap<>();
        loaded.forEach(item -> bySlug.put(item.project().slug(), item.project()));
        return bySlug;
    }

    private List<JournalEntry> loadJournal(ContentFiles files) {
        List<JournalEntry> entries = new ArrayList<>();
        files.readAll("projects", "*/journal/*.md").forEach((path, text) -> {
            String source = "projects/" + path;
            String slug = path.substring(0, path.indexOf('/'));
            Project project = findBySlug(slug)
                    .orElseThrow(() -> new ContentException(source, "its project has no project.md"));
            String fileName = path.substring(path.lastIndexOf('/') + 1);
            MarkdownFile file = MarkdownFile.parse(source, text);
            entries.add(new JournalEntry(
                    slug + "-" + fileName.replace(".md", ""),
                    slug,
                    project.title(),
                    dateFrom(source, fileName),
                    file.fields().text("title"),
                    file.body()));
        });
        entries.sort(Comparator.comparing(JournalEntry::date).thenComparing(JournalEntry::id).reversed());
        return List.copyOf(entries);
    }

    private static LocalDate dateFrom(String source, String fileName) {
        Matcher matcher = ENTRY_FILE.matcher(fileName);
        if (matcher.matches()) {
            try {
                return LocalDate.parse(matcher.group(1));
            } catch (DateTimeException e) {
                throw new ContentException(source, "file name has an impossible date", e);
            }
        }
        throw new ContentException(source, "file name must look like 2026-01-31-short-title.md");
    }
}
