package com.cnatii.mom.common.data.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 设备位置表DTO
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
public class DataDevicePositionModifyDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 设备位置主键
     */
    private String id;

    /**
     * 位置编号
     */
    private String posCode;

    /**
     * 位置名称
     */
    private String posName;

    /**
     * 所属区域code
     */
    private String posRegionCode;

    /**
     * 所属区域name
     */
    private String posRegion;

    /**
     * 位置负责人
     */
    private String posCurator;

    /**
     * 负责人电话
     */
    private String curatorPhone;

    /**
     * 启用状态(0:禁用|1:启用)
     */
    private Boolean posStatus;

    /**
     * 位置备注
     */
    private String remarks;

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

}
