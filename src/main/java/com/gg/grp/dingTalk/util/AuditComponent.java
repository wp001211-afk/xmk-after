package com.gg.grp.dingTalk.util;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.core.JsonProcessingException;

import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.dingTalk.rest.MsRemoteProcedureCall;
import com.gg.grp.dingTalk.template.Template2Creator;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 审核信息提示
 */
@Component
public class AuditComponent {
    @Autowired
    private PubObjFlowEntityService pubObjFlowService;

//    @Autowired
//    private WiRemoteProcedureCall wiRemoteProcedureCall;
    @Autowired
    private MsRemoteProcedureCall remoteProcedureCall;


    /**
     * 提醒下一个审核人
     * @param modeCode 模型代码
     * @param billType 单据类型
     * @param billNo 单据编号
     * @param date 日期
     * @param money 金额
     * @param people 制单人
     * @param mlid 目录id
     * @param zy 单据摘要
     * @return
     */
    public String auditSchool( String modeCode, String billType , String billNo, String date, BigDecimal money,String people,String mlid,String zy){
//        String titleMsg = "您有一条待审核单据，请您通过线上及时查看";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
        String newDate = "";
        newDate=simpleDateFormat.format(new Date());
        String titleMsg = "您收到一条来自："+ StringTool.getEHString(people)+"发起的关于["+  BillnoType.findByCode(billType).getFlowName()+"]的审批";
        StringBuilder staffId = new StringBuilder();

        String sentUrL ="";
        PubObjFlowEntity pubObjFlowModel = pubObjFlowService
                .selectNowNodeByDjh(modeCode, String.valueOf(billType), mlid);
        String[] cards=null;
        if(pubObjFlowModel!=null){
            cards = pubObjFlowModel.getShr1().split(",");
        }
        if (cards != null && cards.length > 0) {
            for (String card : cards) {
                if (!StringUtils.isEmpty(card)) {
                    if(staffId.length()>0){
                        staffId.append(","+card);
                    }else {
                        staffId.append(card);
                    }
                }
            }
        }
        if(staffId.length()<=0){
            staffId.append(StringTool.getFHString(people));
            titleMsg="您有一条单据已终审";
        }else {
//            sentUrL= creatUrlByType(BillnoType.findByCode(Integer.valueOf(billType)),billNo);
            sentUrL= "";
        }
        StringBuilder errorMessage = new StringBuilder();
        errorMessage.append(remoteProcedureCall.sendMsgSchool(staffId.toString(),
                BillnoType.findByCode(Integer.valueOf(billType)).getComment(),
                billNo, date,titleMsg,money,people,zy,"",sentUrL));
        return errorMessage.toString();
    }

    private String creatUrlByType(BillnoType byCode, String billNo) {
//        String baseUrl =" http://192.168.2.105:8080/api/grp/oathLoginMobile?particulars=";
        String baseUrl ="https://cwnk-mobile.huvtc.edu.cn/api/grp/oathLoginMobile?particulars=";
        String target = byCode.getCode()+"billType"+billNo+"billno";
        return baseUrl+target;
    }


    /**
     * 退审提醒
     * @param billType 单据类型
     * @param billNo 单据编号
     * @param date 日期
     * @param money 金额
     * @param people 制单人
     * @param zy 单据摘要
     * @param remark 退审原因
     * @return
     */
    public String auditSchoolBack( String billType , String billNo, String date, BigDecimal money,String people,String zy,String remark){
        String titleMsg = "您有一条退回单据，请您通过线上及时查看，退回人："+ LoginInfo.getCurrEmployeeName() +"，";
        StringBuilder staffId = new StringBuilder();
        staffId.append(StringTool.getFHString(people));
        StringBuilder errorMessage = new StringBuilder();
        errorMessage.append(remoteProcedureCall.sendMsgSchool(staffId.toString(),
                                        BillnoType.findByCode(Integer.valueOf(billType)).getComment(), billNo, date,titleMsg,money,people,zy,remark,""));
        return errorMessage.toString();
    }


