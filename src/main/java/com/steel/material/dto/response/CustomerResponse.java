package com.steel.material.dto.response;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 客户 - 响应 DTO
 *
 * @author steel
 */
@Data
public class CustomerResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String code;
    private String industry;
    private String creditCode;
    private String contactPerson;
    private String contactPhone;
    private String email;
    private String address;
    private String demandDescription;
    private String level;
    private Integer status;
    private String remark;
    private String createBy;
    private LocalDateTime createTime;
    private String updateBy;
    private LocalDateTime updateTime;
}
