package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 模板管理明细表
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelTemplateDetail extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式模板主键
     */
    private String templateId;


    /**
     * 领用类型
     */
    private String receiveType;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 部位名称
     */
    private String partName;

    /**
     * 设备代码
     */
    private String deviceCode;


    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 尺码
     */
    private String measure;


    /**
     * 申请数量
     */
    private Long applyNumber;


    /**
     * 完成数量
     */
    private Long finishNumber;


    /**
     * 板材用量(张)
     */
    private Long boardQuantity;

    /**
     * 板材重量 两位小数(克)
     */
    private java.math.BigDecimal boardWeight;

    /**
     * 备注
     */
    private String memo;

    /**
     * 逻辑删除字段
     */
    @TableLogic
    private Boolean delFlag;
}
