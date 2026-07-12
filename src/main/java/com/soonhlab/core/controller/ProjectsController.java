package com.soonhlab.core.controller;

import com.soonhlab.core.common.DataMap;
import com.soonhlab.core.service.ProjectsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectsController {
    private final ProjectsService projectsService;

    public ProjectsController(ProjectsService projectsService) {
        this.projectsService = projectsService;
    }

    @GetMapping("/menus")
    public List<DataMap> getProjectMenus(DataMap dataMap) {
        return projectsService.getScreen(dataMap);
    }
}
