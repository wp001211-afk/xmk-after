package com.gg.grp.contract.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.contract.dto.ContractBasicDTO;
import com.gg.grp.contract.model.ContractBasicEntity;
import com.gg.grp.contract.param.ContractBasicQryParam;
import com.github.pagehelper.PageInfo;

/**
 * @author: WangPeng
 * @createTime: 2026/01/26 9:56
 * @description:
 * @version: v1.0
 */
public interface ContractBasicEntityService extends IService<ContractBasicEntity> {
    PageInfo<ContractBasicDTO> queryList(ContractBasicQryParam queryParams);

}

