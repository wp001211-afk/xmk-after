package com.gg.grp.project.mapper;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.project.vo.CheckProjectBillVO;
import org.apache.ibatis.annotations.Param;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
* @author 123
* @description 针对表【PMS_XMXX(项目申报——项目信息主表)】的数据库操作Mapper
* @createDate 2025-11-12 11:32:14
* @Entity com.gg.grp.project.model.PmsXmxxEntity
*/
public interface PmsXmxxEntityMapper extends BaseMapper<PmsXmxxEntity> {

    Integer getNewXmlsh(Map<String, Object> params);

     String getNewXmbh(Map<String, Object> params);

    List<PmsXmxxEntity> queryProjectList(Map<String, Object> params);

    List<PmsXmxxEntity> queryProjectCheckList(Map<String, Object> params);
    List<PmsXmxxEntity> queryProjectCheckedList(Map<String, Object> params);
    List<PmsXmxxEntity> queryCheckLogList(Map<String, Object> params);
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
    List<CheckProjectBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckProjectBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                     @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                     @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);
}




