package com.cnatii.mom.pdm.vo.input;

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
@Schema(description = "新增款式打样任务表VO")
public class ModelSamplingTaskPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式代码")
    @NotBlank(message = "款式代码不能为空")
    private String modelCode;

    @Schema(description = "打样任务单号")
    @NotBlank(message = "打样任务单号不能为空")
    private String samplingTaskNo;

    @Schema(description = "打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)")
    @NotNull(message = "打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)不能为空")
    private Byte samplingStatus;

    @Schema(description = "齐套状态(0-待齐套,1-已齐套)")
    @NotNull(message = "齐套状态(0-待齐套,1-已齐套)不能为空")
    private Boolean kittingStatus;

    @Schema(description = "当前流程节点")
    @NotBlank(message = "当前流程节点不能为空")
    private String currentProcessNode;

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentSign;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "是否追单(0:否 1:是)")
    private Boolean chaseOrder;

    @Schema(description = "面料状态(0:待齐套 1:已齐套)")
    private Integer fabricStatus;

    @Schema(description = "辅料状态(0:待齐套 1:已齐套)")
    private Integer accessoriesStatus;

    @Schema(description = "复版次数")
    private Integer reproduceTimes;

}
