package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 打样管理样衣质检返工表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "打样管理样衣质检返工表VO")
public class ModelSamplingTaskQualityQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "款式编码模糊查询")
    private String likeModelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "部位")
    private String partName;

    @Schema(description = "部位编码")
    private String partCode;

    @Schema(description = "其他部位")
    private String otherPartName;

    @Schema(description = "疵点")
    private String defectName;

    @Schema(description = "疵点编码")
    private String defectCode;

    @Schema(description = "其他疵点")
    private String otherDefectName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "质检返工时间")
    private LocalDate qualityTime;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建人名称模糊查询")
    private String likeCreateName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "品类主键")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;
}
