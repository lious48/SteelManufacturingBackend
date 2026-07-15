package com.steel.material.dto.request;

import com.steel.material.common.base.BaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客户 - 创建/更新请求
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerRequest extends BaseRequest {

    private Long id;

    @NotBlank(message = "客户名称不能为空")
    @Size(max = 200, message = "客户名称不能超过200个字符")
    private String name;

    @NotBlank(message = "客户编码不能为空")
    @Size(max = 50, message = "客户编码不能超过50个字符")
    private String code;

    /** 所属行业 */
    private String industry;

    /** 统一社会信用代码 */
    @Size(max = 50, message = "统一社会信用代码不能超过50个字符")
    private String creditCode;

    /** 联系人 */
    @Size(max = 50, message = "联系人姓名不能超过50个字符")
    private String contactPerson;

    /** 联系电话 */
    @Size(max = 30, message = "联系电话不能超过30个字符")
    private String contactPhone;

    /** 邮箱 */
    @Size(max = 100, message = "邮箱不能超过100个字符")
    private String email;

    /** 地址 */
    @Size(max = 300, message = "地址不能超过300个字符")
    private String address;

    /** 需求描述 */
    @Size(max = 500, message = "需求描述不能超过500个字符")
    private String demandDescription;

    /** 客户等级 */
    @Size(max = 20, message = "客户等级不能超过20个字符")
    private String level;

    /** 状态 */
    private Integer status;

    /** 备注 */
    @Size(max = 500, message = "备注不能超过500个字符")
    private String remark;

    /** 搜索关键字 */
    private String keyword;
}
