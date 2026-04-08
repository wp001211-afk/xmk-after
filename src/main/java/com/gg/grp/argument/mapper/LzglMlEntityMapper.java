package com.gg.grp.argument.mapper;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.argument.model.LzglMlEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.argument.param.LzglQueryParams;
import com.gg.grp.argument.vo.CheckLZDBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.vo.CheckXmbgsqdVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import org.apache.ibatis.annotations.Param;

import java.util.Arrays;
import java.util.List;

/**
* @author 123
* @description 针对表【LZGL_ML(项目论证管理目录表)】的数据库操作Mapper
* @createDate 2025-11-28 10:25:28
* @Entity com.gg.grp.argument.model.LzglMlEntity
*/
public interface LzglMlEntityMapper extends BaseMapper<LzglMlEntity> {

    /**
     * 查询有效审核节点
     *
     * @param mlid 单据编号
     * @param jdshtj 节点审核条件
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return  Boolean
     */
    Boolean validAuditNode(@Param("mlid") String mlid, @Param("con") String jdshtj, @Param("kjnd") String kjnd, @Param("gsdm") String gsdm);

    /**
     * 查询有效节点审核人
     *
     * @param mlid 单据编号
     * @param shtj 审核条件
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 审核人账号、名称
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
    List<CheckLZDBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                        @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                        @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    /**
     * 获取审核总条数
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param zydm 职员代码
     * @param zyxm 职员姓名
     * @return 待审核的总条数
     */
    Long findCheckBillTotal(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                            @Param("p") QueryCheckParam param, @Param("zydm") String zydm, @Param("zyxm") String zyxm);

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
    List<CheckLZDBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
     * 获取我的申请
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckLZDBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                             @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                             @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    List<PmsXmxxVO> queryGuiKouProjectList(@Param("gsdm") String gsdm, @Param("param")LzglQueryParams param);
}





