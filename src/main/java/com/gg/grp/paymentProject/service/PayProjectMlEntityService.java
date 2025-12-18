package com.gg.grp.paymentProject.service;

import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.paymentProject.dto.PayProjectMlDTO;
import com.gg.grp.paymentProject.model.PayProjectMlEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.paymentProject.param.PayParam;
import com.gg.grp.paymentProject.vo.PayProjectMlVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;

/**
* @author 123
* @description 针对表【PAY_PROJECT_ML(项目支付申请单)】的数据库操作Service
* @createDate 2025-12-18 11:16:38
*/
public interface PayProjectMlEntityService extends IService<PayProjectMlEntity> {


    PageInfo<PayProjectMlVO> queryNeedPayList(PayParam param);

    PayProjectMlDTO saveOne(PayProjectMlDTO payProjectMlDTO, String djbh);

    PayProjectMlDTO updateOne(PayProjectMlDTO payProjectMlDTO, String djbh);

    PayProjectMlDTO findByDjbh( String djbh);

    String selectMaxDjbh();

    void del(String djbh);


}
