package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
public class StationOrbitQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 吊挂站位轨道表主键
     */
    private String id;

    /**
     * 吊挂站位轨道表主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 站位id
     */
    private String stationId;
    /**
    * 精准匹配
    */
    private String  eqStationId;

    /**
     * 站位编号
     */
    private String stationCode;
    /**
    * 精准匹配
    */
    private String  eqStationCode;

    /**
     * 进轨编号
     */
    private String inOrbitCode;
    /**
    * 精准匹配
    */
    private String  eqInOrbitCode;

    /**
     * 轨道状态(默认1:正常|2:满站)(字典表数据)
     */
    private String orbitStatus;
    /**
    * 精准匹配
    */
    private String  eqOrbitStatus;

    /**
     * 轨道状态名称(默认1:正常|2:满站)(字典表数据)
     */
    private String orbitStatusName;
    /**
    * 精准匹配
    */
    private String  eqOrbitStatusName;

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
     * 暂停状态(默认0:正常|1:禁用)(字典表数据)
     */
    private String orbitHardFullStatus;

    /**
     * 硬满站更新状态(默认0:正常|1:禁用)
     */
    private String orbitHardLoadStatus;

    /**
     * 备注
     */
    private String remarks;
    /**
    * 精准匹配
    */
    private String  eqRemarks;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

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
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
