// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\service\impl\AcceptanceXmxxEntityServiceImpl.java
package com.gg.grp.argument.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.mapStruct.AcceptanceXmxxEDMapStruct;
import com.gg.grp.argument.mapper.AcceptanceXmxxEntityMapper;
import com.gg.grp.argument.dto.AcceptanceXmxxDTO;
import com.gg.grp.argument.model.AcceptanceXmxxEntity;
import com.gg.grp.argument.service.AcceptanceXmxxEntityService;
import com.gg.grp.base.common.consts.LoginInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证项目信息服务实现类
 * @version: v1.0
 */
@Service
@Transactional
public class AcceptanceXmxxEntityServiceImpl extends ServiceImpl<AcceptanceXmxxEntityMapper, AcceptanceXmxxEntity> implements AcceptanceXmxxEntityService {

    @Autowired
    private AcceptanceXmxxEDMapStruct acceptanceXmxxEDMapStruct;

    @Override
    public List<AcceptanceXmxxDTO> saveList(List<AcceptanceXmxxDTO> acceptanceXmxxDTOList, String mlid, String djbh) {
        List<AcceptanceXmxxEntity> entities = acceptanceXmxxDTOList.stream().map(dto -> {
            AcceptanceXmxxEntity entity = acceptanceXmxxEDMapStruct.toEntity(dto);
            entity.setMlid(mlid);
            entity.setDjbh(djbh);
            entity.setGsdm(LoginInfo.getCurrCorpCode());
            entity.setKjnd(LoginInfo.getCurrAccountantYear());
            return entity;
        }).collect(Collectors.toList());

        this.saveBatch(entities);
        return acceptanceXmxxEDMapStruct.toDTO(entities);
    }

    @Override
    public List<AcceptanceXmxxDTO> updateList(List<AcceptanceXmxxDTO> acceptanceXmxxDTOList, String mlid, String djbh) {
        List<AcceptanceXmxxEntity> entities = acceptanceXmxxDTOList.stream().map(dto -> {
            AcceptanceXmxxEntity entity = acceptanceXmxxEDMapStruct.toEntity(dto);
            entity.setMlid(mlid);
            entity.setDjbh(djbh);
            entity.setGsdm(LoginInfo.getCurrCorpCode());
            entity.setKjnd(LoginInfo.getCurrAccountantYear());
            return entity;
        }).collect(Collectors.toList());

        this.updateBatchById(entities);
        return acceptanceXmxxEDMapStruct.toDTO(entities);
    }

    @Override
    public List<AcceptanceXmxxDTO> findByDjbh(String djbh) {
        List<AcceptanceXmxxEntity> entities = this.baseMapper.selectByDjbh(djbh);
        return acceptanceXmxxEDMapStruct.toDTO(entities);
    }

    @Override
    public boolean del(String djbh) {
        return this.baseMapper.deleteByDjbh(djbh) > 0;
    }
}
