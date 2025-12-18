package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import com.cnatii.mom.common.tenant.core.TenantEntity;

/**
 * <p>
 * 工作指令单裁款式国家订单
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructSettingOrder extends TenantEntity implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 删除标识
     */
    @TableLogic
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
