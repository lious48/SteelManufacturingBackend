-- ============================================================
--  钢铁材料全产业链大数据中心 - PostgreSQL 数据库初始化脚本
-- ============================================================
--  使用说明：
--    1. 确保已安装 PostgreSQL 12+
--    2. 使用默认用户 postgres 执行：
--       psql -U postgres -f db/init_postgresql.sql
-- ============================================================

-- -------------------- 创建数据库 --------------------
SELECT 'CREATE DATABASE material_center'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'material_center')\gexec

-- 连接到 material_center 数据库后执行以下建表语句
-- psql -U postgres -d material_center -f db/init_postgresql.sql

-- -------------------- 1. 原料表 (t_raw_material) --------------------
CREATE TABLE IF NOT EXISTS t_raw_material (
    id              BIGSERIAL       PRIMARY KEY,
    name            VARCHAR(200)    NOT NULL,
    code            VARCHAR(100)    NOT NULL UNIQUE,
    type            VARCHAR(50)     NOT NULL,
    chemical_composition TEXT,
    physical_property TEXT,
    origin          VARCHAR(200),
    unit            VARCHAR(20),
    status          SMALLINT        NOT NULL DEFAULT 1,
    remark          TEXT,
    create_by       VARCHAR(64),
    create_time     TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64),
    update_time     TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted         SMALLINT        NOT NULL DEFAULT 0
);

COMMENT ON TABLE t_raw_material IS '原料信息表';
COMMENT ON COLUMN t_raw_material.type IS '原料类型：IRON_ORE, COKE, SCRAP_STEEL, ALLOY, FLUX, OTHER';
COMMENT ON COLUMN t_raw_material.status IS '状态：0-停用, 1-启用';
COMMENT ON COLUMN t_raw_material.deleted IS '逻辑删除：0-未删除, 1-已删除';

CREATE INDEX IF NOT EXISTS idx_raw_material_deleted ON t_raw_material(deleted);
CREATE INDEX IF NOT EXISTS idx_raw_material_type ON t_raw_material(type, deleted);
CREATE INDEX IF NOT EXISTS idx_raw_material_name ON t_raw_material(name);

-- -------------------- 2. 产品表 (t_product) --------------------
CREATE TABLE IF NOT EXISTS t_product (
    id                  BIGSERIAL       PRIMARY KEY,
    name                VARCHAR(200)    NOT NULL,
    code                VARCHAR(100)    NOT NULL UNIQUE,
    category            VARCHAR(50)     NOT NULL,
    grade               VARCHAR(100),
    standard            VARCHAR(200),
    chemical_composition TEXT,
    mechanical_property TEXT,
    specification       VARCHAR(200),
    production_line     VARCHAR(100),
    status              SMALLINT        NOT NULL DEFAULT 1,
    remark              TEXT,
    create_by           VARCHAR(64),
    create_time         TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_by           VARCHAR(64),
    update_time         TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted             SMALLINT        NOT NULL DEFAULT 0
);

COMMENT ON TABLE t_product IS '产品信息表';
COMMENT ON COLUMN t_product.category IS '产品类别：SLAB, INGOT, PLATE, PIPE, SECTION, WIRE, STRIP, OTHER';
COMMENT ON COLUMN t_product.status IS '状态：0-停用, 1-启用';

CREATE INDEX IF NOT EXISTS idx_product_deleted ON t_product(deleted);
CREATE INDEX IF NOT EXISTS idx_product_category ON t_product(category, deleted);
CREATE INDEX IF NOT EXISTS idx_product_name ON t_product(name);

-- -------------------- 3. 应用表 (t_application) --------------------
CREATE TABLE IF NOT EXISTS t_application (
    id              BIGSERIAL       PRIMARY KEY,
    name            VARCHAR(200)    NOT NULL,
    code            VARCHAR(100)    NOT NULL UNIQUE,
    type            VARCHAR(50)     NOT NULL,
    scene           TEXT,
    requirement     TEXT,
    typical_steel   VARCHAR(200),
    market_demand   TEXT,
    status          SMALLINT        NOT NULL DEFAULT 1,
    remark          TEXT,
    create_by       VARCHAR(64),
    create_time     TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64),
    update_time     TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted         SMALLINT        NOT NULL DEFAULT 0
);

