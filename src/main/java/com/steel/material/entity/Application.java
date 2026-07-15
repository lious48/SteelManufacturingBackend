package com.steel.material.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 应用领域实体 - 建筑、汽车、船舶、家电、机械制造、能源等
 *
 * @author steel
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "t_application")
public class Application extends BaseEntity {

    /** 应用领域名称 */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /** 领域编码 */
    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    /**
     * 领域类型：CONSTRUCTION-建筑, AUTOMOBILE-汽车,
     * SHIPBUILDING-船舶, HOME_APPLIANCE-家电,
     * MACHINERY-机械制造, ENERGY-能源, OTHER-其他
     */
    @Column(name = "type", nullable = false, length = 30)
    private String type;

    /** 应用场景描述 */
    @Column(name = "scene", columnDefinition = "TEXT")
    private String scene;

    /** 对材料的性能要求（强度、耐腐蚀、耐低温等） */
    @Column(name = "requirement", columnDefinition = "TEXT")
    private String requirement;

    /** 典型用钢品种 */
    @Column(name = "typical_steel", length = 200)
    private String typicalSteel;

    /** 行业规模/市场需求描述 */
    @Column(name = "market_demand", columnDefinition = "TEXT")
    private String marketDemand;

    /** 状态：1-启用，0-停用 */
    @Column(name = "status")
    private Integer status = 1;

    /** 备注 */
    @Column(name = "remark", length = 500)
    private String remark;
}
