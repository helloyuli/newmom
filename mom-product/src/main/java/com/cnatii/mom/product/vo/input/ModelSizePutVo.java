package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serializable;

/**
 * <p>
 * 款式基础信息-关联尺码VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新款式基础信息-关联尺码VO")
public class ModelSizePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式尺码Id")
    private String id;


    @Schema(description = "基础数据-尺码id")
    private String dataSizeId;



}
