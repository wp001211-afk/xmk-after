package com.gg.grp.contract.service;

import com.gg.grp.argument.dto.LzglZjxxDTO;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.model.ContractProjectGlmxEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【CONTRACT_PROJECT_GLMX(合同项目关联明细)】的数据库操作Service
* @createDate 2025-12-14 14:37:39
*/
public interface ContractProjectGlmxEntityService extends IService<ContractProjectGlmxEntity> {

    List<ContractProjectGlmxDTO> findByDjbh(String djbh);

    List<ContractProjectGlmxDTO> saveList(List<ContractProjectGlmxDTO> contractProjectGlmxDTOS, String djbh);

    List<ContractProjectGlmxDTO> updateList(List<ContractProjectGlmxDTO> contractProjectGlmxDTOS, String djbh);

    void del(String djbh);

    List<ContractProjectGlmxEntity> getBatchListByDjbh(List<String> djbhList);

    ContractProjectGlmxDTO findByHtbh(String htbh);

    Boolean updateByHtbh(String htbh, ContractProjectGlmxDTO contractProjectGlmxDTO);

    Boolean updateJsztByHtbh(String htbh,Boolean jszt);
}
