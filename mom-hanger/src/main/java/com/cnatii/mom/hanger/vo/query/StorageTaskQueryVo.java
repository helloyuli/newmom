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
public class StorageTaskQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "任务编号")
    private Integer storageTaskCode;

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

    @Schema(description = "组别")
    private String lineName;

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

    @Schema(description = "任务包装数")
    private Integer packgNum;

    @Schema(description = "选择员工")
    private String checkUserId;

    @Schema(description = "选择员工名称")
    private String checkUserName;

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

    @Schema(description = "创建时间起止时间区间", example = "2025-08-20")
    private List<String> createTimeList;

}
