package com.gg.grp.check.service;

import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.CheckBillType;
import org.springframework.stereotype.Component;

/**
 * @author: WangPeng
 * @createTime: 2025/11/25 20:12
 * @description:
 * @version: v1.0
 */

public interface CheckBillFactory {
    /**
     * 生成事前单公共方法
     * @param billType 单据类型
     * @return BeforehandBillMet方法模型
     */
    CheckBillMet createBill(CheckBillType billType);
}

