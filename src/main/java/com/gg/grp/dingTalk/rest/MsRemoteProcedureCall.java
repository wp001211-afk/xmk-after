package com.gg.grp.dingTalk.rest;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.dingTalk.Param.DingTalkPostMessageParams;
import com.gg.grp.dingTalk.Param.MessageSendCustom;
import com.gg.grp.dingTalk.enums.Jsfsfl;
import com.gg.grp.dingTalk.enums.Xxlx;
import com.gg.grp.dingTalk.service.IDingTalkStaffInfoService;
import com.gg.grp.dingTalk.template.Template2Creator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class MsRemoteProcedureCall {

    private Logger log = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private IDingTalkStaffInfoService dingTalkStaffInfoService;
//    @Autowired
//    private IPubObjFlowService pubObjFlowService;


    /**
     * 推送钉钉消息给学校平台
     * @param staffId 职员代码
     * @param billType 单据类型
     * @param billNo 单据编号
     * @param date 制单时间
     * @param titleMsg 模板头部信息
     * @param money 制单金额
     * @param people 制单人
     * @param zy  摘要
     * @param remark 退回原因
     * @param sentUrl 移动端跳转地址
     * @return
     */
    public String sendMsgSchool(String staffId, String billType, String billNo,
                                String date, String titleMsg, BigDecimal money,
                                String people, String zy , String remark,String sentUrl) {
        try {
            //查询不发送人员,过滤掉不发送人员
            String cards=null;
//            cards = "2000062,2003005,2015032,2016026,2017042";
//            cards=pubObjFlowService.findCardByGNFL(Jsfsfl.bfsxx.getCode());
            String[] str = staffId.split(",");
            StringBuilder newStaffIds = new StringBuilder();
            String newStaffId="";
            if (cards != null && cards.length()> 0) {
                for (String card : str) {
                    if(!cards.contains(card)){
                        if(newStaffIds.length()>0){
                            newStaffIds.append(","+card);
                        }else {
                            newStaffIds.append(card);
                        }
                    }
                }
                newStaffId= newStaffIds.toString();
            }else {
                newStaffId=staffId;
            }

            if(!"".equals(newStaffId)){
                DingTalkPostMessageParams dingTalkPostMessageParams = new DingTalkPostMessageParams();
                if(!"".equals(sentUrl)){
                    dingTalkPostMessageParams.setMsgtype("4");
                }else {
                    dingTalkPostMessageParams.setMsgtype("1");
                }
                String[] strs = newStaffId.split(",");
//                if( strs.length==1){
                    //判断是否需要发送短信或者钉钉,默认一起发送
//                    String cardSm = pubObjFlowService.findCardByGNFL(Jsfsfl.bjssmxx.getCode());
//                    String carddd = pubObjFlowService.findCardByGNFL(Jsfsfl.bjsddxx.getCode());
//                    if(cardSm.contains(strs[0])){
//                        dingTalkPostMessageParams.setXxlx(Xxlx.getXxlx(Xxlx.dd));
//                    }else if(carddd.contains(strs[0])) {
//                        dingTalkPostMessageParams.setXxlx(Xxlx.getXxlx(Xxlx.sms));
//                    }else {
//                        dingTalkPostMessageParams.setXxlx(Xxlx.getXxlx(Xxlx.sms,Xxlx.dd));
//                    }
//                }else {
//                    dingTalkPostMessageParams.setXxlx(Xxlx.getXxlx(Xxlx.sms,Xxlx.dd));
//                }

                dingTalkPostMessageParams.setXxlx(Xxlx.getXxlx(Xxlx.sms));
                List<Map<String,Object>> userinfoParams = new ArrayList<>();
                Map<String,Object> userinfoParam = new HashMap<>();
                userinfoParam.put("mxdxdl","all");
                userinfoParam.put("mxdxlx","2");
//                userinfoParam.put("mxdxz",newStaffId);
                userinfoParam.put("mxdxz","000326");
                userinfoParams.add(userinfoParam);
                dingTalkPostMessageParams.setUserid(userinfoParams);

                dingTalkPostMessageParams.setSender("浙江建设职业技术学院");
                dingTalkPostMessageParams.setTitle("审批提醒：您有"+ StringTool.getEHString(people)+"制单的"+billType+"审批");
                dingTalkPostMessageParams.setUrl(sentUrl);

                Map<String, Object> map = new HashMap<>();
                map.put("titleMsg",titleMsg+remark);
//                map.put("people", StringTool.getEHString(people));
//                map.put("date",date);
//                map.put("djlx",billType);
                map.put("lsh",billNo);
//                map.put("djzy",zy);
//                map.put("money",money);

                dingTalkPostMessageParams.setTemplateparam(map);

                String message=null;
                message = (String) dingTalkStaffInfoService.pushinform(dingTalkPostMessageParams);
                log.info("最后发送消息通知 这是结果{}",message);
            }
        }
        catch (Exception e) {
            log.info("最后发送消息通知 这是失败的结果{}",e.getMessage());
            return "推送消息失败:" + e.getMessage();
        }
        return "消息推送成功";
    }

    /**
     * 推送微信消息给学校平台<br>
     * @param staffId 职员代码
     * @param title 标题
     * @return
     */
    public String sendMsgSchool(String staffId, Template2Creator template, String title) {
        try {
            DingTalkPostMessageParams dingTalkPostMessageParams = new DingTalkPostMessageParams();
            dingTalkPostMessageParams.setMsgtype("1");
            dingTalkPostMessageParams.setXxlx(Xxlx.getXxlx(Xxlx.dd,Xxlx.sms));

            List<Map<String,Object>> userinfoParams = new ArrayList<>();
            Map<String,Object> userinfoParam = new HashMap<>();
            userinfoParam.put("mxdxdl","all");
            userinfoParam.put("mxdxlx","2");
            userinfoParam.put("mxdxz",staffId);
            userinfoParams.add(userinfoParam);
            dingTalkPostMessageParams.setUserid(userinfoParams);

            dingTalkPostMessageParams.setSender("财务处");
            dingTalkPostMessageParams.setTitle(title);

            dingTalkPostMessageParams.setTemplate(template);
            String message = (String) dingTalkStaffInfoService.pushInObjectForm(dingTalkPostMessageParams);
            log.info("最后发送消息通知 这是结果{}",message);
        }
        catch (Exception e) {
            log.info("最后发送消息通知 这是失败的结果{}",e.getMessage());
            return "推送消息失败:" + e.getMessage();
        }
        return "消息推送成功";
    }


    /**
     * 批量发送消息
     * @param messageSend 要发送的消息
     */
    public void batchSendMsg(List<MessageSendCustom> messageSend){
        messageSend.forEach(send->{
            DingTalkPostMessageParams dingTalkPostMessageParams = new DingTalkPostMessageParams();

            dingTalkPostMessageParams.setMsgtype("1");
            dingTalkPostMessageParams.setXxlx(Xxlx.getXxlx(Xxlx.sms));
            List<Map<String,Object>> userinfoParams = new ArrayList<>();
            Map<String,Object> userinfoParam = new HashMap<>();
            userinfoParam.put("mxdxdl","all");
            userinfoParam.put("mxdxlx","2");
            userinfoParam.put("mxdxz", send.getReceiver());
            userinfoParams.add(userinfoParam);
            dingTalkPostMessageParams.setUserid(userinfoParams);
            dingTalkPostMessageParams.setSender("计财处");
            dingTalkPostMessageParams.setTitle("预算执行提醒");
            dingTalkPostMessageParams.setTemplate(send.getTemplate());
            dingTalkPostMessageParams.setTemplatecode(send.getMbid());
            dingTalkPostMessageParams.setTemplateparam((JSONObject) JSONObject.toJSON((send.getTemplate())));
            try {
                Object result = dingTalkStaffInfoService.pushinform(dingTalkPostMessageParams);
                log.info((String) result);
            }catch (Exception e){
                log.info("最后发送消息通知 这是失败的结果{}",e.getMessage());
            }
        });
    }
}
