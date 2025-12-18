package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.product.vo.output.BaoGongGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
public class ReportRecordBagPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "工序库主键")
 //   @NotEmpty(message = "工序库主键不能为空")
    private List<@NotBlank String> processLibIdList;


    @Schema(description = "包id")
    @NotEmpty(message = "包id不能为空")
    private List<@NotBlank String> bagIdList;

    @Schema(description = "工序信息列表")
    private List<BaoGongGetVo.ProcessInfo> processInfoList;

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
        @Schema(description = "工段id")
        private String workshopId;
    }

}
