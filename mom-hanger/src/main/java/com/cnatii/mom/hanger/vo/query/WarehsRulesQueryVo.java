package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 入库规则VO
 * </p>
 *
 * @author lfh
<<<<<<< HEAD
 * @since 2024-03-09
=======
 * @since 2024-03-11
>>>>>>> 2.0.1-空中物流表设计
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "入库规则VO")
public class WarehsRulesQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "入库规则表主键")
    private String id;

    @Schema(description = "吊挂衣架表主键列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "入库规则编号")
    private String rulesCode;

    @Schema(description = "入库规则名称")
    private String rulesName;

    @Schema(description = "国家字段名")
    private String rulesCountry;

    @Schema(description = "国家字段名称")
    private String rulesCountryName;

    @Schema(description = "款式字段名")
    private String rulesStyle;

    @Schema(description = "款式字段名称")
    private String rulesStyleName;

    @Schema(description = "货号字段名")
    private String rulesArticle;

    @Schema(description = "货号字段名称")
    private String rulesArticleName;

    @Schema(description = "尺码字段名")
    private String singleFlowMeasures;

    @Schema(description = "尺码字段名称")
    private String singleFlowMeasuresName;

    @Schema(description = "产线字段名")
    private String rulesLineField;

    @Schema(description = "产线字段名称")
    private String rulesLineName;

    @Schema(description = "组合字段编号")
    private String rulesGroup;

    @Schema(description = "组合字段名称")
    private String rulesGroupName;

    @Schema(description = "规则状态(0:未启用|默认1:已启用)")
    private Boolean rulesStatus;

    @Schema(description = "规则描述")
    private String rulesRemark;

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

}
