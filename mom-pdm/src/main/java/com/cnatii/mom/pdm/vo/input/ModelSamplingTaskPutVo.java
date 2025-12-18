package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式打样任务表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新款式打样任务表VO")
public class ModelSamplingTaskPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
//    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "打样任务单号")
    private String samplingTaskNo;

    @Schema(description = "打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)")
    private Byte samplingStatus;

    @Schema(description = "齐套状态(0-待齐套,1-已齐套)")
    private Boolean kittingStatus;

    @Schema(description = "齐套完成时间")
    private LocalDateTime kittingTime;

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentSign;

    @Schema(description = "当前流程节点")
    private String currentProcessNode;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "是否追单(0:否 1:是)")
    private Boolean chaseOrder;

    @Schema(description = "面料状态(0:待齐套 1:已齐套)")
    private Integer fabricStatus;

    @Schema(description = "辅料状态(0:待齐套 1:已齐套)")
    private Integer accessoriesStatus;

    @Schema(description = "打样任务id")
    private String samplingTaskId;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "订单交期")
    private LocalDate deliveryTime;


    @Schema(description = "货号主键")
    private List<String> colorGroupIdList;

}
