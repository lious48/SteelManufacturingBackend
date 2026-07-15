package com.steel.material.common.base;

import lombok.Data;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/**
 * 分页响应封装
 *
 * @param <T> 数据类型
 * @author steel
 */
@Data
public class PageResponse<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 数据列表 */
    private List<T> records;

    /** 当前页码 */
    private Integer pageNum;

    /** 每页条数 */
    private Integer pageSize;

    /** 总记录数 */
    private Long total;

    /** 总页数 */
    private Integer pages;

    public PageResponse() {
        this.records = Collections.emptyList();
    }

    public PageResponse(List<T> records, Integer pageNum, Integer pageSize, Long total) {
        this.records = records;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.total = total;
        this.pages = (int) ((total + pageSize - 1) / pageSize);
    }
}