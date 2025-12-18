package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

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
 * 吊挂返修处理统计表
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OverhaulStatistics extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 报告日期
     */
    private LocalDate reportDate;


    /**
     * 产线id
     */
    private String lineId;


    /**
     * 产线名称
     */
    private String lineName;


    /**
     * 产线编码
     */
    private String lineCode;


    /**
     * 工序id
     */
    private String processId;


    /**
     * 工序编码
     */
    private String processCode;


    /**
     * 工序名称
     */
    private String processName;


    /**
     * 总返修次数
     */
    private Integer sumOverhaulNum;


    /**
     * 处理返修数
     */
    private Integer handleOverhaulNum;


    /**
     * 异常描述
     */
    private String abnormalMemo;


    /**
     * 行动方案
     */
    private String actionPlan;


}
