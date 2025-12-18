package com.cnatii.mom.hanger.vo.input;

import com.cnatii.mom.hanger.vo.query.StationQueryVo;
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
import java.util.List;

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
@Schema(description = "新增存储杆呼叫任务主表VO")
public class StorageTaskPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "任务编号")
    private Integer storageTaskCode;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "国家编号")
    private String countryCode;

    @Schema(description = "款式")
    private String style;

    @Schema(description = "是否烘干")
    private Boolean isDried;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String singleFlowMeasures;

    @Schema(description = "产线")
    private String lineName;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "站位id")
    private String stationId;

    @Schema(description = "站位编号")
    private String stationCode;

    @Schema(description = "任务存储杆id集合")
    private String ruleStoreIds;

    @Schema(description = "任务烘干机id集合")
    private String ruleDryerIds;

    @Schema(description = "任务包装站id集合")
    private String rulePackgIds;

    @Schema(description = "任务存储杆id集合")
    private List<String> ruleStoreIdList;

    @Schema(description = "任务烘干机id集合")
    private List<String> ruleDryerIdList;

    @Schema(description = "任务包装站id集合")
    private List<String> rulePackgIdList;

    @Schema(description = "任务包装数")
    private Integer packgNum;

    @Schema(description = "选择员工")
    private String checkUserId;

    @Schema(description = "员工id集合")
    private List<String> checkUserIdList;

    @Schema(description = "选择员工名称")
    private String chekUserName;

    @Schema(description = "页面数据id集合")
    private List<String> birdStorageIds;

}
