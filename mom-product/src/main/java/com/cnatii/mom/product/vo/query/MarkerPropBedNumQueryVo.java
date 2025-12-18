package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 唛架配比床次尺码数量表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "唛架配比床次尺码数量表VO")
public class MarkerPropBedNumQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "唛架配比床次尺码数量表主键")
    private String id;

    @Schema(description = "唛架配比床次尺码数量表主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "唛架配比表主键")
    private String propId;

    @Schema(description = "唛架配比床次表主键")
    private String propBedId;

    @Schema(description = "床次")
    private Integer bedCode;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "尺码的马克配比")
    private Integer sizeMaker;

    @Schema(description = "下单数量")
    private Integer orderNumber;

    @Schema(description = "排版数量")
    private Integer setNumber;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "本批次当前尺码待排件数")
    private Long quality;

    @Schema(description = "部位代码")
    private String partCode;

}
