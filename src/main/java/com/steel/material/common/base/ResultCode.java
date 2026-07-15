package com.steel.material.common.base;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 响应码枚举 - 统一定义业务状态码
 *
 * @author steel
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    // ==================== 成功 ====================
    SUCCESS(200, "操作成功"),

    // ==================== 客户端错误 4xx ====================
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权，请先登录"),
    FORBIDDEN(403, "权限不足"),
    NOT_FOUND(404, "资源不存在"),

    // ==================== 服务端错误 5xx ====================
    ERROR(500, "服务器内部错误"),

    // ==================== 业务错误 1xxx ====================
    BIZ_ERROR(1000, "业务处理异常"),
    DATA_DUPLICATE(1001, "数据已存在"),
    DATA_NOT_FOUND(1002, "数据不存在"),
    PARAM_INVALID(1003, "参数校验失败");

    /** 状态码 */
    private final Integer code;

    /** 描述 */
    private final String message;
}
