package com.gg.grp.acceptance.mapper;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.acceptance.model.AcceptanceApplyEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.acceptance.vo.CheckAcceptanceBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.contract.vo.CheckContractProjectBillVO;
import com.gg.grp.project.vo.CheckXmbgsqdVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 123
* @description 针对表【ACCEPTANCE_APPLY_ML(验收申请单目录表)】的数据库操作Mapper
* @createDate 2025-12-16 17:23:24
* @Entity com.gg.grp.acceptance.model.AcceptanceApplyDTO
*/
public interface AcceptanceApplyEntityMapper extends BaseMapper<AcceptanceApplyEntity> {
    List<AcceptanceApplyVO> queryDyysApplyList(@Param("param") SubscribeQryParam dto,@Param("gsdm") String currCorpCode);
    List<AcceptanceApplyVO> queryDyysApplyList1(@Param("param") SubscribeQryParam dto, @Param("gsdm") String currCorpCode, @Param("zydm") String zydm);
    List<AcceptanceApplyVO> queryDysApplyList(@Param("param") SubscribeQryParam dto,@Param("gsdm") String currCorpCode);
    List<AcceptanceApplyVO> queryDysApplyList1(@Param("param") SubscribeQryParam dto, @Param("gsdm") String currCorpCode, @Param("zydm") String zydm);
    /**
     * 查询有效审核节点
     * @param mlid
     * @param jdshtj
     * @param kjnd
     * @param gsdm
     * @return
     */
    Boolean validAuditNode(@Param("mlid") String mlid, @Param("con") String jdshtj, @Param("kjnd") String kjnd, @Param("gsdm") String gsdm);

    /**
     * 查询有效节点审核人
     * @param mlid
     * @param shtj
     * @param kjnd
     * @param gsdm
     * @return
     */
    JSONObject findAuditorInfo(@Param("mlid") String mlid, @Param("con") String shtj, @Param("kjnd") String kjnd, @Param("gsdm") String gsdm);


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
    List<CheckAcceptanceBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckAcceptanceBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckAcceptanceBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                             @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                             @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

}




