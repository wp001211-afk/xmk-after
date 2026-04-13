package com.gg.grp.project.mapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.dto.PmsXmbgsqdDTO;
import com.gg.grp.project.model.PmsXmbgsqdEntity;
import com.gg.grp.project.param.XmbgsqdQueryParams;
import com.gg.grp.project.vo.CheckProjectBillVO;
import com.gg.grp.project.vo.CheckXmbgsqdVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目变更申请单 Mapper
 */
@Mapper
public interface XmbgsqdEntityMapper extends BaseMapper<PmsXmbgsqdEntity> {

    /**
     * 验证审核节点
     */
    boolean validAuditNode(@Param("mlid") String mlid, @Param("con") String jdshtj,
                           @Param("kjnd") String kjnd, @Param("gsdm") String gsdm);

    /**
     * 查找审核人信息
     */
    JSONObject findAuditorInfo(@Param("mlid") String mlid, @Param("con") String shtj,
                               @Param("kjnd") String kjnd, @Param("gsdm") String gsdm);

    /**
     * 查询待审核单据
     */
    List<CheckXmbgsqdVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                     @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                     @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm") String zyxm);

    /**
     * 查询已审核单据
     */
    List<CheckXmbgsqdVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                         @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                         @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm") String zyxm);

    /**
     * 分页查询项目变更申请单列表
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param queryParams 查询参数
     * @return 项目变更申请单DTO列表
     */
    List<PmsXmbgsqdDTO> queryList(@Param("gsdm") String gsdm, @Param("nd") String kjnd,
                                   @Param("p") XmbgsqdQueryParams queryParams,@Param("zydm") String zydm);

    /**
     * 根据项目编号查询变更申请单集合
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param xmbh 项目编号
     * @return 变更申请单DTO列表
     */
    List<PmsXmbgsqdDTO> findByXmbh(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                    @Param("xmbh") String xmbh);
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
    List<CheckXmbgsqdVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                                 @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                                 @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

}

