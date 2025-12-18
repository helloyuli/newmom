package com.cnatii.mom.common.hanger.dto.modify;

import com.cnatii.mom.common.hanger.dto.add.StationOrbitAddDto;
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
 * 吊挂站位管理DTO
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
public class HangerStationModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂站位表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 站位名称
     */
    private String stationName;

    /**
     * 站位类型Code(字典表)
     */
    private String stationTypeCode;

    /**
     * 站位类型-name
     */
    private String stationTypeName;

    /**
     * 产线编号ID
     */
    private String lineId;

    /**
     * 站位状态(默认0:正常|1:满站|-2:停用)(字典表数据)
     */
    private String stationStatus;

    /**
     * 站位状态名称(字典表数据)
     */
    private String stationStatusName;

    /**
     * 展示状态(0:隐藏|默认1:显示)
     */
    private Boolean displayStatus;

    /**
     * 逻辑满战数
     */
    private Integer maxVolume;

    /**
     * 在轨衣架数
     */
    private Integer onTrackVolume;

    /**
     * 在途衣架数
     */
    private Integer onTransitVolume;

    /**
     * 总衣架数
     */
    private Integer currentVolume;

    /**
     * 当前员工ID
     */
    private String currentUserId;

    /**
     * 当前员工Name
     */
    private String currentUserName;

    /**
     * 工位ID
     */
    private String worktionId;

    /**
     * 工位CODE
     */
    private String worktionCode;

    /**
     * 工位名称
     */
    private String worktionName;

    /**
     * 吊挂品牌(默认:INA)(字典code)
     */
    private String hangerBrandCode;

    /**
     * 挂品牌(默认:INA)(字典name)
     */
    private String hangerBrandName;

    /**
     * 对应鸟勾站位ID
     */
    private String birdStationId;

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
     * 顺序号
     * */
    private Integer sortNum;

    /**
     * 站位orbit
     */
    private List<StationOrbitModifyDto> stationOrbitList;

    /**
     * 当前员工工号
     */
    private String currentWorkNo;
    
    /**
     * 站位硬满站状态(默认0:正常|1:停用)(字典表数据)
     */
    private String stationHardFullStatus;

    /**
     * 后道仓位操作点滚轮衣架编号
     */
    private String irocnCarrierCode;
    
    /**
     * 存储杆款色码值
     */
    private String ruleValues;

    /**
     * 当前员工考勤号
     */
    private String currentPresentNum;

    /**
     * 分配比例
     */
    private Integer proPortion;

    /**
     * pc修改人
     */
    private String pcUpdater;
    /**
     * pc修改人名称
     */
    private String pcUpdateName;
    /**
     * pc修改时间
     */
    private LocalDateTime pcUpdateTime;
}
