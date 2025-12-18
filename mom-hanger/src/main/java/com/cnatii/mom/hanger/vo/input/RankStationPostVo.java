package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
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
 * 人机排位站位表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增人机排位站位表VO")
public class  RankStationPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "人机排位主表主键")
    @NotBlank(message = "人机排位记录主键不能为空")
    private String rankId;

    @Schema(description = "站位主键")
    @NotBlank(message = "站位为必填项")
    private String stationId;

    @Schema(description = "站位人员主键")
    private String stationUserId;

    @Schema(description = "站位人员名称")
    private String stationUserName;

    @Schema(description = "产线主键")
    @NotBlank(message = "产线为必填项")
    private String stationLineId;

}
