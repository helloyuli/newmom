package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 工序分析草稿箱表
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AnalysisProcessDrafts extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 工序分析草稿箱主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 工序分析主键
     */
    private String analysisId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 成本顺序号
     * */
    private Integer costSortNumber;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工序主键
     * */
    private String processId;

    /**
     * 组件代码
     */
    private String componentCode;

    /**
     * 组件名称
     */
    private String componentName;

    /**
     * 工段代码
     */
    private String workshopCode;

    /**
     * 工段code
     * */
    private String workshopNo;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 针布代码
     */
    private String clothingTypeCode;

    /**
     * 针布名称
     */
    private String clothingTypeName;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 异常时间(秒)
     */
    private Integer abnormalTime;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 工序等级名称
     */
    private String processLevelName;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;

    /**
     * 排单时间
     */
    private Integer leadTime;

    /**
     * 错误类型(0-无错误,1-草稿箱内名称重复，3-工序禁用)
     */
    private Integer errorFlag;

    /**
     * 错误信息
     * */
    private String errorMessage;

    /**
     * 匹配多个工序代码状态(1-是,0-否)
     * */
    private Integer matchMoreCodeFlag;
}
