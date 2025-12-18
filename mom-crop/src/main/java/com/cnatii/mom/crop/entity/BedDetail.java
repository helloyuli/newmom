package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import com.cnatii.mom.common.tenant.core.TenantEntity;

/**
 * <p>
 * 裁剪指令床次表
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class BedDetail extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 裁剪指令床次表
     */
    private String id;


    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式号
     */
    private String modelCode;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 床次
     */
    private Integer bedNum;

    /**
     * 裁剪开始时间
     */
    private LocalDateTime cropBeginTime;

    /**
     * 裁剪结束时间
     */
    private LocalDateTime cropEndTime;

    /**
     * 裁剪状态(0-待裁剪,1-已裁剪)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean cropFlag;


    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 裁剪计划裁次主键
     * */
    private String cropPlanTimesId;

    /**
     * 部门编号
     * */
    private String workshopId;

    /**
     * 操作员工
     */
    private String operatePersonIdJoin;
}
