package com.cnatii.mom.common.crop.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片车管理DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropSupermarketCarViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 裁片车编号
     */
    private String carCode;

    /**
     * 裁片车类型
     */
    private String carType;

    /**
     * 禁用状态(0:禁用1:启用)
     */
    private Boolean carStatus;

    /**
     * 当前库位ID
     */
    private String locationId;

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
