package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 吊挂衣架更换表流水信息VO
 * </p>
 *
 * @author ZhangYu
 * @since 2024-04-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂衣架更换表流水信息VO")
public class CarrierReplaceQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "吊挂衣架更换表主键")
    private String id;

    @Schema(description = "吊挂衣架更换表主键列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "旧衣架编号")
    private String oldCarrierCode;

    @Schema(description = "新衣架编号")
    private String newCarrierCode;

    @Schema(description = "单件流ID")
    private String singleFlowId;

    @Schema(description = "款号")
    private String style;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "当前产线")
    private String currentLineId;

    @Schema(description = "当前站位")
    private String currentStationId;

    @Schema(description = "下一站")
    private String nextStationId;

    @Schema(description = "进轨编号")
    private String inOrbitCode;

    @Schema(description = "下一站的进轨编号")
    private String nextOrbitCode;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
