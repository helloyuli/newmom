package com.cnatii.mom.hanger.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * @author sxm
 * @describe 时段产量VO
 * @date 2024/3/14 14:07
 **/
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "时段产量VO")
public class PeriodYieldQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "产线主键")
    @NotBlank(message = "产线不可为空")
    private String lineId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不可为空")
    private String modelCode;

    @Schema(description = "日期")
    @NotNull(message = "日期不可为空")
    private LocalDate dayDate;

    @Schema(description = "工序名称")
    private List<String> processLibNameList;

    @Schema(description = "工序Code")
    private List<String> processLibCodeList;

}
