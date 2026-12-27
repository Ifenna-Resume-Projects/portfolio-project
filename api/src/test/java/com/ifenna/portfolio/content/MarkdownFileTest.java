package com.ifenna.portfolio.content;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class MarkdownFileTest {

    @Test
    void splitsFrontMatterFromBody() {
        MarkdownFile file = MarkdownFile.parse("a.md", "---\ntitle: Hi\n---\nText\n\n---\n\nMore\n");

        assertThat(file.fields().text("title")).isEqualTo("Hi");
        assertThat(file.body()).isEqualTo("Text\n\n---\n\nMore");
    }

    @Test
    void acceptsWindowsLineEndings() {
        assertThat(MarkdownFile.parse("a.md", "---\r\ntitle: Hi\r\n---\r\nText").body()).isEqualTo("Text");
    }

    @Test
    void rejectsMissingFrontMatter() {
        assertThatThrownBy(() -> MarkdownFile.parse("a.md", "Just text"))
                .isInstanceOf(ContentException.class).hasMessageContaining("a.md");
    }

    @Test
    void rejectsInvalidYaml() {
        assertThatThrownBy(() -> MarkdownFile.parse("a.md", "---\ntitle: [oops\n---\nText"))
                .isInstanceOf(ContentException.class).hasMessageContaining("invalid YAML");
    }

    @Test
    void rejectsUnsafeLinks() {
        Fields link = Fields.parse("a.md", "{label: Bad, url: 'javascript:alert(1)'}");
        assertThatThrownBy(() -> Link.from(link)).isInstanceOf(ContentException.class);
    }
}
