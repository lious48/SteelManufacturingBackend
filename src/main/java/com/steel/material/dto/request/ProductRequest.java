package com.steel.material.dto.request;

import com.steel.material.common.base.BaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 产品 - 创建/更新请求
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ProductRequest extends BaseRequest {

    private Long id;

    @NotBlank(message = "产品名称不能为空")
    @Size(max = 100, message = "产品名称不能超过100个字符")
    private String name;

    @NotBlank(message = "产品编码不能为空")
    @Size(max = 50, message = "产品编码不能超过50个字符")
    private String code;

    @NotBlank(message = "产品分类不能为空")
    private String category;

    /** 材料牌号/钢种 */
    @Size(max = 50, message = "牌号不能超过50个字符")
    private String grade;

    /** 执行标准 */
    @Size(max = 100, message = "执行标准不能超过100个字符")
    private String standard;

    /** 化学成分 */
    private String chemicalComposition;

    /** 力学性能 */
    private String mechanicalProperty;

    /** 规格 */
    @Size(max = 200, message = "规格信息不能超过200个字符")
    private String specification;

    /** 生产产线 */
    @Size(max = 100, message = "产线名称不能超过100个字符")
    private String productionLine;

    /** 状态 */
    private Integer status;

    /** 备注 */
    @Size(max = 500, message = "备注不能超过500个字符")
    private String remark;

    /** 搜索关键字 */
    private String keyword;
}
