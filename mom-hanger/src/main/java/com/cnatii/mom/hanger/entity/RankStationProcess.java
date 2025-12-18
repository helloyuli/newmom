package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 人机排位站位工序表
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RankStationProcess extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 人机排位站位表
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
    private Integer lineType;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 标准工时
     */
    private Integer standTime;

    /**
     * 排单时间(秒)
     * */
    private Integer leadTime;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 下一道工序主键
     * */
    private String nextProcessId;

    /**
     * 上一个工序的主键
     * */
    private String beforeProcessId;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 上一道工序代码
     */
    private String beforeProcessCode;

    /**
     * 下一道工序代码
     */
    private String nextProcessCode;
}
