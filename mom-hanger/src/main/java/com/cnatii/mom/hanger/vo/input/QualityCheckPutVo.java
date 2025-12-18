package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新VO")
public class QualityCheckPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "车间")
    private String workShopId;

    @Schema(description = "车间")
    private String workShopName;

    @Schema(description = "部门")
    private String deptId;

    @Schema(description = "部门")
    private String deptName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "国家")
    private String country;
    /**
     * 套装标识单个
     */
    private String suit;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "质检阶段")
    private Integer checkStage;

    @Schema(description = "检验数")
    @NotNull(message = "检验数不能为空")
    private Integer checkNumber;

    @Schema(description = "不良数")
    @NotNull(message = "不良数不能为空")
    private Integer badNumber;

    @Schema(description = "备注")
    private String remark;

    private List<QualityCheckBadPostVo> badList;
    private List<QualityCheckSizePostVo> sizeList;
}
