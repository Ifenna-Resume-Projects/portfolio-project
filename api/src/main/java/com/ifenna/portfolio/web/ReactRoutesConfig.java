package com.ifenna.portfolio.web;

import java.io.IOException;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

/**
 * Serves the built React app. A page such as /projects/x exists only in React Router, so refreshing it
 * must return index.html. Unknown API paths and missing files still return 404.
 */
@Configuration
public class ReactRoutesConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/")
                .resourceChain(true)
                .addResolver(new PathResourceResolver() {
                    @Override
                    protected Resource getResource(String path, Resource location) throws IOException {
                        Resource file = super.getResource(path, location);
                        return file == null && isReactRoute(path) ? super.getResource("index.html", location) : file;
                    }
                });
    }

    private static boolean isReactRoute(String path) {
        return !path.startsWith("api/") && !path.startsWith("actuator/") && !path.contains(".");
    }
}
