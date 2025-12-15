package com.gg.grp.contract.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.contract.model.ContractProjectMlEntity;
import com.gg.grp.contract.vo.ContractProjectGlmxVO;
import com.gg.grp.contract.vo.ContractProjectMlVO;
import lombok.Data;

import java.util.List;
import java.util.Spliterator;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 16:30
 * @description:
 * @version: v1.0
 */
@Data
public class ContractProjectBillParam {

    /**
     * 基本信息
     */
    @JSONField(name = "baseInfo")
    private ContractProjectMlVO contractProjectMlVO;

    /**
     * 关联合同明细信息
     */
    @JSONField(name = "ContractDetailList")
    private List<ContractProjectGlmxVO> contractProjectGlmxVOList;
}
