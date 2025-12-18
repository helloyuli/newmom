package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "报工记录表VO")
public class ReportRecordMoreQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "包信息列表")
    @NotEmpty(message = "包信息列表不能为空")
    private transient List<@NotNull BagInfo> bagList ;

    @Schema(description = "工段id列表")
    private List<String> workshopIdList;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "用户id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String userId;

    @Data
    public static class BagInfo {
        @Schema(description = "包Id")
        private String bagId;
        @Schema(description = "款号")
        private String modelCode;
        @Schema(description = "颜色")
        private String colourDetails;
    }


}
