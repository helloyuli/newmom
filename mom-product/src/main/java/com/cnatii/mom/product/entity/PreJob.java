package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 产前任务
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PreJob extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产前计划主键
     */
    private String planId;


    /**
     * 任务单号
     */
    private String jobNo;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    private String styleClassifyName;


    /**
     * 基础数据品牌-主键
     */
    private String brandId;


    /**
     * 品牌-name
     */
    private String brandName;


    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;


    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;


    /**
     * 流程编码
     */
    private String processCode;


    /**
     * 流程名称
     */
    private String processName;


    /**
     * 计划完成时间
     */
    private LocalDate planFinishDate;


    /**
     * 状态(0-待开始,1-进行中,2-已完成)
     */
    private Integer status;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 需求日期
     */
    private LocalDate requiredDate;

    /**
     * 任务类型(0:封样|1:产前样)
     */
    private Integer taskType;

    /**
     * 急单状态(0:正常|1:急单)
     */
    private Boolean urgentOrderStatus;

    /**
     * 确认状态(0:未确认|1:已确认)
     */
    private Boolean confirmStatus;

    /**
     * 流水号
     */
    private Integer serialNumber;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


}
