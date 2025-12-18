package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 样衣进度表
 * </p>
 *
 * @author 自动生成
 * @since 2024-07-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SampleClothingProgress extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键 */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /** 款ID */
    private String modelId;

    /** 款号 */
    private String modelCode;

    /** 品类主键 */
    private String styleClassifyId;

    /** 品类名称 */
    private String styleClassifyName;

    /** 品牌主键 */
    private String brandId;

    /** 品牌名称 */
    private String brandName;

    /** 季度-字典表详情-name */
    private String quarterDictionaryDetailName;

    /** 季度-字典表详情-code */
    private String quarterDictionaryDetailCode;

    /** 阶段-字典表详情-name */
    private String stageDictionaryDetailName;

    /** 阶段-字典表详情-code */
    private String stageDictionaryDetailCode;

    /** 系列主键 */
    private String seriesId;

    /** 系列名称 */
    private String seriesName;

    /** 开发订单总数（不包括复版的） */
    private Integer totalOrderNum;

    /** 跟单员id */
    private String merchandiser;

    /** 跟单员工名称 */
    private String merchandiserName;

    /** 订单确认日期 */
    private LocalDateTime confirmContractDate;

    /** 交期 */
    private LocalDate deliveryTime;

    /** 出货日期（样衣最晚出库日期） */
    private LocalDateTime shipmentDate;

    /** 版师id */
    private String patternMaker;

    /** 版师名称 */
    private String patternMakerName;

    /** 打版确认日期 */
    private LocalDateTime patternConfirmDate;

    /** 唛架师ID */
    private String markerMakerId;

    /** 唛架师姓名 */
    private String markerMakerName;

    /** 唛架师确认日期 */
    private LocalDateTime markerMakerConfirmDate;

    /** 裁剪班组id */
    private String cropWorkshopId;

    /** 裁剪班组code */
    private String cropWorkshopCode;

    /** 裁剪班组名称 */
    private String cropWorkshopName;

    /** 裁剪完成日期 */
    private LocalDateTime cropRealityEndTime;

    /**
     * 印绣花任务最晚的完成日期
     */
    private LocalDate embroideryActualRecycleTime;

    /** 车缝开始日期 */
    private LocalDateTime sewingStartTime;

    /** 车缝完成日期 */
    private LocalDateTime sewingEndTime;

    /** 删除标识 */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

} 