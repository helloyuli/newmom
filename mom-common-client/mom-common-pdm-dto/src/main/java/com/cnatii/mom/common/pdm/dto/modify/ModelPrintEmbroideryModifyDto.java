package com.cnatii.mom.common.pdm.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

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
public class ModelPrintEmbroideryModifyDto implements Serializable {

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
     * 印绣花厂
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

    /**
     * 阶段次数
     */
    private Integer frequency;
}
