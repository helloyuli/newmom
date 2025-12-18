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
 * 仓库维护表VO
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
@Schema(description = "新增仓库维护表VO")
public class WarehousePostVo implements Serializable {

    private static final long serialVersionUID = 1L;



//    @Schema(description = "仓库编码")
//    @NotBlank(message = "仓库编码不能为空")
//    private String warehouseCode;

    @Schema(description = "仓库名称")
    @NotBlank(message = "仓库名称不能为空")
    private String warehouseName;

    @Schema(description = "仓库容量")
    @NotBlank(message = "仓库容量不能为空")
    private String warehouseCapacity;

    @Schema(description = "可用容量")
    @NotBlank(message = "可用容量不能为空")
    private String availableCapacity;

    @Schema(description = "单位编码")
//    @NotBlank(message = "单位编码不能为空")
    private String unitCode;

    @Schema(description = "单位名称")
//    @NotBlank(message = "单位名称不能为空")
    private String unitName;

    @Schema(description = "状态(1-启用,0-禁用)")
//    @NotNull(message = "状态(0-启用,1-禁用)不能为空")
    private Boolean status;

    @Schema(description = "仓库地址")
    private String warehouseAddress;

    @Schema(description = "联系人")
    private String contactPerson;

    @Schema(description = "联系电话")
    private String tel;

    @Schema(description = "备注")
    private String memo;


}
