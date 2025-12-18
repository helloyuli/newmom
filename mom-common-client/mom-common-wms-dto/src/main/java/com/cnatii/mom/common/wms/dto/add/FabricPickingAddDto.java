package com.cnatii.mom.common.wms.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 面料领料单DTO
 * </p>
 *
 * @author fyname
 * @since 2023-10-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FabricPickingAddDto implements Serializable {

    private static final long serialVersionUID=1L;

    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 领料单号
     */
    private String pickingNumber;

    /**
     * 出库类型: 1面料领料单
     */
    private Integer outType;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 颜色
     */
    private String color;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 1 自动，0 手动
     */
    private Integer orderFrom;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 裁次  裁剪指令单的裁次
     */
    private Integer cropTimes;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 裁剪流水id
     */
    private Integer flowingId;

    /**
     * 状态 1正在发货，0未发货，2已发货
     */
    private Integer status;

    /**
     * 应用码数
     */
    private BigDecimal appNumber;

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
     * 尺码/顺序号(5xl:1-50)
     */
    private String sizeOrderNum;

    /**
     * 国家
     */
    private String country;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 领料单明细
     */
    private List<FabricPickingDetailAddDto> fabricPickingDetailAddDtoList;

    /**
     * 领料单汇总主表主键
     */
    private String fabricPickingHeaderId;



}
