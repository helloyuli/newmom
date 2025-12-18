package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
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
public class ReportRecordBagPostVoV3 implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "派工主键id")
    private String dispatchId;

    @Schema(description = "派工货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "部门")
    private String deptName;

    @Schema(description = "部门")
    private String deptId;


    @Schema(description = "工序信息列表")
    @NotEmpty(message = "工序信息列表不能为空")
    private transient List<ProcessInfo> processInfoList;


    @Data
    public static class ProcessInfo {
        @Schema(description = "工序id")
        private String processLibId;
        @Schema(description = "工序名称")
        private String processLibName;
        @Schema(description = "工序code")
        private String processLibCode;
        @Schema(description = "可报工数量")
        private Integer number;
    }

}
