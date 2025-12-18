
package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 产前计划-导入 bomVO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Data
public class PrePlanBomExcelPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Excel(name = "成衣色")
    private String readyToWearColor;

    @Excel(name = "类别")
    private String category;

    @Excel(name = "部位代码")
    @NotBlank(message = "部位代码不能为空")
    private String partCode;

    @Excel(name = "材料名称")
    @NotBlank(message = "材料名称不能为空")
    private String materialName;

    @Excel(name = "幅宽")
    private String width;

    @Excel(name = "克重")
    private String weight;

    @Excel(name = "布料颜色")
    private String colourDetails;

    @Excel(name = "规格")
    private String specs;

    @Excel(name = "使用部位")
    private String usedPart;

    @Excel(name = "单耗")
    private BigDecimal singleConsump;

    @Excel(name = "单位")
    private String unit;

    @Excel(name = "件数")
    private Integer quantity;

    @Excel(name = "实际领料")
    private BigDecimal actureMaterialConsump;

    @Excel(name = "备注")
    private String memo;

    /**
     * bom主键
     */
    private String bomId;

    /**
     * 款式主键
     */
    private String modelId;
}
