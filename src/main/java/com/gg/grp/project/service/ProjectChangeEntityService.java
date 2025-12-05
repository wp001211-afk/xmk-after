package com.gg.grp.project.service;

import com.gg.grp.project.dto.ProjectChangeDTO;
import com.gg.grp.project.model.ProjectChangeEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【PMS_XMXX_CHANGE(项目变更记录表)】的数据库操作Service
* @createDate 2025-12-05 10:09:19
*/
public interface ProjectChangeEntityService extends IService<ProjectChangeEntity> {

    ProjectChangeDTO insert(List<ProjectChangeDTO> projectChangeDTO);

    ProjectChangeDTO update(ProjectChangeDTO projectChangeDTO);

    ProjectChangeDTO selectByDjbh(String djbh);

    void deleteByDjbh(ProjectChangeDTO projectChangeDTO);

}
