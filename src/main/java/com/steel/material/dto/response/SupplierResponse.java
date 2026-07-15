package com.steel.material.dto.response;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 供应商 - 响应 DTO
 *
 * @author steel
 */
@Data
public class SupplierResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String code;
    private String type;
    private String creditCode;
    private String contactPerson;
    private String contactPhone;
    private String email;
    private String address;
    private String supplyItems;
    private String level;
    private Integer status;
    private String remark;
    private String createBy;
    private LocalDateTime createTime;
    private String updateBy;
    private LocalDateTime updateTime;
}
