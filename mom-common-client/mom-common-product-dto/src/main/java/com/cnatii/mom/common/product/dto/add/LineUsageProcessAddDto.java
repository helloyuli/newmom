package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 线用量工序表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class LineUsageProcessAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 是否跳过自动填充数据（更新人,更新时间等）
     */
    private Boolean isAutoFill;

    /**
     * 是否自动填充数据（更新人,更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 线用量主表ID
     */
    private String lineUsageId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 车种ID（设备类型）
     */
    private String deviceTypeId;

    /**
     * 车种名称（设备类型简称）
     */
    private String deviceTypeName;

    /**
     * 工段
     */
    private String workshop;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 部件编码
     */
    private String component;

    /**
     * 部件名称
     */
    private String componentName;

    /**
     * 线迹代码
     */
    private String stitchType;

    /**
     * 车缝长度
     */
    private BigDecimal stitchLength;

    /**
     * 总长
     */
    private BigDecimal totalLength;

    /**
     * 原总长
     */
    private BigDecimal originalLength;

    /**
     * 创建人主键
     */
    private String creator;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 修改人主键
     */
    private String updater;

    /**
     * 修改人姓名
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识：0-未删除 1-已删除
     */
    private Boolean delFlag;

}
