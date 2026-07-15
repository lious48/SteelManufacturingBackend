package com.steel.material.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商实体 - 原料供应商、设备供应商等
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "t_supplier")
public class Supplier extends BaseEntity {

    /** 供应商名称 */
    @Column(name = "name", nullable = false, length = 200)
    private String name;

    /** 供应商编码 */
    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    /**
     * 供应商类型：RAW_MATERIAL-原料供应商,
     * EQUIPMENT-设备供应商, SERVICE-服务商
     */
    @Column(name = "type", length = 30)
    private String type;

    /** 统一社会信用代码 */
    @Column(name = "credit_code", unique = true, length = 50)
    private String creditCode;

    /** 联系人 */
    @Column(name = "contact_person", length = 50)
    private String contactPerson;

    /** 联系电话 */
    @Column(name = "contact_phone", length = 30)
    private String contactPhone;

    /** 邮箱 */
    @Column(name = "email", length = 100)
    private String email;

    /** 地址 */
    @Column(name = "address", length = 300)
    private String address;

    /** 供应的主要原料/产品 */
    @Column(name = "supply_items", length = 500)
    private String supplyItems;

    /** 信用等级 */
    @Column(name = "level", length = 20)
    private String level;

    /** 合作状态：1-合作中，0-已终止 */
    @Column(name = "status")
    private Integer status = 1;

    /** 备注 */
    @Column(name = "remark", length = 500)
    private String remark;
}
