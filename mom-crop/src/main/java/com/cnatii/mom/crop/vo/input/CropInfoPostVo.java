package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @ClassName CropInfoPostVo
 * @Description
 * @Author fyname
 * @Date 2023-10-13 16:58
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪查询信息VO")
public class CropInfoPostVo {


    /**
     * 裁剪任务单主键
     */
    @Schema(description = "裁剪任务单主键")
    @NotBlank(message = "裁剪任务单主键不能为空")
    private String id;

    /**
     * 床次不能为空
     */
    @Schema(description = "拉布床次信息")
    @NotNull(message = "床次不能为空")
    private Integer bedNumber;

    /**
     * 裁剪任务单主键
     */
    private String instructFormId;

    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 裁剪计划裁次主键
     */
    private String cropPlanTimesId;
    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 计划拉布层数
     */
    private Integer plannedStorey;
    /**
     * 实际拉布层数
     */
    private Integer spreaderStorey;


    /**
     * 总拉布信息
     */
    private List<CropInfoAll> cropInfoAllList;

    @Data
    @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CropInfoAll{

        /**
         * 床次
         */
        private Integer bedNumber;
        /**
         * 计划拉布层数
         */
        private Integer plannedStorey;
        /**
         * 实际拉布层数
         */
        private Integer spreaderStorey;

    }

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 创建人名称
     */
    private String createName;


    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private LocalDateTime createTime;

    /**
     * 0小包,1大包 2-卷包
     */
    private Integer printType;
}
