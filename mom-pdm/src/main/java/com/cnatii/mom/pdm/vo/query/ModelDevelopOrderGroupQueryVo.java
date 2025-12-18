package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 开发订单货号表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "开发订单货号表VO")
public class ModelDevelopOrderGroupQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "款式代码-模糊查询")
    private String likeModelCode;

    @Schema(description = "颜色组主键")
    private String colorGroupId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色名称")
    private String colorName;

    @Schema(description = "确认状态(0-待确定   1-已确定)")
    private Boolean confirmStatus;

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

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    /**
     * 季度-字典表详情-code
     */
    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    /**
     * 品牌
     */
    @Schema(description = "品牌")
    private String brandId;

    /**
     * 阶段-字典表详情-code
     */
    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    /**
     * 品名
     */
    @Schema(description = "品名")
    private String styleClassifyName;


    /**
     * 开发订单状态(1-正常 2-暂停  3-中止 4-急单)
     */
    @Schema(description = "开发订单状态(1-正常 2-暂停  3-中止 4-急单)")
    private Integer developOrderStatus;

    /**
     * 针梭织
     */
    @Schema(description = "针梭织code")
    private String knitWovenCode;

    /**
     * 业务板块ID
     */
    @Schema(description = "业务板块ID")
    private String businessPieceId;

    @Schema(description = "系列名称")
    private String seriesName;

}
