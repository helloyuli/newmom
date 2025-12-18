package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 转款效率指定时间表VO
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新转款效率指定时间表VO")
public class TransferEfficiencySpecifyTimePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "转款效率指定时间主表id")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "时间类型(0:选择时间范围 1:单选天)")
    private Integer timeType;

    @Schema(description = "单选天集合(例：1,2,3,4,5)")
    private String recordDays;

    @Schema(description = "时间范围天开始")
    private Integer startDay;

    @Schema(description = "时间范围天结束")
    private Integer endDay;

    @Schema(description = "上班工时(0:不展示 1:展示)")
    private Boolean workingHoursShow;

    @Schema(description = "产出工时(0:不展示 1:展示)")
    private Boolean outputHoursShow;

    @Schema(description = "效率(0:不展示 1:展示)")
    private Boolean efficiencyShow;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "是否展示配置列表")
    private List<String> displayedList;

    @Schema(description = "单选天集合")
    private List<String> recordDaysList;

}
