package com.cnatii.mom.common.data.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 设备信息表DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataDeviceViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 设备信息主键
     */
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
     * 设备类型名称
     */
    private String deviceTypeName;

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
     * 下次保养日期
     */
    private LocalDate nextMaintainDate;

    /**
     * 购买日期
     */
    private LocalDate buyDate;

    /**
     * 设备位置id
     */
    private String devicePositionId;

    /**
     *
     * 工段(车间位置)位置
     */
    private String devicePositionName;

    /**
     * 使用状态(0:未使用|1:已使用)
     */
    private Boolean deviceStatus;

    /**
     * 设备备注
     */
    private String remarks;

    /**
     * 前端所需字段
     */
    private Boolean needOperation;

    /**
     * 来源标志
     */
    private String source;

    /**
     * 来源名称
     */
    private String sourceName;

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
     * 设备图片集合
     */
    private List<String> imgUrlList;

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

    /**
     * 其他通知人员
     */
    private List<String> otherPersonList;

    /**
     * 拉布操作员
     */
    private List<String> spreaderPersonList;

    /**
     * 裁剪操作员
     */
    private List<String> cropPersonList;

    /**
     * 分包操作员
     */
    private List<String> subPackagePersonList;
}
