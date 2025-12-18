package com.cnatii.mom.common.product.dto.modify;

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
 * 工作指令单裁款式国家订单DTO
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructSettingOrderModifyDto implements Serializable {

    private static final long serialVersionUID=1L;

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
     * 工作指令单款式设置主键
     */
    private String instructSettingSortId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 订单数量
     */
    private Integer orderNum;

    /**
     * 加裁数量
     */
    private Integer cutNum;

    /**
     * 合计数量
     */
    private Integer sumNum;

    /**
     * 裁剪数量
     */
    private Integer cropNum;

    /**
     * 差异数量
     */
    private Integer diffNum;


    /**
     * 培训样数量
     */
    private Integer trainNum;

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
     * 裁剪指令单主表id
     */
    private String productInstructCropId;

    /**
     * 生产单主键
     */
    private String productionOrderId;

    /**
     * 补裁数量
     */
    private Integer restockCropNum;
}
