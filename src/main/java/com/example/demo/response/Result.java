package com.example.demo.response;

import lombok.Data;


/**
 * 通用返回结果封装类
 */
@Data
public class Result<T> {
    /**
     * 响应码：200成功，500服务异常，4xx参数错误/未登录
     */
    private Integer code;

    /**
     * 提示信息
     */
    private String msg;

    /**
     * 返回数据
     */
    private T data;

    // ========== 构造方法私有，禁止new创建，使用静态方法 ==========
    private Result() {}

    /**
     * 成功 带数据
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(ResultCode.SUCCESS.getCode());
        result.setMsg(ResultCode.SUCCESS.getMsg());
        result.setData(data);
        return result;
    }

    /**
     * 成功 不带数据
     */
    public static <T> Result<T> success() {
        return success(null);
    }

    /**
     * 失败 自定义code+msg
     */
    public static <T> Result<T> fail(Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }

    /**
     * 失败 使用枚举
     */
    public static <T> Result<T> fail(ResultCode resultCode) {
        return fail(resultCode.getCode(), resultCode.getMsg());
    }
}
