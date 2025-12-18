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
 * 数据字典表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "更新数据字典表VO")
@AllArgsConstructor
@NoArgsConstructor
public class DataDictionaryPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "数据字典表主键", required = true)
    @NotBlank(message = "数据字典表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "字典代码")
    private String code;

    @Schema(description = "字典名称")
    private String name;

    @Schema(description = "是否为系统默认")
    private String defaultFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}
