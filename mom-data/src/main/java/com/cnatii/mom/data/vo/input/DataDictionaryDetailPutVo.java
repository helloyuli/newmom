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
@Schema(description = "更新数据字典详情表VO")
@AllArgsConstructor
@NoArgsConstructor
public class DataDictionaryDetailPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "数据字典详情表主键", required = true)
    @NotBlank(message = "数据字典详情表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "数据字典主键")
    private String dictionaryCode;

    @Schema(description = "编码")
    private String dictCode;

    @Schema(description = "名称")
    private String dictName;

    @Schema(description = "默认标志")
    private Boolean defaultFlag;

    @Schema(description = "排序")
    private Integer dictSort;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}
