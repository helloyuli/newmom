package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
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
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增吊挂站位管理VO")
public class StationPostVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "站位编号")
    @NotBlank(message = "站位编号不能为空")
    private String stationCode;

    @Schema(description = "站位名称")
    @NotBlank(message = "站位名称不能为空")
    private String stationName;

    @Schema(description = "站位类型Code(字典表)")
    @NotBlank(message = "站位类型Code(字典表)不能为空")
    private String stationTypeCode;

    @Schema(description = "产线编号ID")
    @NotBlank(message = "产线编号ID不能为空")
    private String lineId;

    @Schema(description = "站位状态(默认0:正常|1:满站|-1:停用)")
    @NotBlank(message = "站位状态(默认0:正常|1:满站|-1:停用)不能为空")
    private String stationStatus;

    @Schema(description = "展示状态(0:隐藏|默认1:显示)")
    private Boolean displayStatus;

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

    @Schema(description = "工位ID")
    @NotNull(message = "工位ID不能为空")
    private String worktionId;

    @Schema(description = "吊挂品牌(默认:INA)(字典code)")
    private String hangerBrandCode;

    @Schema(description = "对应鸟勾站位ID")
    private String birdStationId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "轨道信息")
    @NotEmpty(message = "轨道信息不能为空")
    private List<@Valid StationOrbitPostVo> stationOrbitList;
    
    @Schema(description = "站位硬满站状态(默认0:正常|1:停用)(字典表数据)")
    private String stationHardFullStatus;

    @Schema(description = "分配比例")
    private Integer proPortion;
}
