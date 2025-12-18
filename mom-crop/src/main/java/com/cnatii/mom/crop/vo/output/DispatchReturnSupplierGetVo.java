package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片验片退供应商VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁片验片退供应商VO")
public class DispatchReturnSupplierGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "菲票包码ID")
    private String instructFormPrintId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "供应商ID")
    private String customerId;

    @Schema(description = "供应商名称")
    private String customerName;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "件数(合计)")
    private Integer number;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "编码")
    private String code;

    @Schema(description = "退供发出状态(0-发出|1-回收)")
    private Boolean fallbackStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


    /**
     * 国家
     */
    @Schema(description = "国家")
    private String countryName;

    /**
     * 流转方向
     */
    @Schema(description = "流转方向")
    private String flowDirection;


    /**
     * 外发厂(供应商)名称
     */
    @Schema(description = "外发厂(供应商)名称")
    private String printCustomerName;

    @Schema(description = "小包数量")
    private Integer minPgNumber;


    @Schema(description = "国家")
    private String country;
}
