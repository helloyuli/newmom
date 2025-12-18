package com.cnatii.mom.pdm.vo.query;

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
public class SeamingReportUserSummaryQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = " 品类主键名称")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;
    private List<String> brandIdList;


    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;
    @Schema(description = "基础数据品牌-主键")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "查询时间区间")
    private List<String> createTimeList;

    @Schema(description = "基础数据业务板块-主键")
    private String businessPieceId;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenCode;

    @Schema(description = "套装标识单个")
    private String suit;
}
