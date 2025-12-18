package com.cnatii.mom.common.data.dto.view;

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
 * 设备类型表DTO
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
public class DataDeviceTypeViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 设备类型主键
     */
    private String id;

    /**
     * 类型编号
     */
    private String typeCode;

    /**
     * 类型名称
     */
    private String typeName;

    /**
     * 类型状态(0:关闭|1:开启)
     */
    private Boolean typeStatus;

    /**
     * 类型备注
     */
    private String remarks;

    /**
     * 符号类型
     */
    private String symbolType;

    /**
     * 线迹类型
     */
    private String stitchType;

    /**
     * 设备类型简称
     */
    private String shortName;

    /**
     * 设备类型线迹
     */
    private List<DeviceTypeThreadViewDto> threads;

    /**
     * 设备类型线迹
     */
    private String threadsJson;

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

}
