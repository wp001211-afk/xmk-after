package com.gg.grp.check.service.impl;

import com.gg.grp.base.common.enums.CheckBillType;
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
    public CheckBillMet createBill(CheckBillType billType) {
        CheckBillMet checkBillMet;
        switch (billType){
            case PMB:
                checkBillMet = SpringUtils.getBean("pmsXmylxEntityServiceImpl");
                break;
            case PMS:
                checkBillMet = SpringUtils.getBean("ProjectQryServiceImpl");
                break;
            case LZD:
                checkBillMet = SpringUtils.getBean("LzglQryServiceImpl");
                break;
            case FMP:
                checkBillMet = SpringUtils.getBean("fundMatchProjectMlEntityServiceImpl");
                break;
            case POM:
                checkBillMet = SpringUtils.getBean("LzglQryServiceImpl");
                break;
            case PCO:
                checkBillMet = SpringUtils.getBean("LzglQryServiceImpl");
                break;
            case PCB:
            checkBillMet = SpringUtils.getBean("projectChangeEntityServiceImpl");
                break;
            case SGB:
                checkBillMet = SpringUtils.getBean("sgglMlEntityServiceImpl");
                break;
            case XDD:
                checkBillMet = SpringUtils.getBean("confirmationNoticeServiceImpl");
                break;
            case ZBD:
                checkBillMet = SpringUtils.getBean("bidDocumentUploadServiceImpl");
                break;
            case KBD:
                checkBillMet = SpringUtils.getBean("bidWinInfoServiceImpl");
                break;
            case BGD:
                checkBillMet = SpringUtils.getBean("xmbgsqdEntityServiceImpl");
                break;
                //TODO 合同项目单的待审核查询和已审核查询 打开注释即可查询 目前不需要
            case CPB:
                checkBillMet = SpringUtils.getBean("contractProjectMlEntityServiceImpl");
                break;
            case AAB:
                checkBillMet = SpringUtils.getBean("acceptanceApplyEntityServiceImpl");
                break;
            case PAB:
                checkBillMet = SpringUtils.getBean("acceptanceProjectEntityServiceImpl");
                break;
            case CRB:
                checkBillMet = SpringUtils.getBean("contractRecordMlEntityServiceImpl");
                break;
            case CPD:
                checkBillMet = SpringUtils.getBean("constructionMlEntityServiceImpl");
                break;
            case YYS:
                checkBillMet = SpringUtils.getBean("acceptanceAdvanceApplyMlEntityServiceImpl");
                break;
            case YSLZD:
                checkBillMet = SpringUtils.getBean("acceptanceQryServiceImpl");
                break;
            case BAB :
                checkBillMet = SpringUtils.getBean("yssqMlEntityServiceImpl");
                break;
            case PPB:
                checkBillMet = SpringUtils.getBean("payProjectMlEntityServiceImpl");
                break;
            default:
//                checkBillMet = null;
//                checkBillMet = SpringUtils.getBean("projectQryServiceImpl");
                throw new GlobalException(400, "单据类型:" +  billType.getComment() + "不存在");
        }
        return checkBillMet;
    }
}
