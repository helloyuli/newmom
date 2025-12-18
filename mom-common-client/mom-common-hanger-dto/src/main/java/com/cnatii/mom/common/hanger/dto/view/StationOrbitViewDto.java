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
 * 吊挂站位轨道配置DTO
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StationOrbitViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 吊挂站位轨道表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 站位id
     */
    private String stationId;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 进轨编号
     */
    private String inOrbitCode;

    /**
     * 轨道状态(默认1:正常|2:满站)(字典表数据)
     */
    private String orbitStatus;

    /**
     * 轨道状态名称(默认1:正常|2:满站)(字典表数据)
     */
    private String orbitStatusName;

    /**
     * 逻辑满战数
     */
    private Integer maxVolume;

    /**
     * 在途衣架数
     */
    private Integer onTransitVolume;

    /**
     * 在轨衣架数
     */
    private Integer onTrackVolume;

    /**
     * 总衣架数
     */
    private Integer currentVolume;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 顺序号
     */
    private Integer sortNum;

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
     * PAD暂停状态(默认0:启用|1:暂停)
     */
    private String orbitHardFullStatus;

    /**
     * 硬满载(默认0:正常|1:禁用)
     */
    private String orbitHardLoadStatus;

}
