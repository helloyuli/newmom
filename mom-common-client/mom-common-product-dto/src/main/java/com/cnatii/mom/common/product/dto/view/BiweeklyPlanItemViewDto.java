package com.cnatii.mom.common.product.dto.view;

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
 * 双周计划明细表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BiweeklyPlanItemViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 双周计划明细主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 备注说明
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 已做状态(0-否  1-是) -- > 裁片配送至挂片站即为已做状态
     */
    private Boolean completeStatus;

    /**
     * 模板配送时间(同模板配送状态)
     */
    private LocalDate templateDeliveryTime;

    /**
     * 实际配送时间(车间配送时间)
     */
    private LocalDate realityDeliveryTime;

    /**
     * 产线合计数量
     */
    private Integer totalNumber;
    private transient Object totalNumber_cellConfig;
    /**
     * 产线名称合并数据
     */
    private transient Object hangerLineName_cellConfig;

    /**
     * 款号合并数据
     */
    private transient Object modelCode_cellConfig;

    /**
     * 货号合并数据
     */
    private transient Object articleNo_cellConfig;

    /**
     * 工作指令单主键id
     */
    private String productInstructFormId;

    /**
     * 双周计划导入顺序排序
     */
    private Integer biweeklyPlanSortNum;


    /**
     * 配送状态(0-未配送,1-已配送)  原
     * 改
     * 配送状态(0-模板配送,1-车间配送,2-已配送)  原
     */
    private Integer deliveryStatus;

    /**
     * 配送状态(0-模板配送,1-车间配送,2-已配送)
     */
    private String deliveryStatusName;

    /**
     * 备注选择
     */
    private String memoSelect;

    /**
     * 备注选择中文
     */
    private String memoSelectName;

    /**
     * 印绣花回复
     */
    private String yxhReply;

    /**
     * 工段code
     */
    private String workshopNo;

    /**
     * 报工是否审核(0:未审核 1:已审核)
     */
    private Boolean reportExamineStatus;

}
