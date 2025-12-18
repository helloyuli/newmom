package com.cnatii.mom.lower.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 页面列表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "更新页面列表VO")
public class LowerCodePageHeaderPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "表头主键", required = true)
    @NotBlank(message = "表头主键不能为空")
    private String id;

    @Schema(description = "页面主键")
    private String pageId;

    @Schema(description = "父表头主键")
    private String parentId;

    @Schema(description = "类型")
    private String valueType;

    @Schema(description = "表头名称")
    private String title;

    @Schema(description = "表头代码")
    private String dataIndex;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}
