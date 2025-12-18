package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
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
 * 吊挂站位管理VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "吊挂站位管理VO")
@AllArgsConstructor
@NoArgsConstructor
public class StationGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂站位表主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "站位名称")
    private String stationName;

    @Schema(description = "站位类型Code(字典表)")
    private String stationTypeCode;

    @Schema(description = "站位类型Name(字典表)")
    private String stationTypeName;

    @Schema(description = "产线编号ID")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线编号name")
    private String lineName;

    @Schema(description = "站位状态(默认1:正常|2:满站|0:停用)(字典表数据)")
    private String stationStatus;

    @Schema(description = "展示状态(0:隐藏|默认1:显示)")
    private Boolean displayStatus;

    @Schema(description = "站位状态名称(字典表数据)")
    private String stationStatusName;

    @Schema(description = "逻辑满战数")
    private Integer maxVolume;

    @Schema(description = "在轨衣架数")
    private Integer onTrackVolume;

    @Schema(description = "在途衣架数")
    private Integer onTransitVolume;

    @Schema(description = "总衣架数")
    private Integer currentVolume;

    @Schema(description = "当前员工ID")
    private String currentUserId;

    @Schema(description = "当前员工Name")
    private String currentUserName;

    @Schema(description = "设备类型ID")
    private String deviceTypeId;

    @Schema(description = "设备类型name")
    private String deviceTypeName;

    @Schema(description = "工位ID")
    private String worktionId;

    @Schema(description = "工位CODE")
    private String worktionCode;

    @Schema(description = "工位名称")
    private String worktionName;

    @Schema(description = "吊挂品牌(默认:INA)(字典code)")
    private String hangerBrandCode;

    @Schema(description = "吊挂品牌(默认:INA)(字典name)")
    private String hangerBrandName;

    @Schema(description = "对应鸟勾站位ID")
    private String birdStationId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "部门班组name")
    private String deptName;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @NotEmpty(message = "轨道信息")
    private List<StationOrbitGetVo> stationOrbitList;
    
    @Schema(description = "站位硬满站状态(默认0:正常|1:停用)(字典表数据)")
    private String stationHardFullStatus;
    
    @Schema(description = "分配比例")
    private Integer proPortion;

    @Schema(description = "剩余数量")
    private Integer residue;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "pc修改人名称")
    private String pcUpdateName;

    @Schema(description = "pc修改时间")
    private LocalDateTime pcUpdateTime;

}
