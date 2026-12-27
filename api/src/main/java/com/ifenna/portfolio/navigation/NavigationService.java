package com.ifenna.portfolio.navigation;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class NavigationService {

    public List<NavItem> getNavigation() {
        return List.of(
                new NavItem("Home", "/"),
                new NavItem("Projects", "/projects"),
                new NavItem("Journal", "/journal")
        );
    }
}