COMMENT ON TABLE t_application IS '材料应用信息表';
COMMENT ON COLUMN t_application.type IS '应用类型：CONSTRUCTION, AUTOMOBILE, SHIPBUILDING, HOME_APPLIANCE, MACHINERY, ENERGY, OTHER';

CREATE INDEX IF NOT EXISTS idx_application_deleted ON t_application(deleted);
CREATE INDEX IF NOT EXISTS idx_application_type ON t_application(type, deleted);
CREATE INDEX IF NOT EXISTS idx_application_name ON t_application(name);

-- -------------------- 4. 供应商表 (t_supplier) --------------------
CREATE TABLE IF NOT EXISTS t_supplier (
    id              BIGSERIAL       PRIMARY KEY,
    name            VARCHAR(200)    NOT NULL,
    code            VARCHAR(100)    NOT NULL UNIQUE,
    type            VARCHAR(50)     NOT NULL,
    credit_code     VARCHAR(50)     NOT NULL UNIQUE,
    contact_person  VARCHAR(100),
    contact_phone   VARCHAR(20),
    email           VARCHAR(100),
    address         VARCHAR(500),
    supply_items    TEXT,
    status          SMALLINT        NOT NULL DEFAULT 1,
    remark          TEXT,
    create_by       VARCHAR(64),
    create_time     TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64),
    update_time     TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted         SMALLINT        NOT NULL DEFAULT 0
);

COMMENT ON TABLE t_supplier IS '供应商信息表';
COMMENT ON COLUMN t_supplier.type IS '供应商类型：RAW_MATERIAL, EQUIPMENT, SERVICE';

CREATE INDEX IF NOT EXISTS idx_supplier_deleted ON t_supplier(deleted);
CREATE INDEX IF NOT EXISTS idx_supplier_type ON t_supplier(type, deleted);
CREATE INDEX IF NOT EXISTS idx_supplier_name ON t_supplier(name);

-- -------------------- 5. 客户表 (t_customer) --------------------
CREATE TABLE IF NOT EXISTS t_customer (
    id                  BIGSERIAL       PRIMARY KEY,
    name                VARCHAR(200)    NOT NULL,
    code                VARCHAR(100)    NOT NULL UNIQUE,
    industry            VARCHAR(100),
    credit_code         VARCHAR(50)     NOT NULL UNIQUE,
    contact_person      VARCHAR(100),
    contact_phone       VARCHAR(20),
    email               VARCHAR(100),
    address             VARCHAR(500),
    demand_description  TEXT,
    level               VARCHAR(20),
    status              SMALLINT        NOT NULL DEFAULT 1,
    remark              TEXT,
    create_by           VARCHAR(64),
    create_time         TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_by           VARCHAR(64),
    update_time         TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted             SMALLINT        NOT NULL DEFAULT 0
);

COMMENT ON TABLE t_customer IS '客户信息表';
COMMENT ON COLUMN t_customer.level IS '客户等级：VIP, A, B, C';

CREATE INDEX IF NOT EXISTS idx_customer_deleted ON t_customer(deleted);
CREATE INDEX IF NOT EXISTS idx_customer_industry ON t_customer(industry, deleted);
CREATE INDEX IF NOT EXISTS idx_customer_name ON t_customer(name);

-- -------------------- 6. 用户表 (t_user) --------------------
CREATE TABLE IF NOT EXISTS t_user (
    id              BIGSERIAL       PRIMARY KEY,
    username        VARCHAR(50)     NOT NULL UNIQUE,
    password        VARCHAR(200)    NOT NULL,
    nickname        VARCHAR(50),
    email           VARCHAR(100),
    phone           VARCHAR(20),
    avatar          VARCHAR(255),
    status          SMALLINT        NOT NULL DEFAULT 1,
    create_by       VARCHAR(64),
    create_time     TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64),
    update_time     TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted         SMALLINT        NOT NULL DEFAULT 0
);

COMMENT ON TABLE t_user IS '系统用户表';
COMMENT ON COLUMN t_user.status IS '状态：0-禁用, 1-启用';
COMMENT ON COLUMN t_user.deleted IS '逻辑删除：0-未删除, 1-已删除';

