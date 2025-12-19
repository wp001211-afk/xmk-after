package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.project.dto.PmsXmbgxzDTO;
import com.gg.grp.project.mapper.XmbgxzEntityMapper;
import com.gg.grp.project.mapStruct.XmbgxzEDMapStruct;
import com.gg.grp.project.model.PmsXmbgxzEntity;
import com.gg.grp.project.service.PmsXmbgxzEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 项目变更小组 Service实现
 */
@Service
public class PmsXmbgxzEntityServiceImpl extends ServiceImpl<XmbgxzEntityMapper, PmsXmbgxzEntity>
        implements PmsXmbgxzEntityService {

    @Autowired
    private XmbgxzEDMapStruct xmbgxzEDMapStruct;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsXmbgxzDTO> saveList(List<PmsXmbgxzDTO> xmbgxzDTOList, String djbh, String xmbh) {
        List<PmsXmbgxzDTO> resultList = new ArrayList<>();
        
        for (int i = 0; i < xmbgxzDTOList.size(); i++) {
            PmsXmbgxzDTO dto = xmbgxzDTOList.get(i);
            dto.setGsdm(LoginInfo.getCurrCorpCode());
            dto.setKjnd(LoginInfo.getCurrAccountantYear());
            dto.setDjbh(djbh);
            dto.setXmbh(xmbh);
            dto.setXh((long) (i + 1));
            dto.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            dto.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            dto.setCreateTime(LocalDateTime.now());
            dto.setDel(0);
            
            PmsXmbgxzEntity entity = xmbgxzEDMapStruct.toEntity(dto);
            save(entity);
            resultList.add(xmbgxzEDMapStruct.toDTO(entity));
        }
        
        return resultList;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsXmbgxzDTO> updateList(List<PmsXmbgxzDTO> xmbgxzDTOList, String djbh, String xmbh) {
        // 先删除原有数据
        deleteByDjbh(djbh);
        // 重新保存
        return saveList(xmbgxzDTOList, djbh, xmbh);
    }

    @Override
    public List<PmsXmbgxzDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<PmsXmbgxzEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsXmbgxzEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmbgxzEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PmsXmbgxzEntity::getDel, 0)
                .eq(PmsXmbgxzEntity::getDjbh, djbh)
                .orderByAsc(PmsXmbgxzEntity::getXh);
        
        List<PmsXmbgxzEntity> entities = list(wrapper);
        return xmbgxzEDMapStruct.toDTO(entities);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByDjbh(String djbh) {
        LambdaQueryWrapper<PmsXmbgxzEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsXmbgxzEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmbgxzEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PmsXmbgxzEntity::getDel, 0)
                .eq(PmsXmbgxzEntity::getDjbh, djbh);
        remove(wrapper);
    }
}

