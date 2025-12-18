package com.cnatii.mom.common.report.dto.view;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 领裁日志
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class HangerReceiveSummaryViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotBlank(message = "主键不能为空")
    private String id;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 领裁数量
     */
    private Integer num;
    /**
     * 扫码汇总数量
     */
    private Integer summaryQuantity;
    /**
     * 领裁汇总数量
     */
    private Integer receiveQuantity;
    /**
     * 是否校正
     */
    private Boolean isCorrection;
    /**
     * 校正显示
     */
    private String isCorrectionDisplay;
    /**
     * 校正用户ID
     */
    private String correctionUserId;
    /**
     * 校正用户
     */
    private String correctionUserName;
    /**
     * 校正时间
     */
    private LocalDateTime correctionTime;
    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 创建者
     */
    private String creator;
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新者
     */
    private String updater;
    private String updateName;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 款式主键，临时字段(并不用于回显)
     * */
    private String modelId;
}
