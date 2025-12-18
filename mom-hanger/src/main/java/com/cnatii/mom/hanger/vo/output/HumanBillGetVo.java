package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 手工打菲VO
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "手工打菲VO")
public class HumanBillGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "手工打菲主键")
    private String id;

    @Schema(description = "菲票ID(FP前缀拼接)")
    private String humanBillId;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "吊挂产线ID")
    private String lineId;

    @Schema(description = "吊挂产线名称")
    private String lineName;

    @Schema(description = "吊挂产线编号")
    private String lineCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "总件数")
    private Integer number;

    @Schema(description = "校准状态(默认0:未同步|1:已同步)")
    private Boolean alignStatus;

    @Schema(description = "校准状态名称(默认0:未同步|1:已同步)")
    private String alignStatusName;

    @Schema(description = "同步人")
    private String alignUpdater;

    @Schema(description = "同步时间")
    private LocalDateTime alignTime;

    @Schema(description = "单件流生成状态(默认0:未生成|1:已生成)")
    private Boolean makeStatus;

    @Schema(description = "单件流生成状态(默认0:未生成|1:已生成)")
    private String makeStatusName;

    @Schema(description = "单件流生成人")
    private String makeUpdater;

    @Schema(description = "单件流生成时间")
    private LocalDateTime makeTime;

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

    @Schema(description = "按钮是否可用(0:显示删除按钮|生成单件流 1:显示查看菲票|数据同步 2:显示查看菲票)")
    private Integer btnsStatus;
}
