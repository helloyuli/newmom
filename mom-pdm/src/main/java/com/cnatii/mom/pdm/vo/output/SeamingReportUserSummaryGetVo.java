package com.cnatii.mom.pdm.vo.output;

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
 * 缝制报工用户汇总表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "缝制报工用户汇总表VO")
public class SeamingReportUserSummaryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "班组名称")
    private String workTeamName;

    @Schema(description = "报工人id")
    private String reportPersonId;

    @Schema(description = "工号")
    private String reportPersonWorkNo;

    @Schema(description = "报工人名称")
    private String reportPersonName;

    @Schema(description = "报工数量")
    private Integer reportNum;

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


    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "总件数")
    private Integer totalTaskNum;

    @Schema(description = "品检报工数")
    private Long qualitySampleNum;

    @Schema(description = "协助人")
    private String assistUserNameJoin;

    @Schema(description = "样衣工")
    private String sampleingTaskUserNameJoin;

    @Schema(description = "协助工时")
    private BigDecimal assistHours;

    @Schema(description = "异常工时")
    private BigDecimal problemHours;

    @Schema(description = "审核数量")
    private Integer auditQuantity;

    @Schema(description = "审核人id")
    private String auditPersonId;

    @Schema(description = "审核人name")
    private String auditPersonName;

    @Schema(description = "报工审核状态(0-待审核,1-审核通过,2-审核不通过)")
    private Byte reportStatus;

    @Schema(description = "报工审核状态名称")
    private String reportStatusName;

    @Schema(description = "报工时间")
    private LocalDateTime reportTime;

    @Schema(description = "审核时间")
    private LocalDateTime AuditTime;

    @Schema(description = "业务板块code")
    private String businessPieceId;

    @Schema(description = "业务板块名称")
    private String businessPieceName;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-name")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "套装标识单个")
    private String suit;
    @Schema(description = "尺码拼接")
    private String measureJoin;
}
