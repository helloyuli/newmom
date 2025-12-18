package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 配套交接尺码配套明细VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "配套交接尺码配套明细VO")
public class MatingDeliverMeasuresDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "交接表主键")
    private String matingDeliverId;

    @Schema(description = "交接单号")
    private String matingDeliverCode;

    @Schema(description = "交接尺码主键")
    private String matingDeliverMeasuresId;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "尺码排序")
    private String measuresSort;

    @Schema(description = "款式裁片主键")
    private String modelPartId;

    @Schema(description = "裁片布种")
    private String modelPartCode;

    @Schema(description = "裁片名称")
    private String modelPartName;

    @Schema(description = "裁片车id")
    private String carId;

    @Schema(description = "裁片车")
    private String carCode;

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

    @Schema(description = "数量")
    private Integer supermarketNumber;

    @Schema(description = "裁片明细")
    private List<MatingDeliverMeasuresDetailGetVo> modelPartList;

}
