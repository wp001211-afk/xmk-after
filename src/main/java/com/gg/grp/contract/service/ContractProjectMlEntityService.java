package com.gg.grp.contract.service;

import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.dto.ContractProjectMlDTO;
import com.gg.grp.contract.model.ContractProjectMlEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.contract.param.ContractProjectQryParam;
import com.gg.grp.contract.vo.ContractProjectMlVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;

/**
* @author 123
* @description 针对表【CONTRACT_PROJECT_ML(合同——项目 情况说明目录表)】的数据库操作Service
* @createDate 2025-12-14 14:37:39
*/
public interface ContractProjectMlEntityService extends IService<ContractProjectMlEntity> {


    ContractProjectMlDTO saveOne(ContractProjectMlDTO contractProjectMlDTO, String djbh);

    ContractProjectMlDTO updateOne(ContractProjectMlDTO contractProjectMlDTO, String djbh);

    ContractProjectMlDTO findByDjbh( String djbh);

    void del(String djbh);

    String selectMaxDjbh();

    PageInfo<ContractProjectMlVO> queryDqdList(SubscribeQryParam param);

    ContractProjectMlDTO findByCgfabh(String cgfabh);

    PageInfo<ContractProjectMlVO> queryContractList(ContractProjectQryParam param);
}
