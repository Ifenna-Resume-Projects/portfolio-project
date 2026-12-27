package com.ifenna.portfolio.navigation;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NavigationController {

    private final NavigationService navigationService;

    public NavigationController(NavigationService navigationService) {
        this.navigationService = navigationService;
    }

    @GetMapping("/api/navigation")
    public List<NavItem> getNavigation() {
        return navigationService.getNavigation();
    }
}
