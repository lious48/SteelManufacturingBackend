package com.steel.material.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 产品实体 - 半成品（钢坯、钢锭）及成品（板材、管材、型材、线材等）
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "t_product")
public class Product extends BaseEntity {

    /** 产品名称 */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /** 产品编码（唯一） */
    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    /**
     * 产品分类：SLAB-钢坯, INGOT-钢锭,
     * PLATE-板材, PIPE-管材, SECTION-型材, WIRE-线材, STRIP-带材, OTHER-其他
     */
    @Column(name = "category", nullable = false, length = 30)
    private String category;

    /** 材料牌号/钢种（如 Q235B、304、Q355B） */
    @Column(name = "grade", length = 50)
    private String grade;

    /** 执行标准（如 GB/T 700-2006） */
    @Column(name = "standard", length = 100)
    private String standard;

    /** 化学成分描述 */
    @Column(name = "chemical_composition", columnDefinition = "TEXT")
    private String chemicalComposition;

    /** 力学性能描述（抗拉强度、屈服强度、延伸率等） */
    @Column(name = "mechanical_property", columnDefinition = "TEXT")
    private String mechanicalProperty;

    /** 规格描述（如 10mm×1500mm×6000mm） */
    @Column(name = "specification", length = 200)
    private String specification;

    /** 生产产线 */
    @Column(name = "production_line", length = 100)
    private String productionLine;

    /** 状态：1-在产，0-停产 */
    @Column(name = "status")
    private Integer status = 1;

    /** 备注 */
    @Column(name = "remark", length = 500)
    private String remark;
}
