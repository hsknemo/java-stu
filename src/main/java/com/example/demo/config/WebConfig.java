package com.example.demo.config;

import com.example.demo.interceptor.JwtInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.CollectionUtils;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;
import java.util.List;

/**
 * 注册 JWT 拦截器，拦截路径与白名单全部来自 application.yaml 的 jwt 节点
 */
@Slf4j
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Resource
    private JwtInterceptor jwtInterceptor;

    @Resource
    private JwtProperties jwtProperties;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        List<String> includePaths = jwtProperties.getIncludePaths();
        List<String> excludePaths = jwtProperties.getExcludePaths();

        // 没配拦截路径就不注册拦截器，避免 addPathPatterns 传空数组报错
        if (CollectionUtils.isEmpty(includePaths)) {
            log.warn("jwt.include-paths 未配置，JwtInterceptor 不会生效");
            return;
        }

        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns(includePaths.toArray(new String[0]))
                .excludePathPatterns(excludePaths == null
                        ? new String[0]
                        : excludePaths.toArray(new String[0]));

        log.info("JwtInterceptor 已注册，拦截路径={}，白名单={}", includePaths, excludePaths);
    }
}