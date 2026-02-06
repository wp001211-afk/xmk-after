package com.gg.grp.openDataRest.common.utils;

import org.apache.http.Consts;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.NameValuePair;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.config.*;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.message.BasicNameValuePair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import javax.net.ssl.*;
import java.net.URISyntaxException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Http请求处理工具类
 *
 * @author 2017
 * @date Created in 2021-04-18 00:34:41
 * @since 版本号
 */
public class HttpUtils {

    private static final Logger logger = LoggerFactory.getLogger(HttpUtils.class);

    private static CloseableHttpClient httpClient = null;
    private static RequestConfig requestConfig = null;

    static {
        try {
            TrustManager[] tm = {new MyX509TrustManager()};
            System.setProperty("https.protocols", "TLSv1");
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, tm, new SecureRandom());

            RegistryBuilder<ConnectionSocketFactory> registryBuilder = RegistryBuilder.create();
            Registry<ConnectionSocketFactory> registry = registryBuilder
                    .register("http", PlainConnectionSocketFactory.INSTANCE)
                    .register("https", new SSLConnectionSocketFactory(sslContext, new TrustAnyHostnameVerifier()))
                    .build();

            PoolingHttpClientConnectionManager connManager = new PoolingHttpClientConnectionManager(registry);
            SocketConfig socketConfig = SocketConfig.custom()
                    .setTcpNoDelay(true)
                    .build();

            MessageConstraints messageConstraints = MessageConstraints.custom()
                    .setMaxHeaderCount(200)
                    .setMaxLineLength(2000)
                    .build();
            ConnectionConfig connectionConfig = ConnectionConfig.custom()
                    .setMalformedInputAction(CodingErrorAction.IGNORE)
                    .setUnmappableInputAction(CodingErrorAction.IGNORE)
                    .setCharset(Consts.UTF_8)
                    .setMessageConstraints(messageConstraints)
                    .build();

            connManager.setDefaultSocketConfig(socketConfig);
            connManager.setDefaultConnectionConfig(connectionConfig);
            connManager.setMaxTotal(200);
            connManager.setDefaultMaxPerRoute(20);

            httpClient = HttpClients.custom()
                    .setConnectionManager(connManager)
                    .build();

            requestConfig = RequestConfig.custom()
                    .setConnectTimeout(30000)
                    .setConnectionRequestTimeout(10000)
                    .setSocketTimeout(10000)
                    .build();
        } catch (NoSuchAlgorithmException | KeyManagementException e) {
            e.printStackTrace();
        }
    }

    public static String sendPost(String url, Map<String, String> params, List<Header> headers) throws HttpException {
        return sendPost(url, paramsConverter(params), headers);
    }

    public static String sendPost(String url, List<NameValuePair> params, List<Header> headers) throws HttpException {
        try {
            ResponseHandler<String> basicResponseHandler = new BasicResponseHandler();
            HttpPost method = new HttpPost(url);
            builderRequestMethodHeader(method, headers);

            if (!CollectionUtils.isEmpty(params)) {
                method.setEntity(new UrlEncodedFormEntity(params, StandardCharsets.UTF_8));
            }

            method.setConfig(requestConfig);

            return httpClient.execute(method, basicResponseHandler);
        } catch (Exception e) {
            throw new HttpException("url: " + url + " - 请求异常 : " + e.getMessage(), e);
        }
    }

    private static List<NameValuePair> paramsConverter(Map<String, String> params) {
        List<NameValuePair> paramsList = new ArrayList<>();
        if (null == params || params.isEmpty()) {
            return paramsList;
        }
        Set<Map.Entry<String, String>> paramsSet = params.entrySet();
        for (Map.Entry<String, String> stringEntry : paramsSet) {
            paramsList.add(new BasicNameValuePair(stringEntry.getKey(), stringEntry.getValue()));
        }
        return paramsList;
    }

    private static void builderRequestMethodUri(HttpRequestBase method, String url, List<NameValuePair> params) throws HttpException {
        try {
            URIBuilder builder = new URIBuilder(url);
            if (!CollectionUtils.isEmpty(params)) {
                builder.addParameters(params);
            }
            method.setURI(builder.build());
        } catch (URISyntaxException e) {
            throw new HttpException("构建请求地址及参数错误 : " + e.getMessage(), e);
        }
    }

    private static void builderRequestMethodHeader(HttpRequestBase method, List<Header> headers) {
        if (!CollectionUtils.isEmpty(headers)) {
            for (Header header : headers) {
                method.addHeader(header);
            }
        }
    }

    public static class MyX509TrustManager implements X509TrustManager {

        @Override
        public void checkClientTrusted(X509Certificate[] x509Certificates, String s) {
        }

        @Override
        public void checkServerTrusted(X509Certificate[] x509Certificates, String s) {
        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public static class TrustAnyHostnameVerifier implements HostnameVerifier {
        @Override
        public boolean verify(String s, SSLSession sslSession) {
            return true;
        }
    }

}
