package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 模板管理出借记录详情表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新模板管理出借记录详情表VO")
public class ModelTemplateLendDetailPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式模板主键")
    private String templateId;

    @Schema(description = "款式模板明细主键")
    private String templateDetailId;

    @Schema(description = "出借记录主键")
    private String lendId;

    @Schema(description = "领用类型")
    private String receiveType;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部位名称")
    private String partName;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "出借/归还数量")
    private Long lendNumber;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "出借类型(0-出借,1-归还)")
    private Integer lendType;
}
