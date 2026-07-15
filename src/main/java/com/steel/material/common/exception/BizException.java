package com.steel.material.common.exception;

import com.steel.material.common.base.ResultCode;
import lombok.Getter;

/**
 * 自定义业务异常
 * <p>
 * 在 Service 层抛出，由 GlobalExceptionHandler 统一捕获并转换为 Result 响应。
 * </p>
 *
 * @author steel
 */
@Getter
public class BizException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /** 错误码 */
    private final Integer code;

    /** 错误信息 */
    private final String message;

    public BizException(String message) {
        super(message);
        this.code = ResultCode.BIZ_ERROR.getCode();
        this.message = message;
    }

    public BizException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    public BizException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }

    public BizException(ResultCode resultCode, String detail) {
        super(resultCode.getMessage() + "：" + detail);
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage() + "：" + detail;
    }
}
