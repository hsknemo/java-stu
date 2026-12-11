package com.example.demo.interceptor;

import com.example.demo.response.Result;
import com.example.demo.utils.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * JWT 登录拦截器
 * 校验请求头 Authorization: Bearer xxx，校验通过后把用户信息放入 request 供后续接口使用
 */
@Component
public class JwtInterceptor implements HandlerInterceptor {

    private static final String AUTH_HEADER = "Authorization";
    private static final String TOKEN_PREFIX = "Bearer ";

    @Resource
    private JwtUtil jwtUtil;

    @Resource
    private ObjectMapper objectMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 跨域预检请求直接放行，否则浏览器 OPTIONS 请求会被拦成 401
        if (HttpMethod.OPTIONS.matches(request.getMethod())) {
            return true;
        }

        // 2. 取 token，兼容带 "Bearer " 前缀和不带前缀两种写法
        String token = request.getHeader(AUTH_HEADER);
        if (!StringUtils.hasText(token)) {
            return unauthorized(response, "未登录，请先登录");
        }
        token = token.trim();
        if (token.startsWith(TOKEN_PREFIX)) {
            token = token.substring(TOKEN_PREFIX.length()).trim();
        }
        if (!StringUtils.hasText(token)) {
            return unauthorized(response, "未登录，请先登录");
        }

        // 3. 解析并校验 token（只解析一次，异常即为无效，按原因返回提示）
        Claims claims;
        try {
            claims = jwtUtil.getClaimsByToken(token);
        } catch (ExpiredJwtException e) {
            return unauthorized(response, "登录已过期，请重新登录");
        } catch (Exception e) {
            return unauthorized(response, "token 无效");
        }

        // 4. 把用户信息放进 request，后续接口可直接取
        request.setAttribute("userId", claims.get("userId"));
        request.setAttribute("username", claims.get("username"));
        return true;
    }

    /**
     * 鉴权失败：直接往响应体写统一的 Result JSON，并返回 401 状态码
     */
    private boolean unauthorized(HttpServletResponse response, String msg) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setCharacterEncoding("UTF-8");
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter().write(objectMapper.writeValueAsString(Result.fail(401, msg)));
        response.getWriter().flush();
        return false;
    }
}