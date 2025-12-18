package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 存储杆呼叫任务主表VO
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
@Schema(description = "存储杆呼叫任务主表VO")
public class StorageTaskGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "国家编号")
    private String countryCode;

    @Schema(description = "款式")
    private String style;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String singleFlowMeasures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "组别")
    private String lineName;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "站位名称")
    private String stationName;

    @Schema(description = "衣架数量")
    private Integer carrierSum;

    @Schema(description = "是否烘干")
    private String dryerStatus;

    @Schema(description = "任务存储杆id集合")
    private String ruleStoreIds;

    @Schema(description = "任务烘干机id集合")
    private String ruleDryerIds;

    @Schema(description = "任务包装站id集合")
    private String rulePackgIds;

    @Schema(description = "任务包装数")
    private Integer packgNum;

    @Schema(description = "选择员工名称")
    private String checkUserName;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
