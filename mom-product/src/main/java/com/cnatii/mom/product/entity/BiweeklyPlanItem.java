package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 双周计划明细表
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class BiweeklyPlanItem extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 双周计划明细主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 双周计划主键
     */
    private String productBiweeklyPlanId;

    /**
     * 双周计划日期关联表主键
     */
    private String productBiweeklyPlanDateId;

    /**
     * 关联的顺序号主键
     */
    private String instructFormCropSortId;

    /**
     * 车缝班组主键(产线主键)
     */
    private String hangerLineId;

    /**
     * 车缝班组code
     */
    private String hangerLineCode;

    /**
     * 车缝班组name
     */
    private String hangerLineName;

    /**
     * 部门班组ID
     */
    private String deptId;

    /**
     * 部门班组Name
     */
    private String deptName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色(货号颜色)
     */
    private String colour;

    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 计划总件数
     */
    private Integer number;

    /**
     * 计划时间
     */
    private LocalDate plantTime;

    /**
     * 星期 1,2..,7
     */
    private Integer week;


    /**
     * 已做状态(0-否  1-是) -- > 裁片配送至挂片站即为已做状态
     */
    private Boolean completeStatus;

    /**
     * 备注说明
     */
    private String memo;


    /**
     * 模板配送时间(同模板配送状态)
     */
    private LocalDate templateDeliveryTime;

    /**
     * 实际配送时间(车间配送时间)
     */
    private LocalDate realityDeliveryTime;

    /**
     * 工作指令单主键id
     */
    private String productInstructFormId;

    @TableLogic
    private Boolean delFlag;

    /**
     * 双周计划导入顺序排序 因为之前业务已经写了很多，现在借用一下这个类存一下字段
     */
    @TableField(exist = false)
    private Integer biweeklyPlanSortNum;


    /**
     * 配送状态(0-待模板配送,1-待车间配送,2-已配送)
     */
    private Integer deliveryStatus;

    /**
     * 备注选择
     */
    private String memoSelect;

    /**
     * 印绣花回复
     */
    private String yxhReply;

    /**
     * 报工是否审核(0:未审核 1:已审核)
     */
    private Boolean reportExamineStatus;

}
