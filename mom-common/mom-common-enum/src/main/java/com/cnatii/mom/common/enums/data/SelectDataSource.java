package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 下拉数据源
 *
 * @author WangY
 * @date 2023/09/14
 */
@Getter
public enum SelectDataSource implements EnumMessage {

    /**
     * 尺码类型
     */
    SIZE_TYPE("尺码类型", "SizeType"),
    /**
     * 客商类型
     */
    CUSTOMER_TYPE("客商类型", "CustomerType"),
    /**
     * 客商来源
     */
    CUSTOMER_SOURCE("客商来源", "CustomerSource"),
    /**
     * 订单属性
     */
    ORDER_PROPERTIES("订单属性", "OrderProperties"),
    /**
     * 季度
     */
    QUARTER("季度", "Quarter"),
    /**
     * 阶段
     */
    DEVELOPMENT_PHASE("阶段", "DevelopmentPhase"),
    /**
     * 性别
     */
    GENDER("性别", "Gender"),
    /**
     * 上下装
     */
    CLOTHING_TYPE("上下装", "ClothingType"),
    /**
     * 针梭织
     */
    KNITTING("针梭织", "knitting"),
    /**
     * 印绣花工艺
     */
    PRINTING_PROCESS("印绣花工艺", "PrintingProcess"),
    /**
     * 色域
     */
    COLOUR_GROUP("色域", "ColorGroup"),
    /**
     * 订单类型
     */
    ORDER_TYPE("订单类型", "ordertype"),
    /**
     * 服装属性
     */
    FZSX("服装属性", "FZSX"),
    /**
     * 销售类型
     */
    SALES_TYPE("销售类型", "SalesType"),
    /**
     * 款式类型
     */
    STYLE_TYPE("款式类型", "StyleType"),
    /**
     * 挑选类型
     */
    SELECT_TYPE("挑选类型", "SelectType"),
    /**
     * 开发工厂
     */
    DEVELOP_TYPE("开发工厂", "developType"),
    /**
     * 设备所属区域
     */
    DEVICE_REGION("设备所属区域", "Region"),
    /**
     * 面料类型
     */
    FABRIC_TYPE("面料类型", "fabricType"),
    /**
     * BOM-部位代码
     */
    BOM_PART_CODE("BOM-部位代码", "bomPartCode"),
    /**
     * 订单批次
     */
    ORDER_BATCH("订单批次", "OrderBatch"),
    /**
     * 站位类型(吊挂站位类型)
     */
    HANGER_STATION_TYPE("站位类型(吊挂站位类型)", "hangerStationType"),
    /**
     * 吊挂品牌
     */
    HANGER_BRAND("吊挂品牌", "hangerBrand"),
    /**
     * WMS入库类型
     */
    WMS_IN_WAREHOUSE_TYPE("WMS入库类型", "InWareHouseType"),
    /**
     * WMS出库类型
     */
    WMS_OUT_WAREHOUSE_TYPE("WMS出库类型", "OutWareHouseType"),
    /**
     * WMS检验异常分类
     */
    ABNORMAL_TYPE("WMS检验异常分类", "AbnormalType"),
    /**
     * 吊挂站位状态
     */
    HANGER_STATION_STATUS("站位状态(吊挂站位状态)", "hangerStationStatus"),
    SUIT_TYPE("套装标识", "suitType"),
    DEPAR_TMENT("科室", "Department"),
    METTING_DAY_PLAN_REMARK("配套日计划", "MettingDayPlanRemark"),
    RELAX_CLOTH_REMARKS("松布未完成备注", "RelaxClothRemarks"),
    INSPECTION_TYPE("巡检检验类型", "InspectionType"),
    /**
     * 补片类型
     */
    PATCH_TYPE("补片类型", "patchType"),

    /**
     * 请求方式
     */
    REQUEST_TYPE("请求方式", "requestType"),

    /**
     * 套装使用部位
     */
    SUIT_USED("套装使用部位", "suitUsed"),

    /**
     * 部位充绒比例
     */
    FILLING_RATIO("部位充绒比例", "FillingRatio"),


    /**
     * 品质原因
     */
    QUALITY_REASON("品质原因", "qualityReason"),

    /**
     * 问题原因
     */
    PROBLEM_REASON("问题原因", "problemReason"),

    /**
     * 订单类别
     */
    ORDER_CATEGORY("订单类别", "OrderCategory"),

    /**
     * 机构类型
     */
    AGENCY_TYPE("机构类型", "Agency"),

    /**
     * 班组类型
     */
    TEAM_TYPE("班组类型", "teamType"),

    /**
     * 工序类别
     */
    PROCESS_CATEGORY("工序类别", "ProcessCategory"),
    /**
     * 审核流程配置类型
     */
    AUDIT_PROCESS_CONFIG("审核流程配置类型", "AuditProcessConfig"),
    /**
     * 税率
     */
    TAX_RATE("税率", "TaxRate"),

    /**
     * 标准文本码
     */
    STANDARD_TEXT_CODE("标准文本码", "StandardTextCode"),

    /**
     * 工作中心编码
     */
    WORK_CENTER_CODE("工作中心编码", "WorkCenterCode"),

    /**
     * 物料组
     */
    MATERIAL_GROUP("物料组", "MaterialGroup"),

    /**
     * 成本要素
     */
    COST_ELEMENT("成本要素", "CostElement"),

    /**
     * 质检部位
     */
    QUALITY_INSPECTION("质检部位", "QualityInspection"),

    /**
     * 款式大类
     */
    STYLE_CATEGORY("款式大类", "StyleCategory"),

    /**
     * 产前会议参会部门
     */
    MEETING_DEPTS("产前会议参会部门", "MeetingDepts");

    /**
     * 代码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    SelectDataSource(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        SelectDataSource[] values = values();

        for (SelectDataSource selectDataSource : values) {
            if (selectDataSource.getCode().equals(code)) {
                return selectDataSource.getName();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return this.code;
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
