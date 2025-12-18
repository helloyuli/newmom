package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
public class BiweeklyPlanItemQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 双周计划明细主键
     */
    private String id;

    /**
     * 双周计划明细主键列表
     */
    private List<String> idList;

    /**
     * 双周计划主键
     */
    private String productBiweeklyPlanId;
    private List<String> productBiweeklyPlanIdList;
    /**
     * 精准匹配
     */
    private String eqProductBiweeklyPlanId;
    /**
     * 双周计划日期关联表
     */
    private String eqProductBiweeklyPlanDateId;

    private List<String> productBiweeklyPlanDateIdList;

    /**
     * 关联的顺序号主键
     */
    private String instructFormCropSortId;

    /**
     * 关联的顺序号主键集合
     */
    private List<String> instructFormCropSortIdList;

    /**
     * 车缝班组主键(产线主键)
     */
    private String hangerLineId;
    /**
     * 精准匹配
     */
    private String eqHangerLineId;

    private List<String> hangerLineIdList;

    /**
     * 车缝班组code
     */
    private String hangerLineCode;
    /**
     * 精准匹配
     */
    private String eqHangerLineCode;

    /**
     * 车缝班组name
     */
    private String hangerLineName;
    /**
     * 精准匹配
     */
    private String eqHangerLineName;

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
     * 款式主键集合
     */
    private List<String> modelIdList;

    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式code
     */
    private String modelCode;
    /**
     * 模糊查询款式
     */
    private String likeModelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 款号列表
     * */
    private List<String> modelCodeList;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号集合
     */
    private List<String> articleNoList;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 颜色(货号颜色)
     */
    private String colour;
    /**
     * 精准匹配
     */
    private String eqColour;

    /**
     * 顺序号
     */
    private Integer serialNumber;
    /**
     * 顺序号列表
     */
    private List<Integer> serialNumberList;
    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 计划总件数
     */
    private Integer number;

    /**
     * 计划时间
     */
    private LocalDate plantTime;
    private List<LocalDate> plantTimeList;

    /**
     * 计划时间起
     */
    private LocalDate startPlantTime;
    /**
     * 默认计划时间状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean defaultPlantTimeStatus;

    /**
     * 计划时间止
     */
    private LocalDate endPlantTime;

    /**
     * 星期 1,2..,7
     */
    private Integer week;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 模板配送时间(同模板配送状态)
     */
    private LocalDate templateDeliveryTime;

    /**
     * 实际配送时间(车间配送时间)
     */
    private LocalDate realityDeliveryTime;

    /**
     * 实际配送时间(车间配送时间) 不能为空
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean realityDeliveryTimeisNotNull;

    /**
     * 实际配送时间(车间配送时间)区间
     */
    @QueryWrapperConfig(ignore = true)
    private List<LocalDate> realityDeliveryTimeList;

    /**
     * 工作指令单主键id
     */
    private String productInstructFormId;

    /**
     * 工作指令单主键id
     */
    private List<String> productInstructFormIdList;

    /**
     * 已做状态(0-否  1-是) -- > 裁片配送至挂片站即为已做状态
     */
    private Integer completeStatus;

    /**
     * 配送状态(0-未配送,1-已配送)  原
     * 改
     * 配送状态(0-模板配送,1-车间配送,2-已配送)  原
     */
    private Integer deliveryStatus;

    /**
     * 科室code集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> departmentCodeList;


    /**
     * 排序状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean sortStatus;

    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;

    /**
     * 班组主键列表
     */
    private List<String> deptIdList;

    /**
     * 菲票id(app配套日计划扫码所需字段)
     */
    @QueryWrapperConfig(ignore = true)
    private String printId;

    /**
     * 季度-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;
    /**
     * 更新时间
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDateTime updateTime;
    /**
     * 报工是否审核(0:未审核 1:已审核)
     */
    @QueryWrapperConfig(field = "report_examine_status", queryWrapperEnum = QueryWrapperEnum.EQ)
    private Boolean reportExamineStatus;

    /**
     * 套装标识
     */
    @QueryWrapperConfig(ignore = true)
    private String suit;
}
