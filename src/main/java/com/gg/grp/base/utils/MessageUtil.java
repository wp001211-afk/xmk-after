package com.gg.grp.base.utils;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.web.multipart.MultipartFile;


public class MessageUtil {

	private final static String BOUNDARY = UUID.randomUUID().toString().toLowerCase().replaceAll("-", "");
	private final static String PREFIX = "--";
	private final static String LINE_END = "\r\n";

	public static void main(String[] args) {

		// 获取access_token
		String tokenUrl = "http://ip:port/api/rest/token/getAccessToken";
		String param = "appkey=appkey&appsecret=appsecret";
		String accessToken = getToken(tokenUrl,param);
		
		// 获取第三方access_token
//		String tokenUrl = "http://ip:port/api/rest/token/getThirdPartToken";
//		String param = "accesstoken=accesstoken&tirdappkey=tirdappkey&thirdappsecret=thirdappsecret";
//		String accessToken = getToken(tokenUrl,param);
		
		String sendUrl = "http://ip:port/api/rest/message/sendMessage";
		//发送文本消息
		try {
			Map<String, String> requestText = new HashMap<String, String>();
			requestText.put("accesstoken", URLEncoder.encode(accessToken,"UTF-8"));
			requestText.put("xxlx", URLEncoder.encode("xxlx","UTF-8"));
			requestText.put("sender", URLEncoder.encode("sender","UTF-8"));
			JSONArray jsonArray = new JSONArray();
			JSONObject jsonObject = new JSONObject();
			jsonObject.put("mxdxdl","all");
			jsonObject.put("mxdxlx","0");
			jsonObject.put("mxdxz","0");
			jsonArray.add(jsonObject);
			requestText.put("userid",URLEncoder.encode(jsonArray.toString(),"UTF-8"));
			requestText.put("msgtype", "1");
			requestText.put("title", URLEncoder.encode("title","UTF-8"));
			requestText.put("templatecode", URLEncoder.encode("templatecode","UTF-8"));
			requestText.put("templateparam", URLEncoder.encode("{'参数名':'参数值','参数名':'参数值','参数名':'参数值'}","UTF-8"));
			requestText.put("url", URLEncoder.encode("url","UTF-8"));
			requestText.put("sfrz", "0");
			requestText.put("fsms", "0");
			requestText.put("dssj", "dssj");
			MessageUtil.sendRequest(sendUrl, requestText, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		//发送附件消息
//		try {
//			Map<String, String> requestText = new HashMap<String, String>();
//			requestText.put("accesstoken", URLEncoder.encode("accesstoken","UTF-8"));
//			requestText.put("xxlx", URLEncoder.encode("xxlx","UTF-8"));
//			requestText.put("sender", URLEncoder.encode("sender","UTF-8"));
//			JSONArray jsonArray = new JSONArray();
//			JSONObject jsonObject = new JSONObject();
//			jsonObject.put("mxdxdl","all");
//			jsonObject.put("mxdxlx","0");
//			jsonObject.put("mxdxz","0");
//			jsonArray.add(jsonObject);
//			requestText.put("userid",URLEncoder.encode(jsonArray.toString(),"UTF-8"));
//			requestText.put("msgtype", "2");
//			requestText.put("title", URLEncoder.encode("title","UTF-8"));
//			requestText.put("templatecode", URLEncoder.encode("templatecode","UTF-8"));
//			requestText.put("templateparam", URLEncoder.encode("{'参数名':'参数值','参数名':'参数值','参数名':'参数值'}","UTF-8"));
//			requestText.put("url", URLEncoder.encode("url","UTF-8"));
//			requestText.put("sfrz", "0");
//			requestText.put("fsms", "0");
//			requestText.put("dssj", "dssj");
//
//			MultipartFile multipartFile = null;//文件上传对象
//			Map<String, MultipartFile> requestFile = new HashMap<String, MultipartFile>();
//			requestFile.put("contentfile", multipartFile);
//
//			MessageUtil.sendRequest(sendUrl, requestText, requestFile);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

	}

	public static String getToken(String url,String par) {
		String result = "";
		HttpURLConnection httpConn = null;
		DataOutputStream out = null;
        BufferedReader in = null;
        try {
            URL urlObject = new URL(url);
            httpConn = (HttpURLConnection)urlObject.openConnection();
            httpConn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
            httpConn.setRequestMethod("POST");
            httpConn.setReadTimeout(30000);
            httpConn.setConnectTimeout(30000);
            httpConn.setDoOutput(true);
            httpConn.setDoInput(true);
            httpConn.setUseCaches(false);

            out = new DataOutputStream(httpConn.getOutputStream());
            if (par != null) {
                out.write(par.getBytes("UTF-8"));
            }
            out.flush();
            out.close();

            in = new BufferedReader(new InputStreamReader(httpConn.getInputStream(), "UTF-8"));
            String inputLine;
            while ((inputLine = in.readLine()) != null)
            {
                result = result + inputLine;
            }
            in.close();
            httpConn.disconnect();
        }
        catch (Exception e) {
            e.printStackTrace();
        }finally{
            if(httpConn!=null){
                httpConn.disconnect();
            }
            if(in != null){
                try {
                    in.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if(out != null){
                try {
                    out.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
		return result;

	}

	public static String sendRequest(String requestUrl,
			Map<String, String> requestText,
			Map<String, MultipartFile> requestFile) {
		HttpURLConnection conn = null;
		InputStream input = null;
		OutputStream os = null;
		BufferedReader br = null;
		StringBuffer buffer = null;
		try {
			URL url = new URL(requestUrl);
			conn = (HttpURLConnection) url.openConnection();

			conn.setDoOutput(true);
			conn.setDoInput(true);
			conn.setUseCaches(false);
			conn.setConnectTimeout(30000);
			conn.setReadTimeout(30000);
			conn.setRequestMethod("POST");
			conn.setRequestProperty("Accept", "*/*");
			conn.setRequestProperty("Connection", "keep-alive");
			conn.setRequestProperty("User-Agent",
					"Mozilla/4.0 (compatible; MSIE 5.0; Windows NT; DigExt)");
			conn.setRequestProperty("Charset", "UTF-8");
			conn.setRequestProperty("Content-Type",
					"multipart/form-data; boundary=" + BOUNDARY);
			conn.connect();

			os = new DataOutputStream(conn.getOutputStream());
			writeParams(requestText, os);
			writeFile(requestFile, os);
			String endTarget = PREFIX + BOUNDARY + PREFIX + LINE_END;
			os.write(endTarget.getBytes());
			os.flush();

			if (conn.getResponseCode() == 200) {
				input = conn.getInputStream();
			} else {
				input = conn.getErrorStream();
			}

			br = new BufferedReader(new InputStreamReader(input, "UTF-8"));
			buffer = new StringBuffer();
			String line = null;
			while ((line = br.readLine()) != null) {
				buffer.append(line);
			}
			System.out.println("######" + buffer.toString());

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (conn != null) {
					conn.disconnect();
					conn = null;
				}

				if (os != null) {
					os.close();
					os = null;
				}

				if (br != null) {
					br.close();
					br = null;
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}
		return buffer.toString();
	}

	private static void writeParams(Map<String, String> requestText,
			OutputStream os){
		try {
			String msg = "请求文本参数如下:\n";
			if (requestText == null || requestText.isEmpty()) {
				msg += "无";
			} else {
				StringBuilder requestParams = new StringBuilder();
				Iterator<Entry<String, String>> it = requestText.entrySet()
						.iterator();
				while (it.hasNext()) {
					Entry<String, String> entry = it.next();
					requestParams.append(PREFIX).append(BOUNDARY)
							.append(LINE_END);
					requestParams
							.append("Content-Disposition: form-data; name=\"")
							.append(entry.getKey()).append("\"")
							.append(LINE_END);
					requestParams.append(
							"Content-Type: text/plain; charset=utf-8").append(
							LINE_END);
					requestParams.append("Content-Transfer-Encoding: 8bit")
							.append(LINE_END);
					requestParams.append(LINE_END);
					requestParams.append(entry.getValue());
					requestParams.append(LINE_END);
				}
				os.write(requestParams.toString().getBytes());
				os.flush();
				msg += requestParams.toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeFile(Map<String, MultipartFile> requestFile,
			OutputStream os){
		InputStream is = null;
		try {
			String msg = "请求上传文件如下:\n";
			if (requestFile == null || requestFile.isEmpty()) {
				msg += "无";
			} else {
				StringBuilder requestParams = new StringBuilder();
				Iterator<Entry<String, MultipartFile>> it = requestFile
						.entrySet().iterator();
				while (it.hasNext()) {
					Entry<String, MultipartFile> entry = it.next();
					if (entry.getValue() == null) {
						continue;
					}
					requestParams.append(PREFIX).append(BOUNDARY)
							.append(LINE_END);
					requestParams
							.append("Content-Disposition: form-data; name=\"")
							.append(entry.getKey()).append("\"; filename=\"")
							.append(entry.getValue().getOriginalFilename())
							.append("\"").append(LINE_END);
					requestParams.append("Content-Type:")
							.append(entry.getValue().getContentType())
							.append(LINE_END);
					requestParams.append("Content-Transfer-Encoding: 8bit")
							.append(LINE_END);
					requestParams.append(LINE_END);
					os.write(requestParams.toString().getBytes());
					os.write(entry.getValue().getBytes());
					os.write(LINE_END.getBytes());
					os.flush();
					msg += requestParams.toString();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (is != null) {
					is.close();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

}
