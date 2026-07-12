package com.soonhlab.core.mapper;

import com.soonhlab.core.common.DataMap;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProjectsMapper {
    List<DataMap> selectList001(DataMap dataMap);
}
