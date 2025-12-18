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
 * 数据字典详情表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增数据字典详情表VO")
@AllArgsConstructor
@NoArgsConstructor
public class DataDictionaryDetailPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号", required = true)
    private String tenantId;

    @Schema(description = "数据字典主键", required = true)
    @NotBlank(message = "数据字典主键不能为空")
    private String dictionaryCode;

    @Schema(description = "编码", required = true)
    @NotBlank(message = "编码不能为空")
    private String dictCode;

    @Schema(description = "名称", required = true)
    @NotBlank(message = "名称不能为空")
    private String dictName;

    @Schema(description = "默认标志")
    private Boolean defaultFlag;

    @Schema(description = "排序", required = true)
    private Integer dictSort;

    @Schema(description = "备注", required = true)
    private String memo;

    @Schema(description = "创建人", required = true)
    private String creator;

    @Schema(description = "修改人", required = true)
    private String updater;

}
