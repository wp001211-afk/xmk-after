package com.gg.grp.project.service;

import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.project.dto.ProjectChangeDTO;
import com.gg.grp.project.model.ProjectChangeEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.project.param.ProjectPreQueryParams;
import com.gg.grp.project.vo.CheckProjectBillVO;
import com.gg.grp.project.vo.DxdProjectVO;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
* @author 123
* @description 针对表【PMS_XMXX_CHANGE(项目变更记录表)】的数据库操作Service
* @createDate 2025-12-05 10:09:19
*/
public interface ProjectChangeEntityService extends IService<ProjectChangeEntity> {

    ProjectChangeDTO insert(ProjectChangeDTO projectChangeDTO);

    ProjectChangeDTO update(ProjectChangeDTO projectChangeDTO);

    ProjectChangeDTO selectByDjbh(String djbh);

    void deleteByDjbh(String djbh);

    void insert(LzglXmxxDTO lzglXmxxDTO);

    String selectMaxDjbh();

    ProjectChangeDTO selectByXmbh(String xmbh);

    /**
     * 查询待修订的项目列表
     * @param params 项目信息
     * @return 项目信息
     */
    PageInfo<DxdProjectVO> queryDxdList(ProjectPreQueryParams params);
}