    /**
     * 提醒下一个审核人
     *
     * @param billNo     单据编号
     * @param mlid       目录id
     * @param modeCode   模型代码
     * @param billType   单据类型
     * @param date       单据日期
     * @param money      单据金额
     * @param people     制单人
     * @param billstatus 单据状态 （0-已提交 1-审核中）
     * @param reimbursementMode 判断线上线下
     * @return
     */
//    public String audit(String billNo, String mlid, String modeCode, Integer billType,
//                        String date, BigDecimal money, String people, String billstatus,String reimbursementMode) throws JsonProcessingException {
//        if("线上".equals(reimbursementMode)){
//            PubObjFlowEntity pubObjFlowModel = pubObjFlowService
//                    .selectNowNodeByDjh(modeCode, String.valueOf(billType), mlid);
//            String[] cards=null;
//            if(pubObjFlowModel!=null){
//                cards = pubObjFlowModel.getShr1().split(",");
//            }
//            String resultCards = null;
//            String title = null;
//            String content = null;
//            String autUrl = null;
//            // 还有没有审核人
//            if (cards != null && cards.length > 0) {
//                List<String> cardList = new ArrayList<>();
//                for (String card : cards) {
//                    if (!StringUtils.isEmpty(card)) {
//                        cardList.add(card);
//                    }
//                }
//                resultCards = JSON.toJSONString(cardList);
//                title = "报销单据审核流程流转提醒";
//                content = "您好，您有一条待审批单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",单据金额：" + money + ",制单人:" + people;
//                autUrl = "https://cw-m.hzpt.edu.cn/h5/hky/#/reimbursement/founds/auditDetail?type=" + billstatus + "&billno=" + billNo + "&billType=" + billType + "&";
//            } else {
//                //终审提醒
//                List<String> cardList = new ArrayList<>();
//                cardList.add(StringTool.getFHString(people));
//                resultCards = JSON.toJSONString(cardList);
//                title = "报销单据审核流程流转提醒";
//                content = "您好，您有一条已终审单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",单据金额：" + money + ",制单人:" + people;
//            }
////            return wiRemoteProcedureCall.sendMsg(resultCards, title, content, autUrl);
//            return "";
//        }
//       return "非线上模式不需要发送通知";
//    }

    /**
     * 退回提醒
     *
     * @param billNo     单据编号
     * @param mlid       目录id
     * @param modeCode   模型代码
     * @param billType   单据类型
     * @param date       单据日期
     * @param money      单据金额
     * @param people     制单人
     * @param billstatus 单据状态 （0-已提交 1-审核中）
     * @param reimbursementMode 判断线上线下
     * @return
     */
//    public String auditToBack(String billNo, String mlid, String modeCode, Integer billType,
//                        String date, BigDecimal money, String people, String billstatus,String reimbursementMode,String thyy) throws JsonProcessingException {
//        if("线上".equals(reimbursementMode)){
//            String autUrl = null;
//            List<String> cardList = new ArrayList<>();
//            cardList.add(StringTool.getFHString(people));
//            String resultCards = JSON.toJSONString(cardList);
//            String title = "单据审核流程流转提醒";
//            String content  = "您好，您有一条被退回单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",单据金额：" + money + ",制单人:" + people+",退回原因:"+thyy;
//            return wiRemoteProcedureCall.sendMsg(resultCards, title, content, autUrl);
//        }
//        return "非线上模式不需要发送通知";
//    }



    /**
     * 提醒下一个审核人 发放模块
     *
     * @param billNo     单据编号
     * @param mlid       目录id
     * @param modeCode   模型代码
     * @param billType   单据类型
     * @param date       单据日期
     * @param money      单据金额
     * @param people     制单人
     * @param billstatus 单据状态 （0-已提交 1-审核中）
     * @param reimbursementMode 判断线上线下
     * @return
     */
//    public String auditSalary(String billNo, String mlid, String modeCode, Integer billType,
//                              String date, BigDecimal money, String people, String billstatus, String billTypeId,String reimbursementMode) throws JsonProcessingException {
//        if("线上".equals(reimbursementMode)){
//            PubObjFlowEntity pubObjFlowModel = pubObjFlowService
//                    .selectNowNodeByDjh(modeCode, String.valueOf(billType), mlid);
//
//            String[] cards=null;
//            if(pubObjFlowModel!=null){
//                cards = pubObjFlowModel.getShr1().split(",");
//            }
//            String resultCards = null;
//            String title = null;
//            String content = null;
//            String autUrl = null;
//
//            if (cards != null && cards.length > 0) {
//                List<String> cardList = new ArrayList<>();
//                for (String card : cards) {
//                    if (!StringUtils.isEmpty(card)) {
//                        cardList.add(card);
//                    }
//                }
//                resultCards = JSON.toJSONString(cardList);
//                title = "发放单据审核流程流转提醒";
//                content = "您好，您有一条待审批单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",单据金额：" + money + ",制单人:" + people;
//                autUrl = "https://cw-m.hzpt.edu.cn/h5/hky/#/provide/auditDetail?type=" + billstatus + "&billno=" + billNo + "&billTypeId=" + billTypeId + "&billType=" + BillnoType.findByCode(billType).getComment() + "&";
//            } else {
//                List<String> cardList = new ArrayList<>();
//                cardList.add(StringTool.getFHString(people));
//                resultCards = JSON.toJSONString(cardList);
//                title = "发放单据审核流程流转提醒";
//                content = "您好，您有一条已终审单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",单据金额：" + money + ",制单人:" + people;
//            }
//            return wiRemoteProcedureCall.sendMsg(resultCards, title, content, autUrl);
//        }
//        return "非线上模式不需要发送通知";
//    }


