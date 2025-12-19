package com.gg.grp.contract.service;

import com.gg.grp.contract.dto.ContractProjectMlDTO;
import com.gg.grp.contract.dto.ContractRecordMlDTO;
import com.gg.grp.contract.model.ContractRecordMlEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.contract.vo.ContractRecordMlVO;
import com.gg.grp.paymentProject.param.PayParam;
import com.github.pagehelper.PageInfo;

/**
* @author 123
* @description 针对表【CONTRACT_RECORD_ML(合同备案目录表)】的数据库操作Service
* @createDate 2025-12-18 18:58:23
*/
public interface ContractRecordMlEntityService extends IService<ContractRecordMlEntity> {

    ContractRecordMlDTO saveOne(ContractRecordMlDTO contractRecordMlDTO, String djbh);

    ContractRecordMlDTO updateOne(ContractRecordMlDTO contractRecordMlDTO, String djbh);

    ContractRecordMlDTO findByDjbh( String djbh);

    ContractRecordMlDTO findByHtbh( String htbh);

    void del(String djbh);

    String selectMaxDjbh();

    PageInfo<ContractRecordMlVO> queryNeedRecordList(PayParam dto);

    ContractRecordMlVO findBaseInfoByHtbh(String htbh);
}
