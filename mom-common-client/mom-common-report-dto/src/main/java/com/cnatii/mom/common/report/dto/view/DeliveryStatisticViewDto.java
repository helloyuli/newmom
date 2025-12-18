package com.cnatii.mom.common.report.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 报工记录表DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DeliveryStatisticViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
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
     * 完成时间
     */
    private LocalDateTime completeTime;



    /**
     *
     */
    private String CJWorkshopId;
    /**
     *
     */
    private String CJStatus;
    /**
     *
     */
    private String CJYPWorkshopId;
    /**
     *
     */
    private String CJYPStatus;
    /**
     *
     */
    private String WFYXHWorkshopId;
    /**
     *
     */
    private String WFYXHStatus;
    /**
     *
     */
    private String PTXWZWorkshopId;
    /**
     *
     */
    private String PTXWZStatus;
    /**
     *
     */
    private String MBWorkshopId;
    /**
     *
     */
    private String MBStatus;
    /**
     *
     */
    private String THWorkshopId;
    /**
     *
     */
    private String THStatus;
    /**
     *
     */
    private String CRWorkshopId;
    /**
     *
     */
    private String CRStatus;
    /**
     *
     */
    private String CPCSWorkshopId;
    /**
     *
     */
    private String CPCSStatus;

}
