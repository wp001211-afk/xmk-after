package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.project.dto.ProjectChangeDTO;
import com.gg.grp.project.mapStruct.ProjectChangeEDMapStruct;
import com.gg.grp.project.model.ProjectChangeEntity;
import com.gg.grp.project.service.ProjectChangeEntityService;
import com.gg.grp.project.mapper.ProjectChangeEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【PMS_XMXX_CHANGE(项目变更记录表)】的数据库操作Service实现
* @createDate 2025-12-05 10:09:19
*/
@Service
public class ProjectChangeEntityServiceImpl extends ServiceImpl<ProjectChangeEntityMapper, ProjectChangeEntity>
    implements ProjectChangeEntityService{

    @Autowired
    private ProjectChangeEDMapStruct projectChangeEDMapStruct;

    @Override
    public ProjectChangeDTO insert(List<ProjectChangeDTO> projectChangeDTO) {
        List<ProjectChangeDTO> dtos = projectChangeDTO.stream().peek(item -> {
            item.setDjbh(item.getXmbh()+"PCB");
            item.setGsdm(LoginInfo.getCurrCorpCode());
            item.setKjnd(LoginInfo.getCurrAccountantYear());
            item.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            item.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            item.setCreateTime(LocalDateTime.now());
            item.setTbnd(LoginInfo.getCurrAccountantYear());
            item.setTbrdm(LoginInfo.getCurrEmployeeCode());
            item.setTbrmc(LoginInfo.getCurrEmployeeName());
            item.setTbbmdm(LoginInfo.getCurrDeptCode());
            item.setTbbmmc(LoginInfo.getCurrDeptName());
            item.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            item.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
        }).collect(Collectors.toList());

        return null;
    }

    @Override
    public ProjectChangeDTO update(ProjectChangeDTO projectChangeDTO) {
        return null;
    }

    @Override
    public ProjectChangeDTO selectByDjbh(String djbh) {
        return null;
    }

    @Override
    public void deleteByDjbh(ProjectChangeDTO projectChangeDTO) {

    }
}




