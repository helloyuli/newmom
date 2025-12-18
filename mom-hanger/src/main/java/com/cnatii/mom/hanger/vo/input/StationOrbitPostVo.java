package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增吊挂站位轨道配置VO")
public class StationOrbitPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "站位id")
    private String stationId;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "进轨编号")
    @NotBlank(message = "进轨编号不能为空")
    private String inOrbitCode;

    @Schema(description = "轨道状态(默认1:正常|2:满站)(字典表数据)")
    private String orbitStatus;

    @Schema(description = "轨道状态名称(默认1:正常|2:满站)(字典表数据)")
    private String orbitStatusName;

    @Schema(description = "逻辑满战数")
    @NotNull(message = "逻辑满战数不能为空")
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

    @Schema(description = "PAD平板暂停状态(默认0:启用|1:暂停)")
    private String orbitHardFullStatus;

    @Schema(description = "硬满载(默认0:正常|1:禁用)")
    private String orbitHardLoadStatus;
}
