package com.ifenna.portfolio.profile;

import org.springframework.stereotype.Service;

import com.ifenna.portfolio.content.ContentFiles;
import com.ifenna.portfolio.content.Fields;

@Service
public class ProfileService {

    private static final String FILE = "profile.yml";

    private final Profile profile;

    public ProfileService(ContentFiles files) {
        this.profile = Profile.from(Fields.parse(FILE, files.read(FILE)));
    }

    public Profile getProfile() {
        return profile;
    }
}
