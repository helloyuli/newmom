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
 * 存储杆呼叫任务从表（任务衣架）VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "存储杆呼叫任务从表（任务衣架）VO")
public class StorageTaskDetileQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "吊挂衣架表主键")
    private String id;

    @Schema(description = "吊挂衣架表主键列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "任务主表id")
    private String storageTaskId;

    @Schema(description = "衣架id")
    private String carrierId;

    @Schema(description = "衣架编号")
    private String carrierCode;

    @Schema(description = "当前产线")
    private String currentLineId;

    @Schema(description = "当前产线编号")
    private String currentLineCode;

    @Schema(description = "当前站位")
    private String currentStationId;

    @Schema(description = "当前站位编号")
    private String currentStationCode;

    @Schema(description = "站位进轨id")
    private String stationOrbitId;

    @Schema(description = "进轨编号")
    private String inOrbitCode;

    @Schema(description = "下一站")
    private String nextStationId;

    @Schema(description = "下一站编号")
    private String nextStationCode;

    @Schema(description = "下一站进轨id")
    private String nextOrbitId;

    @Schema(description = "下一站的进轨编号")
    private String nextOrbitCode;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "国家编号")
    private String countryCode;

    @Schema(description = "款号")
    private String style;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String singleFlowMeasures;

    @Schema(description = "产线")
    private String lineName;

    @Schema(description = "排序队列值")
    private String trainSort;

    @Schema(description = "完成状态")
    private Boolean finshStatus;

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

}
