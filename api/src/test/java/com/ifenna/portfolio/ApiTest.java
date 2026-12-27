package com.ifenna.portfolio;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.empty;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

/** Runs against the real files in /content, so a broken content file fails the build. */
@SpringBootTest
@AutoConfigureMockMvc
class ApiTest {

    @Autowired
    MockMvc mvc;

    @Test
    void navigationMatchesTheContract() throws Exception {
        mvc.perform(get("/api/navigation")).andExpect(status().isOk()).andExpect(content().json("""
                [{"label":"Home","path":"/"},
                 {"label":"Projects","path":"/projects"},
                 {"label":"Journal","path":"/journal"}]
                """));
    }

    @Test
    void profileLoads() throws Exception {
        mvc.perform(get("/api/profile")).andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ifenna Ekwunife"));
    }

    @Test
    void projectsCanBeFilteredByTagIgnoringCase() throws Exception {
        mvc.perform(get("/api/projects").param("tag", "java")).andExpect(status().isOk())
                .andExpect(jsonPath("$", not(empty())))
                .andExpect(jsonPath("$[*].tags", everyItem(hasItem("Java"))))
                .andExpect(jsonPath("$[0].status").value("shipped"));
    }

    @Test
    void projectAndJournalLoad() throws Exception {
        mvc.perform(get("/api/projects/portfolio")).andExpect(status().isOk())
                .andExpect(jsonPath("$.body").isNotEmpty());
        mvc.perform(get("/api/projects/portfolio/journal")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].date").isString());
        mvc.perform(get("/api/journal")).andExpect(status().isOk());
    }

    @Test
    void unknownProjectsAndApiPathsAre404() throws Exception {
        mvc.perform(get("/api/projects/nope")).andExpect(status().isNotFound());
        mvc.perform(get("/api/projects/nope/journal")).andExpect(status().isNotFound());
        mvc.perform(get("/api/nope")).andExpect(status().isNotFound());
        mvc.perform(get("/missing.js")).andExpect(status().isNotFound());
    }

    @Test
    void reactRoutesReturnTheApp() throws Exception {
        mvc.perform(get("/projects/portfolio")).andExpect(status().isOk())
                .andExpect(content().string(containsString("test index")));
    }
}