CREATE INDEX IF NOT EXISTS idx_user_deleted ON t_user(deleted);
CREATE INDEX IF NOT EXISTS idx_user_username ON t_user(username, deleted);

-- -------------------- 7. 更新时间的触发器 --------------------
-- 当记录更新时自动设置 update_time 为当前时间

CREATE OR REPLACE FUNCTION update_modified_timestamp()
RETURNS TRIGGER AS $$
BEGIN
    NEW.update_time = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_raw_material_update_time
    BEFORE UPDATE ON t_raw_material
    FOR EACH ROW
    EXECUTE FUNCTION update_modified_timestamp();

CREATE TRIGGER trg_product_update_time
    BEFORE UPDATE ON t_product
    FOR EACH ROW
    EXECUTE FUNCTION update_modified_timestamp();

CREATE TRIGGER trg_application_update_time
    BEFORE UPDATE ON t_application
    FOR EACH ROW
    EXECUTE FUNCTION update_modified_timestamp();

CREATE TRIGGER trg_supplier_update_time
    BEFORE UPDATE ON t_supplier
    FOR EACH ROW
    EXECUTE FUNCTION update_modified_timestamp();

CREATE TRIGGER trg_customer_update_time
    BEFORE UPDATE ON t_customer
    FOR EACH ROW
    EXECUTE FUNCTION update_modified_timestamp();

CREATE TRIGGER trg_user_update_time
    BEFORE UPDATE ON t_user
    FOR EACH ROW
    EXECUTE FUNCTION update_modified_timestamp();

-- -------------------- 插入测试数据（可选） --------------------
-- 原料
INSERT INTO t_raw_material (name, code, type, chemical_composition, origin, unit, status) VALUES
('铁矿石', 'RM-001', 'IRON_ORE', 'Fe 62%, SiO2 4.5%, Al2O3 2.1%', '澳大利亚', '吨', 1),
('焦炭', 'RM-002', 'COKE', 'C 86%, Ash 12%, S 0.65%', '山西', '吨', 1),
('废钢', 'RM-003', 'SCRAP_STEEL', 'C 0.3%, Mn 0.5%', '回收', '吨', 1);

-- 产品
INSERT INTO t_product (name, code, category, grade, standard, specification, status) VALUES
('HRB400螺纹钢', 'PRD-001', 'SECTION', 'HRB400', 'GB/T 1499.2-2018', 'Φ12-Φ32', 1),
('Q235B中厚板', 'PRD-002', 'PLATE', 'Q235B', 'GB/T 3274-2017', '8-50mm', 1),
('不锈钢无缝管', 'PRD-003', 'PIPE', '304', 'GB/T 14976-2012', 'Φ25-Φ219', 1);

-- 应用
INSERT INTO t_application (name, code, type, scene, requirement, typical_steel, status) VALUES
('高层建筑结构', 'APP-001', 'CONSTRUCTION', '超高层建筑主体框架', '高强度、良好焊接性', 'Q345GJ, Q420GJ', 1),
('汽车车身板', 'APP-002', 'AUTOMOBILE', '乘用车车身覆盖件', '高表面质量、良好成型性', 'DC04, DC06', 1),
('船舶甲板', 'APP-003', 'SHIPBUILDING', '远洋船舶甲板与船体', '低温冲击韧性、耐腐蚀', 'AH36, DH36', 1);

-- 供应商
INSERT INTO t_supplier (name, code, type, credit_code, contact_person, contact_phone, address, status) VALUES
('宝钢集团', 'SUP-001', 'RAW_MATERIAL', '913100006314501234', '张经理', '021-12345678', '上海市宝山区', 1),
('鞍钢矿业', 'SUP-002', 'RAW_MATERIAL', '912100001234567890', '李经理', '0412-87654321', '辽宁省鞍山市', 1);

-- 客户
INSERT INTO t_customer (name, code, industry, credit_code, contact_person, demand_description, level, status) VALUES
('中建三局', 'CUS-001', 'CONSTRUCTION', '914200001234567890', '王经理', '年度钢材采购约5万吨', 'VIP', 1),
('上汽集团', 'CUS-002', 'AUTOMOBILE', '913100009876543210', '赵经理', '汽车板月需求3000吨', 'A', 1);
