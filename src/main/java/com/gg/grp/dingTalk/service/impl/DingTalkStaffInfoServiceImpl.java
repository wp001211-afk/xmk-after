package com.gg.grp.dingTalk.service.impl;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.dingTalk.Param.DingTalkPostMessageParams;
import com.gg.grp.dingTalk.Vo.QueryResult;
import com.gg.grp.dingTalk.service.IDingTalkStaffInfoService;
import com.gg.grp.dingTalk.template.Template;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;


@Service
public class DingTalkStaffInfoServiceImpl implements IDingTalkStaffInfoService {

    private Logger log = LoggerFactory.getLogger(this.getClass());
    @Autowired
    RedisTemplate redisTemplate;
    @Value("${SmsPost.clientId}")
    private String appKey;
    @Value("${SmsPost.clientSecret}")
    private String appSecret;
    //获取应用有效凭证地址
    @Value("${SmsPost.postMessageGetTokenUrl}")
    private String getToken;
    //发送通知的地址
    @Value("${SmsPost.postMessageGetPostInform}")
    private String tokentopostinform;
    //查询发送结果地址
    @Value("${SmsPost.postMessageGetPostResult}")
    private String tokentopostresult;
    @Value("${SmsPost.postMessagembid}")
    private String mbid;





    @Override
    public Object pushinform(DingTalkPostMessageParams dingTalkPostMessageParams) throws Exception {


        log.info("xxlx{}",dingTalkPostMessageParams.getXxlx());
        log.info("userid{}", JSON.toJSONString(dingTalkPostMessageParams.getUserid()));
        log.info("sender{}",dingTalkPostMessageParams.getSender());
        log.info("msgtype{}",dingTalkPostMessageParams.getMsgtype());
        log.info("title{}",dingTalkPostMessageParams.getTitle());
        log.info("url{}",dingTalkPostMessageParams.getUrl());
        log.info("templatecode{}",dingTalkPostMessageParams.getTemplatecode());
        log.info("templateparam{}",JSON.toJSONString(dingTalkPostMessageParams.getTemplateparam()));


        String overallToken = (String) redisTemplate.opsForValue().get("overallToken");
        String token=null;
        if("".equals(overallToken)||overallToken==null){
            token = this.pushinforToken();
        }else {
            token=overallToken;
        }
        HashMap<String, Object> paramMap2 = new HashMap<>();
        log.info("accesstoken{}",token);

        paramMap2.put("accesstoken",token);
        paramMap2.put("xxlx", dingTalkPostMessageParams.getXxlx());
        paramMap2.put("userid",JSON.toJSONString(dingTalkPostMessageParams.getUserid()));
        paramMap2.put("sender",dingTalkPostMessageParams.getSender());
        paramMap2.put("msgtype",dingTalkPostMessageParams.getMsgtype());
        paramMap2.put("title",dingTalkPostMessageParams.getTitle());
        if(!"".equals(dingTalkPostMessageParams.getUrl())){
            paramMap2.put("url",dingTalkPostMessageParams.getUrl());
        }
        if (dingTalkPostMessageParams.getSfrz()!=null && "".equals(dingTalkPostMessageParams.getSfrz())){
            paramMap2.put("sfrz",dingTalkPostMessageParams.getSfrz());
        }
//        paramMap2.put("templatecode", mbid);
        if (StringTool.isNotEmpty(dingTalkPostMessageParams.getTemplatecode())){
            paramMap2.put("templatecode", dingTalkPostMessageParams.getTemplatecode());
        }
//        paramMap2.put("templateparam",JSON.toJSONString(dingTalkPostMessageParams.getTemplateparam()));

        Map<String, String > heads = new HashMap<>();
        heads.put("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
        String result2 = HttpRequest.post(this.tokentopostinform)
                .headerMap(heads,false)
                .form(paramMap2)//表单内容
                .timeout(3000)//超时，毫秒
                .execute().body();
        ObjectMapper objectMapper = new ObjectMapper();
        System.out.println("这是结果"+result2);
        log.info("发送消息通知 这是结果{}",result2);
        HashMap<String,Object> hashMap = objectMapper.readValue(result2, HashMap.class);
        log.info("发送消息通知 ==>{}",hashMap);
        if("0".equals(String.valueOf(hashMap.get("error_code").toString()))){
            TimeUnit.SECONDS.sleep(1);
            QueryResult result = sentResult(hashMap.get("res").toString());
            if("0".equals(result.getError_code())){
                result.getRes().forEach(res->{
                            log.info("查询结果列表 ==>{}",res);
                    }
                );
            }else {
                log.info("查询结果错误原因 ==>{}",getErrorMsg(result.getError_code()));
            }
            return "发送成功";
        }else {
            log.info("发送消息通知 失败原因==>{}",getErrorMsg(String.valueOf(hashMap.get("error_code").toString())));
            throw new Exception(getErrorMsg(String.valueOf(hashMap.get("error_code").toString())));
        }
    }


    @Override
    public Object pushInObjectForm(DingTalkPostMessageParams dingTalkPostMessageParams) throws Exception {
        log.info("xxlx{}",dingTalkPostMessageParams.getXxlx());
        log.info("userid{}", JSON.toJSONString(dingTalkPostMessageParams.getUserid()));
        log.info("sender{}",dingTalkPostMessageParams.getSender());
        log.info("msgtype{}",dingTalkPostMessageParams.getMsgtype());
        log.info("title{}",dingTalkPostMessageParams.getTitle());
        log.info("templatecode{}",dingTalkPostMessageParams.getTemplatecode());
        Template template = dingTalkPostMessageParams.getTemplate();
        log.info("templateparam{}",JSON.toJSONString(template));


        String overallToken = (String) redisTemplate.opsForValue().get("overallToken");
        String token=null;
        if("".equals(overallToken)||overallToken==null){
            token = this.pushinforToken();
        }else {
            token=overallToken;
        }
        HashMap<String, Object> paramMap2 = new HashMap<>();
        log.info("accesstoken{}",token);

        paramMap2.put("accesstoken",token);
        paramMap2.put("xxlx", dingTalkPostMessageParams.getXxlx());
        paramMap2.put("userid",JSON.toJSONString(dingTalkPostMessageParams.getUserid()));
        paramMap2.put("sender",dingTalkPostMessageParams.getSender());
        paramMap2.put("msgtype",dingTalkPostMessageParams.getMsgtype());
        paramMap2.put("title",dingTalkPostMessageParams.getTitle());
        paramMap2.put("templatecode", template.staticMbid());
        paramMap2.put("templateparam",JSON.toJSONString(template));

        Map<String, String > heads = new HashMap<>();
        heads.put("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
        String result2 = HttpRequest.post(this.tokentopostinform)
                .headerMap(heads,false)
                .form(paramMap2)//表单内容
                .timeout(3000)//超时，毫秒
                .execute().body();
        ObjectMapper objectMapper = new ObjectMapper();
        System.out.println("这是结果"+result2);
        log.info("发送消息通知 这是结果{}",result2);
        HashMap<String,Object> hashMap = objectMapper.readValue(result2, HashMap.class);
        log.info("发送消息通知 ==>{}",hashMap);
        if("0".equals(String.valueOf(hashMap.get("error_code").toString()))){
            TimeUnit.SECONDS.sleep(1);
            QueryResult result = sentResult(hashMap.get("res").toString());
            if("0".equals(result.getError_code())){
                result.getRes().forEach(res->{
                            log.info("查询结果列表 ==>{}",res);
                        }
                );
            }else {
                log.info("查询结果错误原因 ==>{}",getErrorMsg(result.getError_code()));
            }
            return "发送成功";
        }else {
            log.info("发送消息通知 失败原因==>{}",getErrorMsg(String.valueOf(hashMap.get("error_code").toString())));
            throw new Exception(getErrorMsg(String.valueOf(hashMap.get("error_code").toString())));
        }
    }

    /**
     * 根据任务id查询结果
     * @param messageTaskId
     * @return
     * @throws Exception
     */
    public  QueryResult sentResult(String messageTaskId) throws Exception {
        String overallToken = (String) redisTemplate.opsForValue().get("overallToken");
        String token=null;
        if("".equals(overallToken)||overallToken==null){
            token = this.pushinforToken();
        }else {
            token=overallToken;
        }
        log.info("accesstoken{}",token);
        log.info("key{}",messageTaskId);
        HashMap<String, Object> paramMap2 = new HashMap<>();
        paramMap2.put("accesstoken",token);
        paramMap2.put("key",messageTaskId);
        paramMap2.put("currentPage",1);
        //发送消息默认不超过20人
        paramMap2.put("pageSize",20);
        Map<String, String > heads = new HashMap<>();
        heads.put("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
        String result2 = HttpRequest.post(this.tokentopostresult)
                .headerMap(heads,false)
                .form(paramMap2)//表单内容
                .timeout(20000)//超时，毫秒
                .execute().body();
        ObjectMapper objectMapper = new ObjectMapper();
        System.out.println("这是结果"+result2);
        log.info("查询发送通知结果返回 这是结果{}",result2);
        QueryResult hashMap = objectMapper.readValue(result2, QueryResult.class);
        log.info("发送通知结果返回 ==>{}",hashMap);
        return hashMap;
//        return null;
    }

    /**
     * 获取获取应用有效凭证
     * @return
     * @throws Exception
     */
    public String pushinforToken() throws Exception{
        HashMap<String, Object> paramMap = new HashMap<>();
        log.info("appkey{}",appKey);
        log.info("appsecret{}",appSecret);
        paramMap.put("appkey",this.appKey);
        paramMap.put("appsecret", this.appSecret);

        Map<String, String > heads = new HashMap<>();
        heads.put("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
        String result = HttpRequest.post(this.getToken)
                .headerMap(heads,false)
                .form(paramMap)//表单内容
                .timeout(2000)//超时，毫秒
                .execute().body();
        ObjectMapper objectMapper = new ObjectMapper();
        System.out.println("这是结果"+result);
        log.info("获取获取应用有效凭证 这是结果{}",result);
        HashMap<String,Object> hashMap = objectMapper.readValue(result, HashMap.class);
        System.out.println("==>"+hashMap);
        log.info("获取获取应用有效凭证 ==>{}",hashMap);
        if (hashMap.get("access_token") == null) {
            log.info("获取获取应用有效凭证 主体access_token获取失败:{}",getErrorMsg(String.valueOf(hashMap.get("error_code").toString())));
            throw new Exception("主体access_token获取失败:"+getErrorMsg(String.valueOf(hashMap.get("error_code").toString()))+"--->"+hashMap.get("error_msg").toString());
        }
        //全局token有次数限制一天2000
        redisTemplate.opsForValue().set("overallToken", hashMap.get("access_token").toString(),Long.valueOf(hashMap.get("expire_in").toString())-200, TimeUnit.SECONDS);
        return hashMap.get("access_token").toString();
//        return null;
    }


    public static void main(String[] args) throws Exception {

//        String result ="{\n" +
//                "\"access_token\":\"ACCESS_TOKEN\",\n" +
//                "\"expires_in\":7200\n" +
//                "}";
//        ObjectMapper objectMapper = new ObjectMapper();
//        //log.info("根据微信凭证，获取微信返回的工号结果集 这是结果 {}",result);
//        System.out.println("根据微信凭证，获取微信返回的工号结果集，  这是结果"+result);
//        HashMap<String,Object> hashMap = objectMapper.readValue(result, HashMap.class);
//        //log.info("==> 根据微信凭证，获取微信返回的工号结果集{}",hashMap);
//        System.out.println("==>"+hashMap.get("access_token").toString());

//        HashMap<String, Object> paramMap = new HashMap<>();
//        //http://125.124.57.10:8021/grp/indexController/qryIndex?pages=1&pageNum=20&condition=
//        paramMap.put("pages",1);
//        paramMap.put("pageNum", 20);
//        paramMap.put("condition","妇联");
//        Map<String, String > heads = new HashMap<>();
//        heads.put("Cookie", "custom.session=f99b07e8-ccfe-4598-b39b-586613d9d222");
////        log.info("获取用户信息凭证 这是回调路径为加密{}",urI);
////        paramMap.put("redirect_uri",urI);
//        String result = HttpRequest.get("http://125.124.57.10:8021/grp/indexController/qryIndex")
//                .form(paramMap)//表单内容
//                .headerMap(heads,false)
//                .timeout(20000)//超时，毫秒
//                .execute().body();
//        ObjectMapper objectMapper = new ObjectMapper();
//        System.out.println("这是结果"+result);
////        log.info("获取用户信息凭证 这是结果{}",result);
//        HashMap<String,Object> hashMap = objectMapper.readValue(result, HashMap.class);
//        System.out.println("==>"+hashMap);




//        String result = "{\n" +
//                "\"id\":\"testuser\",\n" +
//                "\"attributes\":" +
//                "[\n" +
//                "{\"CODE\":\"testuser\"},\n" +
//                "{\"DWH\":\"xx\"},\n" +
//                "{\"XM\":\"testuser\"},\n" +
//                "{\"ZJHM\":\"xx\"}\n" +
//                "]\n" +
//                "}\n" ;

//        String result = "{\n" +
//                "\"errorcode\":\"\",\n" +
//                "\"errormsg\":\"\"\n" +
//                "}";
//        String result ="{\n" +
//                "\"access_token\":\"ACCESS_TOKEN\",\n" +
//                "\"expires_in\":7200\n" +
//                "}";
//                ObjectMapper objectMapper = new ObjectMapper();
//        System.out.println("这是结果"+result);
////        log.info("获取用户信息凭证 这是结果{}",result);
//        SsoZfUserResultParams hashMap = objectMapper.readValue(result, SsoZfUserResultParams.class);
//
//        System.out.println("==>"+hashMap.getAttributes());
//
//        if( hashMap.getAttributes()!=null){
//            hashMap.getAttributes().stream().filter(m->{
//                if(m.keySet().toString().equals("CODE"))
//                {
//                    return true;
//                }else {
//                    return false;
//                }
//            });
//            System.out.println(hashMap.getAttributes().get(0).get("CODE"));
//        }


//        ObjectMapper objectMapper = new ObjectMapper();
//        System.out.println("这是结果"+result);
////        log.info("获取用户信息凭证 这是结果{}",result);
//        HashMap<String,Object> hashMap = objectMapper.readValue(result, HashMap.class);
//        System.out.println("==>"+hashMap);
////        log.info("获取用户信息凭证 ==>{}",hashMap);
//        if (hashMap.get("access_token") == null ||"".equals(hashMap.get("access_token").toString())) {
//            throw new Exception("用户信息access_token获取失败");
//        }



       // DingTalkStaffInfoServiceImpl dingTalkStaffInfoService = new DingTalkStaffInfoServiceImpl();

        //发送通知的测试
//      String result ="{\"access_token\": \"MU05eDM0MTQ1MVZ6RUthR3RXZzUzdGwxRWhKQXJjZkVNandLOU9oL0N0dXllcGxIWFZyTVhBPT0=\", \"error_msg\": \"成功\", \"error_code\": \"0\", \"expire_in\": \"7200\" }";
//      ObjectMapper objectMapper = new ObjectMapper();
//        System.out.println("这是结果"+result);
//
//        HashMap<String,Object> hashMap = objectMapper.readValue(result, HashMap.class);
//        System.out.println("==>"+hashMap);
//        System.out.println(dingTalkStaffInfoService.getErrorMsg(String.valueOf(hashMap.get("error_code").toString())));
//        System.out.println(hashMap.get("access_token").toString());
//        System.out.println(hashMap.get("expire_in").toString());
//        if (hashMap.get("access_token") == null) {
//            throw new Exception("主体access_token获取失败:"+dingTalkStaffInfoService.getErrorMsg(String.valueOf(hashMap.get("error_code").toString())));
//        }

//        String result = "{\n" +
//                "    \"res\": [\n" +
//                "        {\n" +
//                "            \"cjsj\": \"2022-05-23 15:48:01\",\n" +
//                "            \"xxzt\": \"失败\",\n" +
//                "            \"sendid\": \"85D53130C7D34B00A7D2035EC3DF2B4C\",\n" +
//                "            \"xxpzmc\": \"测试\",\n" +
//                "            \"xxrzxq\": \"测试发送失败。{\\\"Message\\\":\\\"java.net.ConnectException: Connection refused: connect\\\",\\\"Code\\\":\\\"false\\\"}\",\n" +
//                "            \"xxyh\": \"1305\",\n" +
//                "            \"xxbt\": \"消息通知\",\n" +
//                "            \"id\": \"F7FFA64643F249B18DAAC5593D89E2E9\"\n" +
//                "        }\n" +
//                "    ],\n" +
//                "    \"error_msg\": \"成功\",\n" +
//                "    \"error_code\": \"0\"\n" +
//                "}\n";
//
//        ObjectMapper objectMapper = new ObjectMapper();
//        QueryResult hashMap = objectMapper.readValue(result, QueryResult.class);
//        System.out.println("code:"+hashMap.getError_code());
//        System.out.println(hashMap.getRes().get(0).getCjsj());
//        hashMap.getRes().forEach(res->{
//            System.out.println("==>"+res);
//                }
//        );
//        DingTalkPostMessageParams dingTalkPostMessageParams = new DingTalkPostMessageParams();
//        dingTalkPostMessageParams.setMsgtype("1");
//        dingTalkPostMessageParams.setXxlx("dd");
//
//        List<Map<String,Object>> userinfoParams = new ArrayList<>();
//        Map<String,Object> userinfoParam = new HashMap<>();
//        userinfoParam.put("mxdxl","teacher");
//        userinfoParam.put("mxdxlx","2");
//        userinfoParam.put("mxdxz","421567");
//        userinfoParams.add(userinfoParam);
//        dingTalkPostMessageParams.setUserid(userinfoParams);
//
//        dingTalkPostMessageParams.setSender("通知处");
//        dingTalkPostMessageParams.setTitle("对接通知测试");
//
//        Map<String, Object> map = new HashMap<>();
//        map.put("shzt","待审核");
//        map.put("djlx","测试经费报销单");
//        map.put("djh","BXD202009240067");
//        map.put("date","2023-02-16");
//        map.put("money",65);
//        map.put("peopel","[001]测试账号");
//        dingTalkPostMessageParams.setTemplateparam(map);
//        System.out.println(JSONArray.parseArray(JSON.toJSONString(dingTalkPostMessageParams.getUserid())));
//        System.out.println(JSON.toJSONString(dingTalkPostMessageParams.getTemplateparam()));

       // String result2 = "{\"res\":[{\"cjsj\":\"2023-05-16 21:56:49\",\"xxzt\":\"成功\",\"sendid\":\"357A86AFBD644F7D822FF77B5A040160\",\"cfcgbj\":\"1\",\"xxpzmc\":\"钉钉\",\"xxrzxq\":\"钉钉发送成功\",\"xxyh\":\"421567\",\"xxbt\":\"对接通知测试\",\"id\":\"E953B23229994DC198CDA858C58A1563\"},{\"cjsj\":\"2023-05-16 21:56:49\",\"xxzt\":\"成功\",\"sendid\":\"357A86AFBD644F7D822FF77B5A040160\",\"cfcgbj\":\"1\",\"xxpzmc\":\"钉钉\",\"xxrzxq\":\"钉钉发送成功\",\"xxyh\":\"421567\",\"xxbt\":\"对接通知测试\",\"id\":\"E953B23229994DC198CDA858C58A1563\"}],\"error_msg\":\"成功\",\"error_code\":\"0\"}";


//        Map<String, String > heads = new HashMap<>();
//        ObjectMapper objectMapper = new ObjectMapper();
//        HashMap<String,Object> hashMap = objectMapper.readValue(str, HashMap.class);
//        System.out.println("==>"+hashMap);
//
//        System.out.println(hashMap.get("res").toString());
//        List<String> hashMaps = Arrays.asList(hashMap.get("res").toString());;
//        //hashMap.get()
////        JSONArray res = JSONArray.parseArray(hashMap.get("res").toString());
//        JSONObject jsonObject = JSONObject.parseObject(str);
//        JSONArray jsonArray = JSONArray.parseArray(jsonObject.getString("res"));
//        System.out.println( jsonArray);

//        ObjectMapper objectMapper = new ObjectMapper();
//        System.out.println("这是结果"+result2);
//        QueryResult hashMap = objectMapper.readValue(result2, QueryResult.class);
//        System.out.println(hashMap);



    }



    /**
     * 错误
     * @param errCode
     * @return
     */
    public String getErrorMsg(String errCode) {
        String msg = null;
        switch (errCode) {
            case "-1":
                msg = "系统繁忙，请稍后重试";
                break;
            case "0":
                msg = "成功";
                break;
            case "4000":
                msg = "不合法的参数";
                break;
            case "4001":
                msg = "该应用已停用或appkey/appsecret有误";
                break;
            case "4002":
                msg="无效的请求";
                break;
            case "4003":
                msg="无效的access_token";
                break;
            case "4004":
                msg="该access_token已过期";
                break;
            case "4005":
                msg="当前accesstoken未被允许使用此种消息";
                break;
            case "4006":
                msg="该appkey未被允许调用此接口";
                break;
            case "4007":
                msg="当前访问者IP访问受限";
                break;
            case "4008":
                msg="错误的消息类型";
                break;
            case "4009":
                msg="文件上传失败或文件缺失";
                break;
            case "4010":
                msg="未找到当前第三方appkey的配置信息";
                break;
            case "4011":
                msg="消息实体解析失败";
                break;
            case "4012":
                msg="模板不存在或已停用";
                break;
            case "4013":
                msg="文本消息和链接消息必须传模板";
                break;
            case "4014":
                msg="除企业微信、钉钉和邮箱外，其他类型不支持附件";
                break;
            case "4020":
                msg="参数长度超标,请检查参数长度";
                break;
            case "40211":
                msg="不存在的消息";
                break;

            default:
                msg = "未知错误";
        }
        return msg;
    }


}
