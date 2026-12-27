package com.ifenna.portfolio.content;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.error.YAMLException;

/** Reads typed values out of parsed YAML and names the file and field when one is wrong. */
public record Fields(String source, Map<?, ?> values) {

    public static Fields parse(String source, String yaml) {
        LoaderOptions options = new LoaderOptions();
        options.setAllowDuplicateKeys(false);
        try {
            Object parsed = new Yaml(new SafeConstructor(options)).load(yaml);
            if (parsed instanceof Map<?, ?> map) {
                return new Fields(source, map);
            }
        } catch (YAMLException e) {
            throw new ContentException(source, "invalid YAML", e);
        }
        throw new ContentException(source, "expected YAML fields");
    }

    public String text(String name) {
        Object value = values.get(name);
        if (value == null || value instanceof Map || value instanceof List || value.toString().isBlank()) {
            throw new ContentException(source, "missing required field '" + name + "'");
        }
        return value.toString().strip();
    }

    public int number(String name, int fallback) {
        Object value = values.get(name);
        if (value == null) {
            return fallback;
        }
        if (value instanceof Integer number) {
            return number;
        }
        throw new ContentException(source, "'" + name + "' must be a whole number");
    }

    /** A required, non-empty list of plain values. */
    public List<String> texts(String name) {
        List<?> list = list(name);
        if (list.isEmpty()) {
            throw new ContentException(source, "missing required field '" + name + "'");
        }
        return list.stream().map(item -> {
            if (item == null || item instanceof Map || item instanceof List || item.toString().isBlank()) {
                throw new ContentException(source, "'" + name + "' must contain only text");
            }
            return item.toString().strip();
        }).toList();
    }

    /** A list of nested objects. Empty when the field is absent. */
    public <T> List<T> objects(String name, Function<Fields, T> mapper) {
        return list(name).stream().map(item -> {
            if (item instanceof Map<?, ?> map) {
                return mapper.apply(new Fields(source + " (" + name + ")", map));
            }
            throw new ContentException(source, "each item in '" + name + "' must have named fields");
        }).toList();
    }

    private List<?> list(String name) {
        Object value = values.get(name);
        if (value == null) {
            return List.of();
        }
        if (value instanceof List<?> list) {
            return list;
        }
        throw new ContentException(source, "'" + name + "' must be a list");
    }
}
