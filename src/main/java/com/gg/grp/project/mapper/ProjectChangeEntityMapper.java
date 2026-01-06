package com.gg.grp.project.mapper;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.argument.vo.CheckLZDBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.model.ProjectChangeEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.project.vo.CheckProjectBillVO;
import com.gg.grp.project.vo.CheckProjectChangeBillVO;
import org.apache.ibatis.annotations.Param;

import java.util.Arrays;
import java.util.List;

/**
* @author 123
* @description 针对表【PMS_XMXX_CHANGE(项目变更记录表)】的数据库操作Mapper
* @createDate 2025-12-05 10:09:19
* @Entity com.gg.grp.project.model.ProjectChangeEntity
*/
public interface ProjectChangeEntityMapper extends BaseMapper<ProjectChangeEntity> {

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
    List<CheckProjectChangeBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckProjectChangeBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckProjectChangeBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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




