package com.gg.grp.contract.mapper;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.contract.model.ContractRecordMlEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.contract.vo.CheckContractProjectBillVO;
import com.gg.grp.contract.vo.CheckContractRecordBillVO;
import com.gg.grp.contract.vo.ContractRecordMlVO;
import com.gg.grp.paymentProject.param.PayParam;
import com.gg.grp.project.vo.CheckXmbgsqdVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 123
* @description 针对表【CONTRACT_RECORD_ML(合同备案目录表)】的数据库操作Mapper
* @createDate 2025-12-18 18:58:23
* @Entity com.gg.grp.contract.model.ContractRecordMlEntity
*/
public interface ContractRecordMlEntityMapper extends BaseMapper<ContractRecordMlEntity> {

    List<ContractRecordMlVO> queryNeedRecordList(@Param("param") PayParam param, @Param("gsdm") String gsdm, @Param("zydm") String zydm);


    ContractRecordMlVO findBaseInfoByHtbh(@Param("htbh") String htbh, @Param("gsdm") String gsdm, @Param("kjnd") String kjnd);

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
    List<CheckContractRecordBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckContractRecordBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckContractRecordBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                             @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                             @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

}




