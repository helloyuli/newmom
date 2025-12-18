package com.cnatii.mom.common.crop.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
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
public class DeviceBindQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 裁剪指令床次表
     */
    private String id;

    /**
     * 裁剪指令床次表列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 绑定类型1裁剪报；2平板拉布
     */
    private Integer bindType;

    /**
     * 用户主键
     */
    private String userId;
    /**
     * 精准匹配
     */
    private String eqUserId;

    /**
     * 用户名称
     */
    private String userName;
    /**
     * 精准匹配
     */
    private String eqUserName;

    /**
     * 设备主键
     */
    private String deviceId;
    /**
     * 精准匹配
     */
    private String eqDeviceId;
    /**
     * 设备类型编号
     */
    private String deviceTypeCode;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 精准匹配
     */
    private String eqDeviceName;

    /**
     * 设备编号
     */
    private String deviceCode;
    /**
     * 精准匹配
     */
    private String eqDeviceCode;

    /**
     * 设备类型ID
     */
    private String deviceTypeId;
    /**
     * 精准匹配
     */
    private String eqDeviceTypeId;

    /**
     * 完成状态
     */
    private Boolean state;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
