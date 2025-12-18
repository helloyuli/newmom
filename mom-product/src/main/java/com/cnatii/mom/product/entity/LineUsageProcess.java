package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 线用量工序表
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class LineUsageProcess extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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


}
