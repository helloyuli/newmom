package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 款式尺寸详情表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式尺寸详情表VO")
public class ModelSizeGroupDetailVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;
    /**
     * 部位名称
     */
    private String partName;


    /**
     * 国家
     */
    private String country;
    /**
     * 公差
     */
    private String tolerance;

    /**
     * 排序号
     */
    private Integer sortNum;
    /**
     * 度量方法
     */
    private String measurementMethhod;


    /**
     * 规格单位
     */
    private String specificationUnit;



    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "款式尺寸主键")
    private String modelSizeGroupId;

    @Schema(description = "尺码")
    private String modelSize;

    @Schema(description = "尺码数据")
    private String sizeData;


}
