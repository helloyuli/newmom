package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 人机排位站位工序表-历史表DTO
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankStationProcessHisViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 人机排位主表主键
     */
    private String rankId;

    /**
     * 人机排位站位表主键
     */
    private String rankStationId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 产线类型
     */
    private Byte lineType;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 标准工时
     */
    private Integer standTime;

    /**
     * 上一道工序主键
     */
    private String beforeProcessId;

    /**
     * 下一道工序主键
     */
    private String nextProcessId;

    /**
     * 状态
     */
    private Byte status;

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
     * 日志序号
     * */
    private String logNo;
}
