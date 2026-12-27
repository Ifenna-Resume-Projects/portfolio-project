package com.ifenna.portfolio.content;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

/** Finds and reads files under the content folder, on disk or inside the jar. */
@Component
public class ContentFiles {

    private final PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
    private final String location;

    public ContentFiles(@Value("${portfolio.content-location}") String location) {
        this.location = location;
    }

    public String read(String path) {
        return read(path, resolver.getResource(location + "/" + path));
    }

    /** Text of every matching file, keyed by its path from {@code folder} and sorted by that path. */
    public Map<String, String> readAll(String folder, String pattern) {
        Map<String, String> files = new TreeMap<>();
        try {
            for (Resource resource : resolver.getResources(location + "/" + folder + "/" + pattern)) {
                String url = URLDecoder.decode(resource.getURL().toString(), StandardCharsets.UTF_8);
                String marker = "/" + folder + "/";
                String path = url.substring(url.lastIndexOf(marker) + marker.length());
                files.put(path, read(folder + "/" + path, resource));
            }
        } catch (IOException e) {
            throw new ContentException(folder, "could not be read", e);
        }
        return files;
    }

    private String read(String path, Resource resource) {
        try {
            return resource.getContentAsString(StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ContentException(path, "could not be read", e);
        }
    }
}
