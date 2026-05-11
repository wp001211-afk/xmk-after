package com.gg.grp.paymentProject.mapper;

import com.gg.grp.acceptance.vo.CheckAcceptanceBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.paymentProject.model.PayProjectMlEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.paymentProject.param.PayParam;
import com.gg.grp.paymentProject.vo.CheckPayProjectBillVO;
import com.gg.grp.paymentProject.vo.PayProjectMlVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import org.apache.ibatis.annotations.Param;

import java.util.Arrays;
import java.util.List;

/**
* @author 123
* @description 针对表【PAY_PROJECT_ML(项目支付申请单)】的数据库操作Mapper
* @createDate 2025-12-18 11:16:38
* @Entity com.gg.grp.paymentProject.model.PayProjectMlEntity
*/
public interface PayProjectMlEntityMapper extends BaseMapper<PayProjectMlEntity> {

    List<PayProjectMlVO> queryNeedPayList(@Param("param") PayParam param, @Param("gsdm") String gsdm, @Param("kjnd") String kjnd, @Param("zydm") String zydm);


    /**
     * 审核简易信息
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckPayProjectBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                               @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                               @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    /**
     * 审核简易信息
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckPayProjectBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                                 @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                                 @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);


    /**
     * 获取我的申请
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckPayProjectBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                                    @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                                    @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);
}




