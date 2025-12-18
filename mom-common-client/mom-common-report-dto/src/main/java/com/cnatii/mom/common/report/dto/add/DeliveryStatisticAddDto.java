package com.cnatii.mom.common.report.dto.add;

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
public class DeliveryStatisticAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 数量
     */
    private Integer quality;

    /**
     * 工作指令ID
     */
    private String instructFormId;

    /**
     * 工作指令单号
     */
    private String instructFormCode;

    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 货号
     */
    private Integer articleNo;

    /**
     * 颜色
     */
    private Integer colour;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 状态
     */
    private Integer status;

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

}
