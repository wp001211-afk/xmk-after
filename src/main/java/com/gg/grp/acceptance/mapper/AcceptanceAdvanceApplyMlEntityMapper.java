package com.gg.grp.acceptance.mapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyMlEntity;
import java.util.List;

import com.gg.grp.acceptance.vo.CheckAcceptanceBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/01/17 16:34
 * @description:
 * @version: v1.0
 */
@Mapper
public interface AcceptanceAdvanceApplyMlEntityMapper extends BaseMapper<AcceptanceAdvanceApplyMlEntity> {
    int updateBatch(@Param("list") List<AcceptanceAdvanceApplyMlEntity> list);

    int updateBatchSelective(@Param("list") List<AcceptanceAdvanceApplyMlEntity> list);

    int batchInsert(@Param("list") List<AcceptanceAdvanceApplyMlEntity> list);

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