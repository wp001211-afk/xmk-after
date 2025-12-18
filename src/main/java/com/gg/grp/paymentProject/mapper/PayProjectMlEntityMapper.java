package com.gg.grp.paymentProject.mapper;

import com.gg.grp.paymentProject.model.PayProjectMlEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.paymentProject.param.PayParam;
import com.gg.grp.paymentProject.vo.PayProjectMlVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 123
* @description 针对表【PAY_PROJECT_ML(项目支付申请单)】的数据库操作Mapper
* @createDate 2025-12-18 11:16:38
* @Entity com.gg.grp.paymentProject.model.PayProjectMlEntity
*/
public interface PayProjectMlEntityMapper extends BaseMapper<PayProjectMlEntity> {

    List<PayProjectMlVO> queryNeedPayList(@Param("param") PayParam param, @Param("gsdm") String gsdm,@Param("kjnd") String kjnd);


}




