package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 设备绑定明细表DTO
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DeviceBindViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 裁剪指令床次表
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 绑定类型1裁剪报；2平板拉布
     */
    private Integer bindType;

    /**
     * 用户主键
     */
    private String userId;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 设备主键
     */
    private String deviceId;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备编号
     */
    private String deviceCode;

    /**
     * 设备类型ID
     */
    private String deviceTypeId;
    /**
     * 设备类型编号
     */
    private String deviceTypeCode;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 完成状态
     */
    private Boolean state;

    /**
     * 删除标识
     */
    private Boolean delFlag;



    /**
     * 操作人id
     */
    private List<String> operatePersonList;


    /**
     * 操作人名称
     */
    private String operatePersonNameJoin;

}
