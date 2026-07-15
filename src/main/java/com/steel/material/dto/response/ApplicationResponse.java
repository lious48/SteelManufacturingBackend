package com.steel.material.dto.response;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 应用领域 - 响应 DTO
 *
 * @author steel
 */
@Data
public class ApplicationResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String code;
    private String type;
    private String scene;
    private String requirement;
    private String typicalSteel;
    private String marketDemand;
    private Integer status;
    private String remark;
    private String createBy;
    private LocalDateTime createTime;
    private String updateBy;
    private LocalDateTime updateTime;
}
