package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 人机排位工序流
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RankProcessFlow extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 工序code
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 标准工时
     */
    private Integer standTime;

    /**
     * 排单时间
     * */
    private Integer leadTime;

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

    /**
     * 人机排位主键
     */
    private String rankId;

    /**
     * 回流标志(0-不回流,1-回流)
     * */
    private Integer reflowFlag;

    /**
     * 是否停用标志(0-启用,1-停用)
     * */
    private Integer disableFlag;

    @TableLogic
    private Boolean delFlag;

    /**
     * 是否为关键工序(0-否,1-是)
     * */
    private Integer importantProcessFlag;
}
