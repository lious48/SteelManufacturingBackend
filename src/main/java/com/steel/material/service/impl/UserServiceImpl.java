package com.steel.material.service.impl;

import com.steel.material.common.base.ResultCode;
import com.steel.material.common.exception.BizException;
import com.steel.material.dto.request.LoginRequest;
import com.steel.material.dto.request.RegisterRequest;
import com.steel.material.dto.response.LoginResponse;
import com.steel.material.entity.User;
import com.steel.material.repository.UserRepository;
import com.steel.material.service.UserService;
import com.steel.material.util.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户业务实现
 *
 * @author steel
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @Override
    @Transactional
    public void register(RegisterRequest request) {
        // 1. 检查用户名是否已存在
        if (userRepository.existsByUsernameAndDeletedEquals(request.getUsername(), 0)) {
            throw new BizException(ResultCode.DATA_DUPLICATE, "用户名已存在：" + request.getUsername());
        }

        // 2. 构建用户实体
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setNickname(request.getNickname());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setStatus(1);
        user.setDeleted(0);

        // 3. 保存到数据库
        userRepository.save(user);
        log.info("[用户注册] 成功：{}", request.getUsername());
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        // 1. 根据用户名查找用户
        User user = userRepository.findByUsernameAndDeletedEquals(request.getUsername(), 0)
                .orElseThrow(() -> new BizException(ResultCode.UNAUTHORIZED, "用户名或密码错误"));

        // 2. 验证密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BizException(ResultCode.UNAUTHORIZED, "用户名或密码错误");
        }

        // 3. 检查用户状态
        if (user.getStatus() == null || user.getStatus() != 1) {
            throw new BizException(ResultCode.FORBIDDEN, "账号已被禁用，请联系管理员");
        }

        // 4. 生成 JWT Token
        String token = jwtUtils.generateToken(user.getId(), user.getUsername());
        log.info("[用户登录] 成功：{}", user.getUsername());

        // 5. 返回登录响应
        return LoginResponse.builder()
                .token(token)
                .userId(user.getId())
                .username(user.getUsername())
                .nickname(user.getNickname())
                .build();
    }
}
