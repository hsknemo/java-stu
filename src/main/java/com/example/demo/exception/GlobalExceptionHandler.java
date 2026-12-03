package com.example.demo.exception;

import com.example.demo.response.Result;
import com.example.demo.response.ResultCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 自定义业务异常（Controller/Service层抛出，推荐）
     */
    @ExceptionHandler(BizException.class)
    public ResponseEntity<Result<?>> handleBizException(BizException e) {
        System.out.println("走到这里111");
        Result<?> result = Result.fail(e.getCode(), e.getMessage());
        return ResponseEntity.status(e.getHttpCode()).body(result);
    }

    /**
     * 场景1：Controller单个参数校验 @Validated + @NotBlank
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Result<?>> handleConstraintViolationException(ConstraintViolationException e) {
        System.out.println("走到这里222");
        String msg = e.getConstraintViolations().iterator().next().getMessage();
        Result<?> result = Result.fail(ResultCode.PARAM_ERROR.getCode(), msg);
        // 参数校验 → HTTP 400
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
    }

    /**
     * 场景2：DTO对象校验 @Valid
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Result<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        System.out.println("走到这里333");
        FieldError fieldError = e.getBindingResult().getFieldError();
        String msg = fieldError.getDefaultMessage();
        Result<?> result = Result.fail(ResultCode.PARAM_ERROR.getCode(), msg);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
    }

    /**
     * 场景3：表单绑定异常
     */
    @ExceptionHandler(BindException.class)
    public ResponseEntity<Result<?>> handleBindException(BindException e) {
        System.out.println("走到这里444");
        FieldError fieldError = e.getBindingResult().getFieldError();
        String msg = fieldError.getDefaultMessage();
        Result<?> result = Result.fail(ResultCode.FAIL.getCode(), msg);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
    }

    /**
     * 兜底：未知异常、系统异常
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result<?>> handleException(Exception e) {
        System.out.println("走到这里5555");
        e.printStackTrace();
        Result<?> result = Result.fail(ResultCode.FAIL.getCode(), "服务器内部异常");
        // 系统异常 HTTP 500
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
    }
}
