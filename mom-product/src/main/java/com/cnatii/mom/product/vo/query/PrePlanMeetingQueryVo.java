package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前计划会议表VO
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产前计划会议表VO")
public class PrePlanMeetingQueryVo extends CommonQueryVo implements Serializable {

    @Serial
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

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款号-模糊匹配")
    private String likeModelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "会议编号")
    private String meetNo;

    @Schema(description = "会议时间")
    private LocalDateTime meetTime;

    @Schema(description = "会议地点")
    private String meetAddr;

    @Schema(description = "会议参与人(名称:工号,名称:工号)")
    private String meetJoinUser;

    @Schema(description = "款号品名组合字段")
    private String modelCodeClassifyName;

    @Schema(description = "会议状态(0-待开始,1-已完成)")
    private Integer meetStatus;

    @Schema(description = "工段主键")
    private String workshopId;

    @Schema(description = "备注")
    private String remark;
}
