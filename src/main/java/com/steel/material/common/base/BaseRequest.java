package com.steel.material.common.base;

import lombok.Data;

import java.io.Serializable;

/**
 * 分页请求基类
 *
 * @author steel
 */
@Data
public class BaseRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 当前页码（从 1 开始） */
    private Integer pageNum = 1;

    /** 每页条数 */
    private Integer pageSize = 10;
}
