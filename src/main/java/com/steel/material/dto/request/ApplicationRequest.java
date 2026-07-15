package com.steel.material.dto.request;

import com.steel.material.common.base.BaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 应用领域 - 创建/更新请求
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ApplicationRequest extends BaseRequest {

    private Long id;

    @NotBlank(message = "领域名称不能为空")
    @Size(max = 100, message = "领域名称不能超过100个字符")
    private String name;

    @NotBlank(message = "领域编码不能为空")
    @Size(max = 50, message = "领域编码不能超过50个字符")
    private String code;

    @NotBlank(message = "领域类型不能为空")
    private String type;

    /** 应用场景描述 */
    private String scene;

    /** 性能要求 */
    private String requirement;

    /** 典型用钢品种 */
    @Size(max = 200, message = "典型用钢品种不能超过200个字符")
    private String typicalSteel;

    /** 市场需求描述 */
    private String marketDemand;

    /** 状态 */
    private Integer status;

    /** 备注 */
    @Size(max = 500, message = "备注不能超过500个字符")
    private String remark;

    /** 搜索关键字 */
    private String keyword;
}
