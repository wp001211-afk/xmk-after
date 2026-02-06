package com.gg.grp.contract.param;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/26 13:38
 * @description:
 * @version: v1.0
 */
@Data
public class ContractBasicQryParam {

    /**
     * 年度
     */
    private String kjnd;
    /**
     * 合同编号
     */
    private String htbh;

    /**
     * 合同名称
     */
    private String htmc;

    /**
     * 合同经办人
     */
    private String htjbr;

    /**
     * 合同所在部门
     */
    private String htszbm;

    /**
     * 合同签约方
     */
    private String htqyf;

    /**
     * 合同申请开始时间
     */
    private LocalDateTime htsqBeginDate;

    /**
     * 合同申请结束时间
     */
    private LocalDateTime htsqEndDate;

    private Integer pageNum;

    private Integer pageSize;

    /**
     * 专项类型代码集合
     */
    private List<String> ndzxCodeList;




}
