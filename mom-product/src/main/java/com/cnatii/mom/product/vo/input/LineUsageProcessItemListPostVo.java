package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 线用量工序明细VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "线用量工序明细VO")
public class LineUsageProcessItemListPostVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "线用量工序明细ID")
    private String id;

    @Schema(description = "action-cell配置")
    private transient Object action_cellConfig;

    @Schema(description = "btn-cell配置")
    private transient Object btn_cellConfig;

    @Schema(description = "线用量主表ID")
    private String lineUsageId;

    @Schema(description = "线用量工序ID")
    private String lineUsageProcessId;

    @Schema(description = "主键ID")
    private String lineUsageProcessItemId;

    @Schema(description = "款式ID")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "车种ID")
    private String deviceTypeId;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "部件编码")
    private String component;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "工序名称-cell配置")
    private transient Object processName_cellConfig;

    @Schema(description = "车种名称")
    private String deviceTypeName;

    @Schema(description = "车种名称-cell配置")
    private transient Object deviceTypeName_cellConfig;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "工段名称-cell配置")
    private transient Object workshopName_cellConfig;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "部件名称-cell配置")
    private transient Object componentName_cellConfig;

    @Schema(description = "线迹代码")
    private String stitchType;

    @Schema(description = "线迹代码-cell配置")
    private transient Object stitchType_cellConfig;

    @Schema(description = "车缝长度")
    private BigDecimal stitchLength;

    @Schema(description = "车缝长度-cell配置")
    private transient Object stitchLength_cellConfig;

    @Schema(description = "总长")
    private BigDecimal totalLength;

    @Schema(description = "总长-cell配置")
    private transient Object totalLength_cellConfig;

    @Schema(description = "原总长")
    private BigDecimal originalLength;

    @Schema(description = "原总长-cell配置")
    private transient Object originalLength_cellConfig;


    @Schema(description = "面线材长度")
    private BigDecimal faceLength;

    @Schema(description = "面线材长度-cell配置")
    private transient Object faceLength_cellConfig;

    @Schema(description = "面线材颜色")
    private String faceColour;

    @Schema(description = "面线材颜色-cell配置")
    private transient Object faceColour_cellConfig;

    @Schema(description = "面线材质类型")
    private String faceMaterialType;

    @Schema(description = "面线材质类型-cell配置")
    private transient Object faceMaterialType_cellConfig;

    @Schema(description = "底线材长度")
    private BigDecimal bottomLength;

    @Schema(description = "底线材长度-cell配置")
    private transient Object bottomLength_cellConfig;

    @Schema(description = "底线材颜色")
    private String bottomColour;

    @Schema(description = "底线材颜色-cell配置")
    private transient Object bottomColour_cellConfig;

    @Schema(description = "底线材质类型")
    private String bottomMaterialType;

    @Schema(description = "底线材质类型-cell配置")
    private transient Object bottomMaterialType_cellConfig;
}
