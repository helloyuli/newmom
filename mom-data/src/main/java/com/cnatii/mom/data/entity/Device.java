package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 设备信息表
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class Device extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 设备信息主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 设备编号
     */
    private String deviceCode;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 规格型号
     */
    private String specNo;

    /**
     * 设备类型ID
     */
    private String deviceTypeId;

    /**
     * 生产厂商
     */
    private String manufacturer;

    /**
     * 供应商
     */
    private String supplier;

    /**
     * 使用周期(单位:月)
     */
    private Integer useCycle;

    /**
     * 保养周期(单位:月)
     */
    private Integer maintainCycle;


    /**
     * 设备位置id
     */
    private String devicePositionId;

    /**
     * 设备位置name(位置表code+name)
     */
    private String devicePositionName;


    /**
     * 下次保养日期
     */
    private LocalDate nextMaintainDate;

    /**
     * 购买日期
     */
    private LocalDate buyDate;

    /**
     * 使用状态(0:未使用|1:已使用)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean deviceStatus;

    /**
     * 设备备注
     */
    private String remarks;

    /**
     * 来源标志
     */
    private String source;

    /**
     * 所属生产班组id
     */
    private String accountDeptId;

    /**
     * 所属生产班组name
     */
    private String accountDeptName;

    /**
     * 菲票文员
     */
    private String ticketPerson;
}
