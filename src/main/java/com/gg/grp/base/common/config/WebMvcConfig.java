package com.gg.grp.base.common.config;

import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
import com.gg.grp.base.common.serializer.LocalDateTimeSerializer;
import com.gg.grp.base.interceptor.ApiKeyInterceptor;
import com.gg.grp.base.interceptor.LoginInfoClearInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.HandlerTypePredicate;
import org.springframework.web.servlet.config.annotation.*;

import javax.annotation.PostConstruct;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * Web MVC配置类
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {



    @Autowired
    private ApiKeyInterceptor apiKeyInterceptor;
    /**
     * 配置路径匹配规则
     * 为所有RestController添加/api前缀
     */
    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.addPathPrefix("/api", HandlerTypePredicate.forAnnotation(RestController.class));
    }

    /**
     * 添加拦截器
     * @param registry 拦截器注册表
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册ThreadLocal清理拦截器，应用到所有路径
        registry.addInterceptor(new LoginInfoClearInterceptor())
                .addPathPatterns("/**");
        // API密钥拦截器，拦截 /open/audit/** 路径
        registry.addInterceptor(apiKeyInterceptor)
                .addPathPatterns("/api/open/audit/**");
    }
    
    @Value("${attachment.upload.path:upload/attachment}")
    private String uploadPath;
    
    private String absoluteUploadPath;
    
    @PostConstruct
    public void init() {
        // 将相对路径转换为绝对路径
        if (!uploadPath.startsWith("/")) {
            String userDir = System.getProperty("user.dir");
            absoluteUploadPath = userDir + "/" + (uploadPath.startsWith("./") ? uploadPath.substring(2) : uploadPath);
        } else {
            absoluteUploadPath = uploadPath;
        }
        
        // 确保路径以/结尾
        if (!absoluteUploadPath.endsWith("/")) {
            absoluteUploadPath += "/";
        }
        
        // 确保目录存在
        File dir = new File(absoluteUploadPath);
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (!created) {
                System.err.println("无法创建附件目录: " + absoluteUploadPath);
            } else {
                System.out.println("已创建附件目录: " + absoluteUploadPath);
            }
        }
        
        System.out.println("附件上传目录配置为: " + absoluteUploadPath);
    }
    
    /**
     * 添加静态资源处理器
     * @param registry 资源处理器注册表
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 如果确实需要配置静态资源访问，应确保路径正确
//        registry.addResourceHandler("/static/**")
//                .addResourceLocations("file:src/main/webapp/static/");

        registry.addResourceHandler("/static/**")
                .addResourceLocations("classpath:/static/");

    }

    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        // 1. 创建 FastJson 消息转换器
        FastJsonHttpMessageConverter fastConverter = new FastJsonHttpMessageConverter();

        // 2. 创建 FastJson 配置
        FastJsonConfig fastJsonConfig = new FastJsonConfig();

        // 3. 配置序列化规则
        fastJsonConfig.setSerializerFeatures(
                SerializerFeature.WriteMapNullValue,    // 必须先有这个，否则null字段会被过滤掉
                // 输出key时使用双引号
                SerializerFeature.QuoteFieldNames,
                SerializerFeature.PrettyFormat,    // 格式化输出
                SerializerFeature.WriteNullStringAsEmpty, // String null -> ""
                SerializerFeature.WriteNullListAsEmpty,    // List null -> []
                SerializerFeature.WriteNullBooleanAsFalse, // Boolean null -> false
                SerializerFeature.DisableCircularReferenceDetect, // 禁用循环引用
                SerializerFeature.WriteDateUseDateFormat  // 使用日期格式
        );

        // 4. 设置日期格式
        fastJsonConfig.setDateFormat("yyyy-MM-dd HH:mm:ss");
        // 5. 为LocalDateTime类型注册序列化器
        fastJsonConfig.getSerializeConfig().put(LocalDateTime.class, new LocalDateTimeSerializer());
        // 5. 设置字符集
        fastConverter.setDefaultCharset(StandardCharsets.UTF_8);

        // 6. 支持的类型
        fastConverter.setSupportedMediaTypes(Arrays.asList(
                MediaType.APPLICATION_JSON,
                MediaType.APPLICATION_JSON_UTF8,
                MediaType.APPLICATION_ATOM_XML,
                MediaType.APPLICATION_FORM_URLENCODED,
                MediaType.APPLICATION_OCTET_STREAM,
                MediaType.APPLICATION_PDF,
                MediaType.APPLICATION_RSS_XML,
                MediaType.APPLICATION_XHTML_XML,
                MediaType.APPLICATION_XML,
                MediaType.IMAGE_GIF,
                MediaType.IMAGE_JPEG,
                MediaType.IMAGE_PNG,
                MediaType.TEXT_HTML,
                MediaType.TEXT_PLAIN,
                MediaType.TEXT_XML
        ));

        // 获取全局SerializeConfig
        SerializeConfig serializeConfig = SerializeConfig.globalInstance;
        // 将Long和long类型使用自定义序列化器
        serializeConfig.put(Long.class, new LongToStringSerializer());
        serializeConfig.put(long.class, new LongToStringSerializer());


        fastJsonConfig.setSerializeConfig(serializeConfig);
        // 7. 应用配置
        fastConverter.setFastJsonConfig(fastJsonConfig);

        // 8. 将FastJson转换器添加到转换器列表中，并优先使用
        converters.add(0, fastConverter);
    }


    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 允许所有路径
                .allowedOriginPatterns("*") // 允许所有域名访问
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 允许的HTTP方法
                .allowedHeaders("*") // 允许所有请求头
                .exposedHeaders("Authorization")
                .allowCredentials(true) // 允许发送Cookie
                .maxAge(3600); // 预检请求的有效期，单位为秒
    }
}
