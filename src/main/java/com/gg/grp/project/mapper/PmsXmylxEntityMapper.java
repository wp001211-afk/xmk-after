package com.gg.grp.project.mapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.model.PmsXmylxEntity;
import com.gg.grp.project.vo.CheckProjectBillVO;
import com.gg.grp.project.vo.CheckProjectChangeBillVO;
import com.gg.grp.project.vo.ProjectStatisticsVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 项目预立项Mapper
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项数据访问接口
 * @version: v1.0
 */
@Mapper
public interface PmsXmylxEntityMapper extends BaseMapper<PmsXmylxEntity> {

    /**
     * 根据项目流水号和项目编号查询项目预立项信息
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     * @return 项目预立项信息
     */
    PmsXmylxEntity findByXmlshAndXmbh(@Param("xmlsh") Integer xmlsh, @Param("xmbh") String xmbh);

    /**
     * 根据项目流水号和项目编号删除项目预立项信息（逻辑删除）
     * @param xmlsh 项目流水号
     * @param xmbh 项目编号
     * @return 影响行数
     */
    int delByXmlshAndXmbh(@Param("xmlsh") Integer xmlsh, @Param("xmbh") String xmbh);

    /**
     * 获取新的项目流水号
     * @param params 查询参数
     * @return 新的项目流水号
     */
    Integer getNewXmlsh(Map<String, Object> params);

    /**
     * 分页查询项目预立项列表
     * @param params 查询参数
     * @return 项目预立项列表
     */
    List<PmsXmylxEntity> queryPreList(Map<String, Object> params);

    /**
     * 查询项目统计信息
     * @return 项目统计信息
     */
    List<ProjectStatisticsVO> queryProjectStatistics(@Param("zydm")String zydm);

    /**
     * 验证审核节点
     * @param mlid 目录ID/项目编号
     * @param jdshtj 节点审核条件
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 验证结果
     */
    Boolean validAuditNode(@Param("mlid") String mlid,
                           @Param("jdshtj") String jdshtj,
                           @Param("kjnd") String kjnd,
                           @Param("gsdm") String gsdm);

    /**
     * 查找审核人信息
     * @param mlid 目录ID/项目编号
     * @param shtj 审核条件
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 审核人信息（JSON格式）
     */
    JSONObject findAuditorInfo(@Param("mlid") String mlid,
                               @Param("shtj") String shtj,
                               @Param("kjnd") String kjnd,
                               @Param("gsdm") String gsdm);

    /**
     * 查询项目备选单列表
     * 查询条件：bxxm为否的数据，或bxxm为是且审核状态是已终审的数据
     * @param params 查询参数
     * @return 项目预立项列表
     */
    List<PmsXmylxEntity> queryBxxmList(Map<String, Object> params);

    /**
     * 查询待审核单据列表
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param 查询参数
     * @param rn 行号
     * @param total 总数
     * @param proposer 申请人
     * @param zyxm 职员姓名
     * @return 待审核单据列表
     */
    List<CheckProjectBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                            @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                            @Param("total") Long total, @Param("proposer") String proposer,
                                            @Param("zyxm") String zyxm);

    /**
     * 查询已审核单据列表
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param 查询参数
     * @param rn 行号
     * @param total 总数
     * @param proposer 申请人
     * @param zyxm 职员姓名
     * @return 已审核单据列表
     */
    List<CheckProjectBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                               @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                               @Param("total") Long total, @Param("proposer") String proposer,
                                               @Param("zyxm") String zyxm);

    /**
     * 查询审核日志记录数
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param proposer 审核人
     * @return 审核日志记录数
     */
    Long findLogTotal(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                      @Param("p") QueryCheckParam param, @Param("proposer") String proposer);

    /**
     * 获取审核简易信息记录数
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param zydm 职员代码
     * @param zyxm 职员姓名
     * @return 简易信息记录数
     */
    Long findCheckBillTotal(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                            @Param("p") QueryCheckParam param, @Param("zydm") String zydm, @Param("zyxm") String zyxm);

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
    List<CheckProjectBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                                       @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                                       @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    /**
     * 获取我的申请记录数
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param zydm 职员代码
     * @param zyxm 职员姓名
     * @return 我的申请记录数
     */
    Long findMyApplicationsTotal(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                 @Param("p") QueryCheckParam param, @Param("zydm") String zydm, @Param("zyxm") String zyxm);
}


