package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "报工记录表VO")
public class DeliveryStatisticGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "数量")
    private Integer quality;
    @Schema(description = "顺序号总件数")
    private Integer totalQuality;


    @Schema(description = "工作指令ID")
    private String instructFormId;

    @Schema(description = "工作指令单号")
    private String instructFormCode;

    @Schema(description = "顺序号")
    private Integer serialNumber;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "状态")
    private Integer status;
    @Schema(description = "状态")
    private String statusName;

    @Schema(description = "状态名称更改")
    private transient Object statusName_cellConfig;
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

    /**
     * 完成时间
     */
    private LocalDateTime completeTime;


}
