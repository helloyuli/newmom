package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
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
@Schema(description = "新增模板管理明细表VO")
public class ModelTemplateDetailPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "款式模板主键")
    private String templateId;

    @Schema(description = "领用类型")
    private String receiveType;

    @Schema(description = "领用类型名称")
    private String receiveTypeName;

    @Schema(description = "部位id")
    private String partId;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部位名称")
    private String partName;

    @Schema(description = "设备代码")
    private String deviceCode;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "尺码集合")
    private List<String> measureList;

    @Schema(description = "申请数量")
    private Long applyNumber;

    @Schema(description = "完成数量")
    private Long finishNumber;

    @Schema(description = "借出数量")
    private Long lendNumber;

    @Schema(description = "板材用量(张)")
    private Long boardQuantity;

    @Schema(description = "板材重量 两位小数(克)")
    private BigDecimal boardWeight;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "库存数量")
    private Long stockNumber;

    @Schema(description = "待归还数量")
    private Long returnNumber;

    @Schema(description = "部件主键列表")
    private List<String> partCodeList;
}

