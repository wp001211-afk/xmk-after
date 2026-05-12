package com.gg.grp.project.mapper;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.project.param.ProjectPanoramaStatisticsQueryParams;
import com.gg.grp.project.param.ProjectQueryParams;
import com.gg.grp.project.vo.CheckProjectBillVO;
import com.gg.grp.project.vo.ProjectPanoramaStatisticsVO;
import com.gg.grp.project.vo.ProjectProgressVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import org.apache.ibatis.annotations.Param;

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

    List<PmsXmxxVO> queryDsqBudgetProject(@Param("param") QueryCheckParam param, @Param("gsdm") String gsdm, @Param("kjnd") String kjnd);

    List<ProjectProgressVO> queryProjectProgress(@Param("param") ProjectQueryParams param, @Param("gsdm") String gsdm, @Param("kjnd") String kjnd);

    List<ProjectPanoramaStatisticsVO> queryProjectPanoramaStatistics(@Param("param") ProjectPanoramaStatisticsQueryParams param, @Param("gsdm") String gsdm);

    /**
     * 根据专项类型代码分组查询计划资金预算总金额
     * @param gsdm 公司代码
     * @param zxlxdms 专项类型代码列表
     * @return 专项类型代码和对应计划资金预算总金额的映射
     */
    List<Map<String, Object>> selectSumZjjhysByZxlxdm(@Param("gsdm") String gsdm, @Param("zxlxdms") List<String> zxlxdms, @Param("kjnds") List<String> kjnds);

    List<PmsXmxxEntity> queryDoneList(@Param("param") QueryCheckParam param, @Param("gsdm") String gsdm);
}




