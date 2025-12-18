package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂站位轨道配置
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class StationOrbit extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂站位轨道表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 暂停状态(默认0:启用|1:暂停)
     */
    private String orbitHardFullStatus;

    /**
     * 硬满载(默认0:正常|1:禁用)
     */
    private String orbitHardLoadStatus;

}
