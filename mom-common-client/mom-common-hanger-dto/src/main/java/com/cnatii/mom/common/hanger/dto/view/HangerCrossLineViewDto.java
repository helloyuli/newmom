package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂跨线配置DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class HangerCrossLineViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 吊挂跨线表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 前置产线ID
     */
    private String preLineId;
    private String preLineName;

    /**
     * 后置产线ID
     */
    private String backLineId;
    private String backLineName;

    /**
     * 启用状态(0:停用|1:启用)
     */
    private Boolean crossStatus;

    /**
     * 备注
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
