package com.steel.material.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 原料实体 - 铁矿石、焦炭、废钢、合金等
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "t_raw_material")
public class RawMaterial extends BaseEntity {

    /** 原料名称 */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /** 原料编码（唯一） */
    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    /**
     * 原料类型：IRON_ORE-铁矿石, COKE-焦炭,
     * SCRAP_STEEL-废钢, ALLOY-合金, FLUX-熔剂, OTHER-其他
     */
    @Column(name = "type", nullable = false, length = 30)
    private String type;

    /** 化学成分描述（JSON 或文本） */
    @Column(name = "chemical_composition", columnDefinition = "TEXT")
    private String chemicalComposition;

    /** 物理指标描述 */
    @Column(name = "physical_property", columnDefinition = "TEXT")
    private String physicalProperty;

    /** 产地/供应商所在地区 */
    @Column(name = "origin", length = 200)
    private String origin;

    /** 计量单位：吨、千克等 */
    @Column(name = "unit", length = 20)
    private String unit;

    /** 状态：1-启用，0-停用 */
    @Column(name = "status")
    private Integer status = 1;

    /** 备注 */
    @Column(name = "remark", length = 500)
    private String remark;
}
