package com.ifenna.portfolio.content;

public record Link(String label, String url) {

    public static Link from(Fields fields) {
        String url = fields.text("url");
        if (!url.startsWith("https://") && !url.startsWith("mailto:")) {
            throw new ContentException(fields.source(), "'url' must start with https:// or mailto:");
        }
        return new Link(fields.text("label"), url);
    }
}
