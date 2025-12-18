package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 裁剪任务床次唛架
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructFormBedNum extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式code
     */
    private String modelCode;


    /**
     * 裁剪指令单id
     */
    private String productInstructCropId;


    /**
     * 裁剪指令单号
     */
    private String productInstructCropCode;


    /**
     * 唛架主表id
     */
    private String productMarkerPropId;



    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;


    /**
     * 裁剪任务床次唛架表主键
     */
    private String cropInstructFormBedId;


    /**
     * 唛架床次
     */
    private Integer markerBedNum;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 唛架配比
     */
    private Integer sizeMarker;


    /**
     * 尺码合并拆分件份
     */
    private Integer splitMarker;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
