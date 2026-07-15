package com.steel.material.dto.request;

import com.steel.material.common.base.BaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 原料 - 创建/更新请求
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RawMaterialRequest extends BaseRequest {

    private Long id;

    @NotBlank(message = "原料名称不能为空")
    @Size(max = 100, message = "原料名称不能超过100个字符")
    private String name;

    @NotBlank(message = "原料编码不能为空")
    @Size(max = 50, message = "原料编码不能超过50个字符")
    private String code;

    @NotBlank(message = "原料类型不能为空")
    private String type;

    /** 化学成分（JSON 字符串或描述文本） */
    private String chemicalComposition;

    /** 物理指标 */
    private String physicalProperty;

    /** 产地 */
    @Size(max = 200, message = "产地信息不能超过200个字符")
    private String origin;

    /** 计量单位 */
    @Size(max = 20, message = "计量单位不能超过20个字符")
    private String unit;

    /** 状态 */
    private Integer status;

    /** 备注 */
    @Size(max = 500, message = "备注不能超过500个字符")
    private String remark;

    /** 搜索关键字（用于分页查询） */
    private String keyword;
}