    /**
     * 提醒下一个审核人    事前审批模块
     *
     * @param billNo     单据编号
     * @param mlid       目录id
     * @param modeCode   模型代码
     * @param billType   单据类型
     * @param date       单据日期
     * @param money      单据金额
     * @param people     制单人
     * @param billstatus 单据状态 （0-已提交 1-审核中）
     * @return
     */
//    public String auditBeforeBill(String billNo, String mlid, String modeCode, Integer billType,
//                        String date, BigDecimal money, String people, String billstatus) throws JsonProcessingException {
//        PubObjFlowEntity pubObjFlowModel = pubObjFlowService
//                    .selectNowNodeByDjh(modeCode, String.valueOf(billType), mlid);
//            String[] cards=null;
//            if(pubObjFlowModel!=null){
//                cards = pubObjFlowModel.getShr1().split(",");
//            }
//            String resultCards = null;
//            String title = null;
//            String content = null;
//            String autUrl = null;
//            // 还有没有审核人
//            if (cards != null && cards.length > 0) {
//                List<String> cardList = new ArrayList<>();
//                for (String card : cards) {
//                    if (!StringUtils.isEmpty(card)) {
//                        cardList.add(card);
//                    }
//                }
//                resultCards = JSON.toJSONString(cardList);
//                title = "报销单据审核流程流转提醒";
//                content = "您好，您有一条待审批单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",单据金额：" + money + ",制单人:" + people;
//                autUrl = "https://cw-m.hzpt.edu.cn/h5/hky/#/priorapproval/auditDetail?type="+billstatus+"&billno="+billNo+"&billType="+BillnoType.findByCode(billType).getModCode()+"&";
//            } else {
//                //终审提醒
//                List<String> cardList = new ArrayList<>();
//                cardList.add(StringTool.getFHString(people));
//                resultCards = JSON.toJSONString(cardList);
//                title = "报销单据审核流程流转提醒";
//                content = "您好，您有一条已终审单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",单据金额：" + money + ",制单人:" + people;
//            }
//            return wiRemoteProcedureCall.sendMsg(resultCards, title, content, autUrl);
//    }


    /**
     * 退回提醒    事前审批
     *
     * @param billNo     单据编号
     * @param mlid       目录id
     * @param modeCode   模型代码
     * @param billType   单据类型
     * @param date       单据日期
     * @param money      单据金额
     * @param people     制单人
     * @param billstatus 单据状态 （0-已提交 1-审核中）
     * @return
     */
//    public String auditToBackBeforeBill(String billNo, String mlid, String modeCode, Integer billType,
//                              String date, BigDecimal money, String people, String billstatus,String thyy) throws JsonProcessingException {
//            String autUrl = null;
//            List<String> cardList = new ArrayList<>();
//            cardList.add(StringTool.getFHString(people));
//            String resultCards = JSON.toJSONString(cardList);
//            String title = "单据审核流程流转提醒";
//            String content  = "您好，您有一条被退回单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",单据金额：" + money + ",制单人:" + people+",退回原因:"+thyy;
//            return wiRemoteProcedureCall.sendMsg(resultCards, title, content, autUrl);
//    }

