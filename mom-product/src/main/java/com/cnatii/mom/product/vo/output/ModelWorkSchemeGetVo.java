package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式-加工方案VO
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式-加工方案VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelWorkSchemeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式加工方案主键")
    private String id;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;


    @Schema(description = "品类name")
    private String styleClassifyName;


    @Schema(description = "上下装(套装)-字典表详情-name")
    private String udClothingName;

    @Schema(description = "订单数量(件)")
    private Integer orderNum;

    @Schema(description = "上线时间")
    private LocalDate releaseTime;

    @Schema(description = "裁剪注意事项")
    private String corpNote;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "主身面料")
    private String mainFabricName;

    /**
     * 加工方案列表  状态(1-完善中,2-已完善待审核 3-已审核)
     * 裁片流转完善列表 状态(1-待完善,2-待审核, 3-审核通过(已审核),4-审核不通过(拒绝))
     */
    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "状态Name")
    private String statusName;

    @Schema(description = "套装标识单个")
    private String suit;

    @Schema(description = "款式-加工方案-(裁片流向状态表+时间)")
    private transient Object workshopCourseAndTimeObject;

    @Schema(description = "加工方案-裁片流向负责人")
    private transient Object workshopPrincipalObject;

    @Schema(description = "拒绝原因--> 来源分配任务")
    private String rejectReason;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "款号+阶段组合字段")
    private String modelCodeStage;
}
