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
 * 库区维护表VO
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
@Schema(description = "新增库区维护表VO")
public class WarehouseAreaPostVo implements Serializable {

    private static final long serialVersionUID = 1L;



    @Schema(description = "仓库主键")
    @NotBlank(message = "仓库主键不能为空")
    private String warehouseId;

    @Schema(description = "仓库编码")
//    @NotBlank(message = "仓库编码不能为空")
    private String warehouseCode;

//    @Schema(description = "库区编码")
//    @NotBlank(message = "库区编码不能为空")
//    private String areaCode;

    @Schema(description = "库区名称")
    @NotBlank(message = "库区名称不能为空")
    private String areaName;

    @Schema(description = "库区类型(0-拣货区,1-备料区)")
    @NotNull(message = "库区类型(0-拣货区,1-备料区)不能为空")
    private Byte areaType;

    @Schema(description = "状态(0-禁用,1-启用)")
    @NotNull(message = "状态(0-禁用,1-启用)不能为空")
    private Boolean status;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "二维码图片地址")
    private String imgUrl;

}
