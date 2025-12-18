package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * @Description: 加工方案工段分配
 * @Author: sxm
 * @Date: 2024/3/26 15:02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "加工方案工段分配")
public class ModelWorkshopAllocationModifyVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "基础数据工段主键列表")
    @NotNull(message = "工段主键列表不能为空")
    private List<String> dataWorkshopIdList;

    @Schema(description = "裁片主键列表")
    @NotNull(message = "裁片主键列表不能为空")
    private List<String> modelPartIdList;

    @Schema(description = "套装标识单个")
    private String suit;
}
