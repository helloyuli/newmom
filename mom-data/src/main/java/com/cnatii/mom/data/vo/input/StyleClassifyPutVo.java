package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 款式分类VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "更新款式分类VO")
@AllArgsConstructor
@NoArgsConstructor
public class StyleClassifyPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "面辅料分类主键", required = true)
    @NotBlank(message = "面辅料分类主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "分类名称")
    private String name;

    @Schema(description = "分类代码")
    private String code;

    @Schema(description = "父级分类主键")
    private String parentId;

    @Schema(description = "层级主键")
    private String wholeCode;

    @Schema(description = "是否为最后一个层级")
    private Boolean lastNode;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "小单定位")
    private Integer styleOrientation;

    @Schema(description = "人均日产量")
    private Integer dailyProduction;

    @Schema(description = "款式大类-字典表详情-code")
    private String styleCategoryCode;

    @Schema(description = "款式大类-字典表详情-name")
    private String styleCategoryName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}
