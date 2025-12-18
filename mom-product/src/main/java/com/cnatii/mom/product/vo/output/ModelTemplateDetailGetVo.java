package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "模板管理明细表VO")
public class ModelTemplateDetailGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式模板主键")
    private String templateId;

    @Schema(description = "领用类型")
    private String receiveType;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部位名称")
    private String partName;

    @Schema(description = "设备代码")
    private String deviceCode;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "部位名称Id")
    private String partId;

    @Schema(description = "部位代码列表")
    private List<String> partCodeList;

    @Schema(description = "部位名称列表")
    private List<String> partNameList;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "尺码list")
    private List<String> measureList;

    @Schema(description = "申请数量")
    private Long applyNumber;

    @Schema(description = "完成数量")
    private Long finishNumber;

    @Schema(description = "板材用量(张)")
    private Long boardQuantity;

    @Schema(description = "板材重量 两位小数(克)")
    private BigDecimal boardWeight;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "申请类型中文")
    private String applyTypeName;

    @Schema(description = "计划完成日期")
    private LocalDate planFinishDate;

    @Schema(description = "实际完成日期")
    private LocalDate realFinishDate;

    @Schema(description = "领用类型中文")
    private String receiveTypeName;

    @Schema(description = "板材用量(吨)")
    private BigDecimal boardTonQuantity;

    @Schema(description = "出借日期")
    private LocalDateTime lendDate;

    @Schema(description = "出借/归还人名称")
    private String lendPersonName;

    @Schema(description = "前端按钮")
    private String btnsStatus;

    @Schema(description = "合并表格")
    private transient Object rowSelection_cellConfig;

    @Schema(description = "待归还数量")
    private Long returnNumber;

    @Schema(description = "领用数量")
    private Long lendNumber;

    @Schema(description = "库存数量")
    private Long stockNumber;

    @Schema(description = "累计废弃数量")
    private Long discardNumber;

    @Schema(description = "领用类型对应的数量汇总")
    private Integer countSummary;

}
