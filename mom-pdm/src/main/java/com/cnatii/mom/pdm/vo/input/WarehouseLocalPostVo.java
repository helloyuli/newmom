package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 库位维护表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增库位维护表VO")
public class WarehouseLocalPostVo implements Serializable {

    private static final long serialVersionUID = 1L;



//    @Schema(description = "库位代码")
//    @NotBlank(message = "库位代码不能为空")
//    private String localCode;

    @Schema(description = "库位名称")
    @NotBlank(message = "库位名称不能为空")
    private String localName;

    @Schema(description = "仓库主键")
    private String warehouseId;

    @Schema(description = "库区主键")
    private String areaId;

    @Schema(description = "最小库存量")
    private Integer minInventory;

    @Schema(description = "最大库存量")
    private Integer maxInventory;

    @Schema(description = "单位编码")
    private String unitCode;

    @Schema(description = "单位名称")
    private String unitName;

    @Schema(description = "状态(0-禁用,1-启用)")
    private Boolean status;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "二维码图片地址")
    private String imgUrl;

}