    /**
     * 提醒下一个审核人    项目审批模块
     *
     * @param billNo     单据编号
     * @param mlid       目录id
     * @param modeCode   模型代码
     * @param billType   单据类型
     * @param date       单据日期
     * @param money      单据金额
     * @param people     制单人
     * @param billstatus 单据状态 （2-已提交 3-审核中）
     * @param checkPeople 审核人
     * @return
     */
//    public String auditProject(String billNo, String mlid, String modeCode, Integer billType,
//                                  String date, BigDecimal money, String people, String billstatus,String checkPeople) throws JsonProcessingException {
//        String resultCards = null;
//        String title = null;
//        String content = null;
//        String autUrl = null;
//        // 还有没有审核人
//        if (checkPeople != null && !"".equals(checkPeople)) {
//            List<String> cardList = new ArrayList<>();
//            cardList.add(StringTool.getFHString(checkPeople));
//            resultCards = JSON.toJSONString(cardList);
//            title = "报销单据审核流程流转提醒";
//            content = "您好，您有一条待审批单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",申报总金额：" + money + ",制单人:" + people;
//            autUrl = "https://cw-m.hzpt.edu.cn/h5/hky/#/projectAuditDetail?type="+billstatus+"&xmbh="+billNo+"&";
//        } else {
//            //终审提醒
//            List<String> cardList = new ArrayList<>();
//            cardList.add(StringTool.getFHString(people));
//            resultCards = JSON.toJSONString(cardList);
//            title = "报销单据审核流程流转提醒";
//            content = "您好，您有一条已终审单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",申报总金额：" + money + ",制单人:" + people;
//        }
//        return wiRemoteProcedureCall.sendMsg(resultCards, title, content, autUrl);
//    }


    /**
     * 退回提醒    项目审批
     *
     * @param billNo     单据编号
     * @param mlid       目录id
     * @param modeCode   模型代码
     * @param billType   单据类型
     * @param date       单据日期
     * @param money      单据金额
     * @param people     制单人
     * @param billstatus 单据状态 （0-已提交 1-审核中）
     * @return
     */
//    public String auditToBackProject(String billNo, String mlid, String modeCode, Integer billType,
//                                        String date, BigDecimal money, String people, String billstatus,String thyy) throws JsonProcessingException {
//        String autUrl = null;
//        List<String> cardList = new ArrayList<>();
//        cardList.add(StringTool.getFHString(people));
//        String resultCards = JSON.toJSONString(cardList);
//        String title = "单据审核流程流转提醒";
//        String content  = "您好，您有一条被退回单据，单据类型：" + BillnoType.findByCode(billType).getComment() + ",单据号：" + billNo + ",单据日期：" + date + ",申报总金额：" + money + ",制单人:" + people+",退回原因:"+thyy;
//        return wiRemoteProcedureCall.sendMsg(resultCards, title, content, autUrl);
//    }




    /**
     * 批量重新提醒  报销单模块
     *
     * @param billNo     单据编号
     * @param mlid       目录id
     * @param modeCode   模型代码
     * @param billType   单据类型
     * @param date       单据日期
     * @param money      单据金额
     * @param people     制单人
     * @return
     */
    public String auditBatchMsg(String billNo, String mlid, String modeCode, Integer billType,
                            String date, BigDecimal money, String people,String zy) throws JsonProcessingException {
        //        String titleMsg = "您有一条待审核单据，请您通过线上及时查看";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
        String newDate = "";
        newDate=simpleDateFormat.format(new Date());
        String titleMsg = "您有"+StringTool.getEHString(people)+"制单的"+BillnoType.findByCode(billType).getComment()+"长期未审批，"+ newDate+"，请您通过线上及时查看";
        StringBuilder staffId = new StringBuilder();

        String sentUrL ="";
        PubObjFlowEntity pubObjFlowModel = pubObjFlowService
                .selectNowNodeByDjh(modeCode, String.valueOf(billType), mlid);
        String[] cards=null;
        if(pubObjFlowModel!=null){
            cards = pubObjFlowModel.getShr1().split(",");
        }
        if (cards != null && cards.length > 0) {
            for (String card : cards) {
                if (!StringUtils.isEmpty(card)) {
                    if(staffId.length()>0){
                        staffId.append(","+card);
                    }else {
                        staffId.append(card);
                    }

                }
            }
        }
        if(staffId.length()<=0){
            staffId.append(StringTool.getFHString(people));
            titleMsg="您有一条单据已终审";
        }else {
            sentUrL= creatUrlByType(BillnoType.findByCode(billType),billNo);
        }
        StringBuilder errorMessage = new StringBuilder();
        errorMessage.append(remoteProcedureCall.sendMsgSchool(staffId.toString(),
                BillnoType.findByCode(billType).getComment(), billNo, date,titleMsg,money,people,zy,"",sentUrL));
        return errorMessage.toString();
    }


    public String finicalSendMsg(String staffId, Template2Creator template) {
        return remoteProcedureCall.sendMsgSchool(staffId, template, "");
    }
}
