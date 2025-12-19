package com.gg.grp.contract.service;

import com.gg.grp.contract.dto.ContractRecordQrsxxDTO;
import com.gg.grp.contract.model.ContractRecordQrsxxEntity;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 123
* @description 针对表【CONTRACT_RECORD_QRSXX(合同备案——确认书信息)】的数据库操作Service
* @createDate 2025-12-18 18:58:23
*/
public interface ContractRecordQrsxxEntityService extends IService<ContractRecordQrsxxEntity> {

    ContractRecordQrsxxDTO saveOne(ContractRecordQrsxxDTO contractRecordQrsxxDTO, String djbh);

    ContractRecordQrsxxDTO updateOne(ContractRecordQrsxxDTO contractRecordQrsxxDTO, String djbh);

    ContractRecordQrsxxDTO findByDjbh( String djbh);

    void del(String djbh);

}
