package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪计划主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪计划主表VO")
public class CropPlanQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;


    @Schema(description = "裁剪计划主表")
    private String id;

    @Schema(description = "裁剪计划主表列表")
    private List<String> idList;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单号")
    private String instructFormCode;

    @Schema(description = "通用损耗")
    private BigDecimal generalLoss;

    @Schema(description = "裁剪类型(0常规裁|1补裁)")
    private Boolean cropType;

    @Schema(description = "状态(0-待处理,1-待下发,2-已下发,3-已撤回)")
    private Integer status;

    @Schema(description = "下发数量")
    private Integer distributeQuality;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;


    @Schema(description = "季度-字典表详情-code")
    private String quarter;

    @Schema(description = "阶段-字典表详情-code")
    private String stage;

    @Schema(description = "品类主键")
    private String styleClassify;

    @Schema(description = "款号")
    private String modelCode;


    @Schema(description = "工作指令单国家")
    private String  country;

    /**
     * 材料编码(基础数据-物料code)
     */
    private String materialCode;

    /**
     * 材料名称(基础数据-物料name)
     */
    private String materialName;

    /**
     * 颜色
     */
    private String color;

    @Schema(description = "款号-模糊查询")
    private String likeModelCode;
}
