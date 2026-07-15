package com.steel.material.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客户实体 - 下游用钢企业
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "t_customer")
public class Customer extends BaseEntity {

    /** 客户名称 */
    @Column(name = "name", nullable = false, length = 200)
    private String name;

    /** 客户编码 */
    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    /**
     * 所属行业：CONSTRUCTION-建筑, AUTOMOBILE-汽车,
     * SHIPBUILDING-船舶, HOME_APPLIANCE-家电,
     * MACHINERY-机械制造, ENERGY-能源, OTHER-其他
     */
    @Column(name = "industry", length = 30)
    private String industry;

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

    /** 需求钢种描述 */
    @Column(name = "demand_description", length = 500)
    private String demandDescription;

    /** 客户等级：VIP、A、B、C */
    @Column(name = "level", length = 20)
    private String level;

    /** 合作状态：1-合作中，0-已终止 */
    @Column(name = "status")
    private Integer status = 1;

    /** 备注 */
    @Column(name = "remark", length = 500)
    private String remark;
}
