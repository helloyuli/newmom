package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * 吊挂衣架信息VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂衣架信息VO")
public class CarrierQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "编号")
    private String code;

    @Schema(description = "当前产线")
    private String currentLineId;

    @Schema(description = "状态(0:在途|1:在轨|2:异常)")
    private Integer status;

    @Schema(description = "当前站位")
    private String currentStationId;

    @Schema(description = "上一站")
    private String prevStationId;

    @Schema(description = "下一站")
    private String nextStationId;

    @Schema(description = "款号")
    private String style;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "顺序号")
    private Integer sort;

    @Schema(description = "单件流ID")
    private String singleFlowId;

    @Schema(description = "单件流code")
    private String singleFlowCode;

    @Schema(description = "锁定状态(1:已锁定指已经绑定单件流|默认0:未锁定)")
    private Boolean lockStatus;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startTime;

    @Schema(description = "时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endTime;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "尺码")
    private String singleFlowMeasures;

    @Schema(description = "当前站位集合")
    private List<String> currentStationIds;

    @Schema(description = "款号集合")
    private List<String> styleList;

    @Schema(description = "当前站位集合")
    transient List<String> stationIdList;

    @Schema(description = "设备MAC编码")
    private String deviceExternalCode;
}
