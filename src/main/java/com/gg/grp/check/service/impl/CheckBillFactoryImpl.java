package com.gg.grp.check.service.impl;

import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.utils.SpringUtils;
import com.gg.grp.check.service.CheckBillFactory;
import com.gg.grp.check.service.CheckBillMet;
import org.springframework.stereotype.Component;

/**
 * @author: WangPeng
 * @createTime: 2025/11/25 20:22
 * @description:
 * @version: v1.0
 */
@Component
public class CheckBillFactoryImpl implements CheckBillFactory {

    @Override
    public CheckBillMet createBill(BillnoType billType) {
        CheckBillMet checkBillMet;
        switch (billType){
            case PMS:
                checkBillMet = SpringUtils.getBean("projectQryServiceImpl");
                break;
            case LZD:
                checkBillMet = SpringUtils.getBean("lzglQryServiceImpl");
                break;
            case PCB:
            checkBillMet = SpringUtils.getBean("projectChangeEntityServiceImpl");
                break;
            case SGB:
                checkBillMet = SpringUtils.getBean("sgglMlEntityServiceImpl");
                break;
            default:
                checkBillMet = SpringUtils.getBean("projectQryServiceImpl");
//                throw new GlobalException(400, "单据类型:" +  billType.getComment() + "不存在");
        }
        return checkBillMet;
    }
}
