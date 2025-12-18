package com.cnatii.mom.common.pdm.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 开发订单印绣花任务表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskEmbroideryAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 打样任务主键
     */
    private String sampleingTaskId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式号
     */
    private String modelCode;

    /**
     * 颜色组主键
     */
    private String colorGroupId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色名称
     */
    private String colorName;

    /**
     * 基础数据物料主键
     */
    private String materialId;

    /**
     * 材料编码(基础数据-物料code)
     */
    private String materialCode;

    /**
     * 材料名称(基础数据-物料name)
     */
    private String materialName;

    /**
     * 物料颜色
     */
    private String itemColor;

    /**
     * 大类代码
     */
    private String bigCategoryCode;

    /**
     * 大类名称
     */
    private String bigCategoryName;

    /**
     * 印绣花类型
     */
    private String printEmbroideryType;

    /**
     * 印绣花编号
     */
    private String printEmbroideryNo;

    /**
     * 印绣花工艺要求
     */
    private String printEmbroiderySpecification;

    /**
     * 印绣花尺寸
     */
    private String printEmbroiderySize;

    /**
     * 适用部位
     */
    private String usePart;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 单位
     */
    private String unit;

    /**
     * 个数
     */
    private Integer number;

    /**
     * 供应商(印绣花厂)
     */
    private String customerName;

    /**
     * 温度
     */
    private BigDecimal temperature;

    /**
     * 送出时间
     */
    private LocalDate sendOutTime;

    /**
     * 预计回期
     */
    private LocalDate expectRecycleTime;

    /**
     * 实际回期
     */
    private LocalDate actualRecycleTime;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 季度名称
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度代码
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段名称
     */
    private String stageDictionaryDetailName;

    /**
     * 阶段代码
     */
    private String stageDictionaryDetailCode;

    /**
     * 品牌ID
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 针织或织造代码
     */
    private String knitWovenCode;

    /**
     * 针织或织造名称
     */
    private String knitWovenName;

    /**
     * 系列主键
     */
    private String seriesId;

    /**
     * 系列名称
     */
    private String seriesName;

    /**
     * 业务板块主键
     */
    private String businessPieceId;

    /**
     * 业务板块名称
     */
    private String businessPieceName;

    /**
     * 产品线
     */
    private String productLine;

    /**
     * 复版(0-否 1-是)
     */
    private Boolean repeatType;
}
