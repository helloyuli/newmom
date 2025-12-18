package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增报工记录表VO")
public class ReportRecordBagPostVoV2 implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "包id")
    @NotEmpty(message = "包id不能为空")
    private List<@NotBlank String> bagIdList;

    @Schema(description = "工序信息列表")
    @NotEmpty(message = "工序信息列表不能为空")
    private transient List<ProcessInfo> processInfoList;

    @Schema(description = "产线id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String lineId;
    /**
     * 部门id
     */
    private String deptId;

    /**
     * 货号
     */
    private String articleNo;

    @Data
    public static class ProcessInfo {
        @Schema(description = "工序id")
        private String processLibId;
        @Schema(description = "工序名称")
        private String processLibName;
        @Schema(description = "工序code")
        private String processLibCode;
        @Schema(description = "可报工数量")
    //    @Min(value = 1, message = "可报工数量不能小于1")
        private Integer number;
        @Schema(description = "工段id")
        private String workshopId;
        @Schema(description = "货号")
        private String articleNo;
    }

}
