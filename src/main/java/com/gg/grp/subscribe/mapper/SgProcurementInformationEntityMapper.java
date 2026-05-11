package com.gg.grp.subscribe.mapper;

import com.gg.grp.procurement.model.dto.ConfirmationNoticeDTO;
import com.gg.grp.procurement.model.vo.ConfirmationNoticeVO;
import com.gg.grp.subscribe.model.SgProcurementInformationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 123
* @description 针对表【SG_PROCUREMENT_INFORMATION(采购方案信息表 )】的数据库操作Mapper
* @createDate 2025-12-09 19:24:59
* @Entity com.gg.grp.purchase.model.SgProcurementInformationEntity
*/
public interface SgProcurementInformationEntityMapper extends BaseMapper<SgProcurementInformationEntity> {

    List<ConfirmationNoticeVO> queryDxdList(@Param("param") SubscribeQryParam dto, @Param("gsdm") String gsdm, @Param("zydm") String zydm);

    List<ConfirmationNoticeVO> queryYxdList(@Param("param") SubscribeQryParam dto, @Param("gsdm") String gsdm, @Param("kjnd") String kjnd);
}




