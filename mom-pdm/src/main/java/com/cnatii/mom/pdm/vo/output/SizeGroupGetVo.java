package com.cnatii.mom.pdm.vo.output;

import com.cnatii.mom.pdm.vo.input.SizeGroupMeasurePostVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式尺寸库VO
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
@Schema(description = "款式尺寸库VO")
public class SizeGroupGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "性别代码")
    private String sexCode;

    @Schema(description = "性别名称")
    private String sexName;

    @Schema(description = "上下装名称")
    private String udClothingName;

    @Schema(description = "上下装代码")
    private String udClothingCode;

    @Schema(description = "针梭织名称")
    private String knitWovenName;

    @Schema(description = "针梭织代码")
    private String knitWovenCode;

    @Schema(description = "版本名称")
    private String versonName;

    @Schema(description = "尺码列表")
    private String measureList;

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


    @Schema(description = "尺码列表")
    private List<SizeGroupMeasureGetVo> sizeGroupMeasureList;

}
