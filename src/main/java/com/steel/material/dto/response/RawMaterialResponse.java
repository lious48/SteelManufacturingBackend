package com.steel.material.dto.response;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 原料 - 响应 DTO
 *
 * @author steel
 */
@Data
public class RawMaterialResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String code;
    private String type;
    private String chemicalComposition;
    private String physicalProperty;
    private String origin;
    private String unit;
    private Integer status;
    private String remark;
    private String createBy;
    private LocalDateTime createTime;
    private String updateBy;
    private LocalDateTime updateTime;
}
