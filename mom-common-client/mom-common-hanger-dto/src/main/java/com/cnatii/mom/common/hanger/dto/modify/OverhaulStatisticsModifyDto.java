package com.cnatii.mom.common.hanger.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂返修处理统计表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OverhaulStatisticsModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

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

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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

}
