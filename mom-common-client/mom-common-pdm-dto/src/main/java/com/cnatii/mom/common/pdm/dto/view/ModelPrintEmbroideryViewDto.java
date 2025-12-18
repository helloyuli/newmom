package com.cnatii.mom.common.pdm.dto.view;


import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式印绣花表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelPrintEmbroideryViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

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
     * 印绣花跳码要求
     */
    private String printEmbroideryJumpYardSpecification;

    /**
     * 所属色组
     */
    private String belongColorGroup;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 印绣花成本
     */
    private BigDecimal cost;


    /**
     * 印绣花性质
     * */
    private String embroideryProperties;

    /**
     * 单位
     * */
    private String unit;

    /**
     * 个数
     * */
    private Integer number;

    /**
     * 供应商名称
     * */
    private String customerName;

    /**
     * 温度
     * */
    private BigDecimal temperature;

    /**
     * 部位代码
     * */
    private String partCode;
}
