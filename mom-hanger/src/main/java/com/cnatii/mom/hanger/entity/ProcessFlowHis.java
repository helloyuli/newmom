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
 * 款式工序流-历史表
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
public class ProcessFlowHis extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式工序流主键
     */
    private String processFlowId;

    /**
     * 版本
     */
    private Integer version;

    /**
     * 日志序号
     */
    private String logNo;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 部件主键
     */
    private String componentId;

    /**
     * 部件代码
     */
    private String componentCode;

    /**
     * 部件名称
     */
    private String componentName;

    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 标准工时
     */
    private Integer standTime;

    /**
     * 设备主键
     */
    private String workshopId;

    /**
     * 设备名称
     */
    private String workshopName;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 产线类型
     */
    private Byte lineType;

    /**
     * 下道工序所属部件
     */
    private String nextComponentProcessId;

    /**
     * 下道工序主键
     */
    private String nextProcessId;

    /**
     * 上道工序所属部件主键以及工序主键(部件主键-工序主键,部件主键-工序主键)
     */
    private String beforeProcessIdStr;

}
