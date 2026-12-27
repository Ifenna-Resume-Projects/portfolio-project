package com.ifenna.portfolio.content;

/** A Markdown file split into its YAML front matter and its body. */
public record MarkdownFile(Fields fields, String body) {

    private static final String FENCE = "---\n";

    public static MarkdownFile parse(String source, String raw) {
        String text = raw.replace("\r\n", "\n");
        int end = text.indexOf("\n" + FENCE, FENCE.length() - 1);
        if (!text.startsWith(FENCE) || end < 0) {
            throw new ContentException(source, "must start with front matter between two '---' lines");
        }
        String yaml = text.substring(FENCE.length(), end + 1);
        String body = text.substring(end + 1 + FENCE.length()).strip();
        if (body.isEmpty()) {
            throw new ContentException(source, "has no text after the front matter");
        }
        return new MarkdownFile(Fields.parse(source, yaml), body);
    }
}
