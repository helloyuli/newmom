package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
 * 模板管理明细表VO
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
@Schema(description = "更新模板管理明细表VO")
public class ModelTemplateDetailPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式模板主键")
    private String templateId;

    @Schema(description = "领用类型")
    private String receiveType;

    @Schema(description = "部位id")
    private String partCode;

    @Schema(description = "部位代码列表")
    private List<String> partCodeList;

    @Schema(description = "部位代码")
    private String partId;

    @Schema(description = "部位名称")
    private String partName;

    @Schema(description = "设备代码")
    private String deviceCode;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "尺码")
    private List<String> measureList;

    @Schema(description = "申请数量")
    private Long applyNumber;

    @Schema(description = "完成数量")
    private Long finishNumber;

    @Schema(description = "板材用量(张)")
    private Long boardQuantity;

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

}
