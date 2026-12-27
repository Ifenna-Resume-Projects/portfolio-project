package com.ifenna.portfolio.profile;

import java.util.List;

import com.ifenna.portfolio.content.Fields;
import com.ifenna.portfolio.content.Link;

public record Profile(String name, String headline, String bio, List<Link> links, List<SkillGroup> skills,
                      List<Job> experience, List<Study> education) {

    public record SkillGroup(String name, List<String> items) {
    }

    public record Job(String organization, String role, String location, String period, List<String> highlights) {
    }

    public record Study(String school, String program, String location, String period) {
    }

    static Profile from(Fields fields) {
        return new Profile(
                fields.text("name"),
                fields.text("headline"),
                fields.text("bio"),
                fields.objects("links", Link::from),
                fields.objects("skills", skill -> new SkillGroup(skill.text("name"), skill.texts("items"))),
                fields.objects("experience", job -> new Job(job.text("organization"), job.text("role"),
                        job.text("location"), job.text("period"), job.texts("highlights"))),
                fields.objects("education", study -> new Study(study.text("school"), study.text("program"),
                        study.text("location"), study.text("period"))));
    }
}
