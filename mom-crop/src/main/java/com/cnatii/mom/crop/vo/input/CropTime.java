package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @ClassName CropTime
 * @Description
 * @Author fyname
 * @Date 2023-10-30 16:17
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "领料单查询信息VO")
public class CropTime {


    @Schema(description = "裁剪单主键")
    @NotBlank(message = "裁剪单主键不能为空")
    private String instructFormId;


}
