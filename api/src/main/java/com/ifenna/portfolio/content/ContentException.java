package com.ifenna.portfolio.content;

/** A content file is missing or invalid. Thrown at startup so a bad file never gets deployed. */
public class ContentException extends RuntimeException {

    public ContentException(String source, String problem) {
        super(source + ": " + problem);
    }

    public ContentException(String source, String problem, Throwable cause) {
        super(source + ": " + problem, cause);
    }
}
