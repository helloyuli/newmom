package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class DeliveryStatistic extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 款号
     */
    private String modelCode;
    /**
     * 工作指令ID
     */
    private String instructFormId;

    /**
     * 工作指令单号
     */
    private String instructFormCode;

    /**
     * 顺序号件数
     */
    private Integer totalQuality;
    /**
     * 当前件数
     */
    private Integer quality;

    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 状态
     */
    private Integer status;
    /**
     *
     */
    @TableField("CJWorkshopId")
    private String CJWorkshopId;
    /**
     *
     */
    @TableField("CJStatus")
    private String CJStatus;
    /**
     *
     */
    @TableField("CJYPWorkshopId")
    private String CJYPWorkshopId;
    /**
     *
     */
    @TableField("CJYPStatus")
    private String CJYPStatus;
    /**
     *
     */
    @TableField("WFYXHWorkshopId")
    private String WFYXHWorkshopId;
    /**
     *
     */
    @TableField("WFYXHStatus")
    private String WFYXHStatus;
    /**
     *
     */
    @TableField("PTXWZWorkshopId")
    private String PTXWZWorkshopId;
    /**
     *
     */
    @TableField("PTXWZStatus")
    private String PTXWZStatus;
    /**
     *
     */
    @TableField("MBWorkshopId")
    private String MBWorkshopId;
    /**
     *
     */
    @TableField("MBStatus")
    private String MBStatus;
    /**
     *
     */
    @TableField("THWorkshopId")
    private String THWorkshopId;
    /**
     *
     */
    @TableField("THStatus")
    private String THStatus;
    /**
     *
     */
    @TableField("CRWorkshopId")
    private String CRWorkshopId;
    /**
     *
     */
    @TableField("CRStatus")
    private String CRStatus;
    /**
     *
     */
    @TableField("CPCSWorkshopId")
    private String CPCSWorkshopId;
    /**
     *
     */
    @TableField("CPCSStatus")
    private String CPCSStatus;

    /**
     * 完成时间
     */
    private LocalDateTime completeTime;
}
