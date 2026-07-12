package com.soonhlab.core.service;

import com.soonhlab.core.common.DataMap;
import com.soonhlab.core.mapper.ProjectsMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ProjectsService {
    private final ProjectsMapper mapper;

    public ProjectsService(ProjectsMapper mapper) { this.mapper = mapper; }

    public List<DataMap> getScreen(DataMap dataMap) {
        return mapper.selectList001(dataMap);
    }
}
