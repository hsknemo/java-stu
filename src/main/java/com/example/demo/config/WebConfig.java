package com.example.demo.config;

import com.example.demo.interceptor.JwtInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Resource
    private JwtInterceptor jwtInterceptor;


    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        System.out.println("【启动】WebConfig addInterceptors 执行了！");
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/user")
                .excludePathPatterns("/user/login") // 登录接口放行
                .excludePathPatterns("/user/regis"); // 注册接口放行
    }
}
