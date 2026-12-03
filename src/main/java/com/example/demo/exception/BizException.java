package com.example.demo.exception;

import com.example.demo.response.ResultCode;
import lombok.Data;

@Data
public class BizException extends RuntimeException {
    private Integer httpCode;
    private Integer code;

    public BizException(Integer httpCode, ResultCode resultCode) {
        super(resultCode.getMsg());
        this.httpCode = httpCode;
        this.code = resultCode.getCode();
    }

    public BizException(Integer httpCode, Integer code, String msg) {
        super(msg);
        this.httpCode = httpCode;
        this.code = code;
    }
}
