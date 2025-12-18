package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂站位管理
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class Station extends TenantEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂站位表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 站位状态(默认1:正常|2:满站|0:停用)(字典表数据)
     */
    private String stationStatus;

    /**
     * 展示状态(0:隐藏|默认1:显示)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean displayStatus;

    /**
     * 站位状态名称(字典表数据)
     */
    private String stationStatusName;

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
     * 外挂设备MAC编码
     */
    private String deviceExternalCode;

    /**
     * 外挂设备名称
     */
    private String deviceExternalName;

    /**
     * 对应鸟勾站位ID
     */
    private String birdStationId;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 顺序号
     */
    private Integer sortNum;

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
     * 产线编号
     */
    private String lineCode;

    /**
     * 单轨轨道编号
     */
    private String inOrbitCode;

    /**
     * 锁定状态(1:已锁定指已经绑定单件流|默认0:未锁定)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean lockStatus;

    /**
     * 存储杆款色码值
     */
    private String ruleValues;

    /**
     * 分配比例
     */
    private Integer proPortion;

    /**
     * 当前考勤号
     */
    private String currentPresentNum;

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
