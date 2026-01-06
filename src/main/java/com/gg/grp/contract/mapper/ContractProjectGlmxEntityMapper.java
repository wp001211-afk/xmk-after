package com.gg.grp.contract.mapper;

import com.gg.grp.contract.model.ContractProjectGlmxEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author 123
* @description 针对表【CONTRACT_PROJECT_GLMX(合同项目关联明细)】的数据库操作Mapper
* @createDate 2025-12-14 14:37:39
* @Entity com.gg.grp.contract.model.ContractProjectGlmxEntity
*/
public interface ContractProjectGlmxEntityMapper extends BaseMapper<ContractProjectGlmxEntity> {

    List<ContractProjectGlmxEntity> getBatchListByDjbh(List<String> djbhList);
}




