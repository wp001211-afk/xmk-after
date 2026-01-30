// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\service\impl\AcceptanceZjxxEntityServiceImpl.java
package com.gg.grp.argument.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.mapStruct.AcceptanceZjxxEDMapStruct;
import com.gg.grp.argument.mapper.AcceptanceZjxxEntityMapper;
import com.gg.grp.argument.dto.AcceptanceZjxxDTO;
import com.gg.grp.argument.model.AcceptanceZjxxEntity;
import com.gg.grp.argument.service.AcceptanceZjxxEntityService;
import com.gg.grp.base.common.consts.LoginInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证专家信息服务实现类
 * @version: v1.0
 */
@Service
@Transactional
public class AcceptanceZjxxEntityServiceImpl extends ServiceImpl<AcceptanceZjxxEntityMapper, AcceptanceZjxxEntity> implements AcceptanceZjxxEntityService {

    @Autowired
    private AcceptanceZjxxEDMapStruct acceptanceZjxxEDMapStruct;

    @Override
    public List<AcceptanceZjxxDTO> saveList(List<AcceptanceZjxxDTO> acceptanceZjxxDTOList, String mlid, String djbh) {
        List<AcceptanceZjxxEntity> entities = acceptanceZjxxDTOList.stream().map(dto -> {
            AcceptanceZjxxEntity entity = acceptanceZjxxEDMapStruct.toEntity(dto);
            entity.setId(null);
            entity.setMlid(mlid);
            entity.setDjbh(djbh);
            entity.setGsdm(LoginInfo.getCurrCorpCode());
            entity.setKjnd(LoginInfo.getCurrAccountantYear());
            return entity;
        }).collect(Collectors.toList());

       saveBatch(entities);
        return acceptanceZjxxEDMapStruct.toDTO(entities);
    }

    @Override
    public List<AcceptanceZjxxDTO> updateList(List<AcceptanceZjxxDTO> acceptanceZjxxDTOList, String mlid, String djbh) {
        List<AcceptanceZjxxEntity> entities = acceptanceZjxxDTOList.stream().map(dto -> {
            AcceptanceZjxxEntity entity = acceptanceZjxxEDMapStruct.toEntity(dto);
            entity.setMlid(mlid);
            entity.setDjbh(djbh);
            entity.setGsdm(LoginInfo.getCurrCorpCode());
            entity.setKjnd(LoginInfo.getCurrAccountantYear());
            return entity;
        }).collect(Collectors.toList());

        this.updateBatchById(entities);
        return acceptanceZjxxEDMapStruct.toDTO(entities);
    }

    @Override
    public List<AcceptanceZjxxDTO> findByDjbh(String djbh) {
        List<AcceptanceZjxxEntity> entities = this.baseMapper.selectByDjbh(djbh);
        return acceptanceZjxxEDMapStruct.toDTO(entities);
    }

    @Override
    public boolean del(String djbh) {
        return this.baseMapper.deleteByDjbh(djbh) > 0;
    }
}
