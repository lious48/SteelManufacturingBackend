package com.steel.material.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户实体 - 系统登录用户
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "t_user")
public class User extends BaseEntity {

    /** 用户名（唯一） */
    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    /** 密码（BCrypt 加密） */
    @Column(name = "password", nullable = false, length = 200)
    private String password;

    /** 昵称 */
    @Column(name = "nickname", length = 50)
    private String nickname;

    /** 邮箱 */
    @Column(name = "email", length = 100)
    private String email;

    /** 手机号 */
    @Column(name = "phone", length = 20)
    private String phone;

    /** 头像 URL */
    @Column(name = "avatar", length = 255)
    private String avatar;

    /** 状态：1-启用，0-禁用 */
    @Column(name = "status")
    private Integer status = 1;
}
