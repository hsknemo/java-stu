package com.example.demo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * JWT 相关配置，对应 application.yaml 中的 jwt 节点
 */
@Data
@Component
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

    /**
     * 签名密钥，长度至少 32 位
     */
    private String secret;

    /**
     * 过期时间，单位毫秒
     */
    private Long expire = 86400000L;

    /**
     * 需要登录校验的接口路径（Ant 风格），默认全部拦截
     */
    private List<String> includePaths = new ArrayList<>(Collections.singletonList("/**"));

    /**
     * 免登录白名单，命中后直接放行
     */
    private List<String> excludePaths = new ArrayList<>();
}