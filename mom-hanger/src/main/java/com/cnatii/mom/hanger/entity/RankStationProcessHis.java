package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 人机排位站位工序表-历史表
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RankStationProcessHis extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 日志序号
     */
    private String logNo;
}
