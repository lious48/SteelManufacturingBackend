package com.steel.material.dto.response;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 产品 - 响应 DTO
 *
 * @author steel
 */
@Data
public class ProductResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String code;
    private String category;
    private String grade;
    private String standard;
    private String chemicalComposition;
    private String mechanicalProperty;
    private String specification;
    private String productionLine;
    private Integer status;
    private String remark;
    private String createBy;
    private LocalDateTime createTime;
    private String updateBy;
    private LocalDateTime updateTime;
}
