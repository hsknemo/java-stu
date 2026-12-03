package com.example.demo.response;

import lombok.Getter;

/**
 * 全局响应码枚举
 */
@Getter
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    FAIL(500, "服务器内部错误"),

    // 参数相关
    PARAM_ERROR(400, "参数校验失败"),
    PARAM_NULL(400, "参数不能为空"),

    // 权限登录
    UNAUTHORIZED(401, "未登录或token失效"),
    FORBIDDEN(403, "权限不足，禁止访问"),

    // 数据
    DATA_NOT_EXIST(404, "数据不存在"),
    DATA_EXIST(405, "数据已存在");

    private final Integer code;
    private final String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
