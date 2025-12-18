package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂站位轨道配置VO
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂站位轨道配置VO")
public class StationOrbitGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂站位轨道表主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "站位id")
    private String stationId;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "进轨编号")
    private String inOrbitCode;

    @Schema(description = "轨道状态(默认1:正常|2:满站)(字典表数据)")
    private String orbitStatus;

    @Schema(description = "轨道状态名称(默认1:正常|2:满站)(字典表数据)")
    private String orbitStatusName;

    @Schema(description = "逻辑满战数")
    private Integer maxVolume;

    @Schema(description = "在途衣架数")
    private Integer onTransitVolume;

    @Schema(description = "在轨衣架数")
    private Integer onTrackVolume;

    @Schema(description = "总衣架数")
    private Integer currentVolume;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "PAD平板暂停状态(默认0:启用|1:暂停)")
    private String orbitHardFullStatus;

    @Schema(description = "硬满载(默认0:正常|1:禁用)")
    private String orbitHardLoadStatus;

}
