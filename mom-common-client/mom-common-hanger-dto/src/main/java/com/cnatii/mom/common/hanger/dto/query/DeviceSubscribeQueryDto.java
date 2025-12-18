package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 设备订阅表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DeviceSubscribeQueryDto extends CommonQueryDto implements Serializable {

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
     * 设备订阅表主键
     */
    private String id;

    /**
     * 设备订阅表主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 设备mac
     */
    @QueryWrapperConfig(field = "device_mac", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String deviceMac;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "device_mac", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqDeviceMac;

    /**
     * 设备名称
     */
    @QueryWrapperConfig(field = "device_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String deviceName;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "device_name", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqDeviceName;

    /**
     * 订阅状态(0:否|1:是)
     */
    private Boolean subStatus;

    /**
     * 对应产线ID
     */
    private String lineId;

    /**
     * 对应站位ID
     */
    private String stationId;

    /**
     * 菜单目录ID
     */
    private String menuId;

    /**
     * 备注
     */
    private String remark;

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

    /**
     * 创建时间起
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;

}
