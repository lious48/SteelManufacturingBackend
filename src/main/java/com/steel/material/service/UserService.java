package com.steel.material.service;

import com.steel.material.dto.request.LoginRequest;
import com.steel.material.dto.request.RegisterRequest;
import com.steel.material.dto.response.LoginResponse;

/**
 * 用户业务接口
 *
 * @author steel
 */
public interface UserService {

    /**
     * 用户注册
     *
     * @param request 注册请求
     */
    void register(RegisterRequest request);

    /**
     * 用户登录
     *
     * @param request 登录请求
     * @return 登录响应（含 JWT Token）
     */
    LoginResponse login(LoginRequest request);
}
