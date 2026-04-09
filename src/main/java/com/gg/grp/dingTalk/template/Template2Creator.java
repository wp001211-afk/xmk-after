package com.gg.grp.dingTalk.template;

import com.gg.grp.dingTalk.util.DingTalkValue;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * <h2>钉钉消息模板=》发送给制单人</h2>
 * 【财务内控网报系统提示】<br>
 * 您好，您申请的单据<br>
 * 单据类型：${djlx}<br>
 * 单据号：${djh}<br>
 * 单据日期：${date}<br>
 * 单据金额：${money}<br>
 * 收到来自财务的如下通知：${msg}<br>
 *
 *  单据号：${djh}
 *  单据摘要：${djzy}
 *  单据金额：${money}
 *  制单人 ：${people}
 *  制单日期：${date}
 *  单据类型：${djlx}
 *  收到来自财务的如下通知：${msg}
 * @author zkk
 */
@Getter
@Setter
@ToString
public class Template2Creator extends Template{

    private String djh;
    private String djzy;
    private String people;
    private String djlx;
    private String date;
    private String money;
    private String titleMsg;
    @Override
    public String staticMbid(){
        return DingTalkValue.getMbid2();
    }

//    public static void main(String[] args) {
//        Template2Creator template2Creator = new Template2Creator();
//        template2Creator.setDjh("CS001");
//        template2Creator.setDate("20240209");
//        template2Creator.setMoney("20.0");
//        template2Creator.setDjlx("测试");
//        template2Creator.setMsg("模板设定测试");
//        System.out.println(JSON.toJSONString(template2Creator));
//
//
//        List<Map<String,Object>> userinfoParams = new ArrayList<>();
//        Map<String,Object> userinfoParam = new HashMap<>();
//        userinfoParam.put("mxdxdl","all");
//        userinfoParam.put("mxdxlx","2");
//        userinfoParam.put("mxdxz","000000");
//        userinfoParams.add(userinfoParam);
//
//        System.out.println(JSON.toJSONString(userinfoParams));
//    }
}
