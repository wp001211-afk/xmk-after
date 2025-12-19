package com.gg.grp.contract.mapper;

import com.gg.grp.contract.model.ContractRecordMlEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.contract.vo.ContractRecordMlVO;
import com.gg.grp.paymentProject.param.PayParam;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 123
* @description 针对表【CONTRACT_RECORD_ML(合同备案目录表)】的数据库操作Mapper
* @createDate 2025-12-18 18:58:23
* @Entity com.gg.grp.contract.model.ContractRecordMlEntity
*/
public interface ContractRecordMlEntityMapper extends BaseMapper<ContractRecordMlEntity> {

    List<ContractRecordMlVO> queryNeedRecordList(@Param("param") PayParam param, @Param("gsdm")String gsdm);


    ContractRecordMlVO findBaseInfoByHtbh(@Param("htbh") String htbh, @Param("gsdm") String gsdm, @Param("kjnd") String kjnd);
}




