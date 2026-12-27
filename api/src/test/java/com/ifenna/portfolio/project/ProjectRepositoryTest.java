package com.ifenna.portfolio.project;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.ifenna.portfolio.content.ContentException;
import com.ifenna.portfolio.content.ContentFiles;

class ProjectRepositoryTest {

    private static final String VALID = """
            ---
            title: %s
            summary: S
            tags: [Java]
            status: shipped
            order: %d
            ---
            Body
            """;

    @TempDir
    Path content;

    @Test
    void ordersProjectsAndSortsJournalNewestFirst() throws IOException {
        write("projects/second/project.md", VALID.formatted("Second", 2));
        write("projects/first/project.md", VALID.formatted("First", 1));
        write("projects/first/journal/2026-01-01-old.md", "---\ntitle: Old\n---\nText");
        write("projects/second/journal/2026-02-01-new.md", "---\ntitle: New\n---\nText");

        ProjectRepository repository = load();

        assertThat(repository.findAll()).extracting(Project::slug).containsExactly("first", "second");
        assertThat(repository.findJournal()).extracting(JournalEntry::title).containsExactly("New", "Old");
        assertThat(repository.findJournal().getFirst().projectTitle()).isEqualTo("Second");
    }

    @Test
    void failsWhenARequiredFieldIsMissing() throws IOException {
        write("projects/broken/project.md", VALID.formatted("Broken", 1).replace("summary: S\n", ""));

        assertThatThrownBy(this::load).isInstanceOf(ContentException.class)
                .hasMessageContaining("projects/broken/project.md").hasMessageContaining("summary");
    }

    @Test
    void failsOnAnUnknownStatus() throws IOException {
        write("projects/broken/project.md", VALID.formatted("Broken", 1).replace("shipped", "done"));

        assertThatThrownBy(this::load).isInstanceOf(ContentException.class).hasMessageContaining("done");
    }

    @Test
    void failsWhenAJournalFileHasNoDate() throws IOException {
        write("projects/ok/project.md", VALID.formatted("Ok", 1));
        write("projects/ok/journal/notes.md", "---\ntitle: T\n---\nText");

        assertThatThrownBy(this::load).isInstanceOf(ContentException.class).hasMessageContaining("notes.md");
    }

    @Test
    void failsWhenAJournalHasNoProject() throws IOException {
        write("projects/lost/journal/2026-01-01-a.md", "---\ntitle: T\n---\nText");

        assertThatThrownBy(this::load).isInstanceOf(ContentException.class).hasMessageContaining("no project.md");
    }

    private ProjectRepository load() {
        return new ProjectRepository(new ContentFiles("file:" + content));
    }

    private void write(String path, String text) throws IOException {
        Path file = content.resolve(path);
        Files.createDirectories(file.getParent());
        Files.writeString(file, text);
    }
}
