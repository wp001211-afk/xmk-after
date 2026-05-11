package com.gg.grp.construction.mapper;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.acceptance.vo.AcceptanceAdvanceApplyMlVO;
import com.gg.grp.argument.vo.CheckLZDBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.construction.model.ConstructionMlEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.construction.vo.CheckConstructionMlBillVO;
import com.gg.grp.construction.vo.ConstructionMlVO;
import com.gg.grp.project.vo.CheckXmbgsqdVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.vo.CheckSubscribeBillVO;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 123
* @description 针对表【CONSTRUCTION_PROJECT_ML(项目建设目录表)】的数据库操作Mapper
* @createDate 2025-12-16 09:26:36
* @Entity com.gg.grp.construction.model.ConstructionMlEntity
*/
public interface ConstructionMlEntityMapper extends BaseMapper<ConstructionMlEntity> {

    List<ConstructionMlVO> queryDjsList(@Param("param") SubscribeQryParam dto, @Param("gsdm") String gsdm);


    List<ConstructionMlVO> queryDjsList1(@Param("param") SubscribeQryParam dto, @Param("gsdm") String gsdm, @Param("zydm") String zydm);

    ConstructionMlVO findBaseInfoByXmbh(@Param("xmbh") String xmbh, @Param("gsdm") String currCorpCode, @Param("kjnd") String currAccountantYear);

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
    List<CheckConstructionMlBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckConstructionMlBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckConstructionMlBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                                        @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                                        @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    List<AcceptanceAdvanceApplyMlVO> queryDjsHtList(@Param("param") SubscribeQryParam dto, @Param("gsdm") String currCorpCode);

    List<String> findCgfabhByXmbh(@Param("xmbh") String xmbh, @Param("gsdm") String gsdm);
}




