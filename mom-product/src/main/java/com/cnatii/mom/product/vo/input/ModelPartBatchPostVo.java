package com.cnatii.mom.product.vo.input;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 新增款式基础信息-批量处理部位表VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式基础信息-批量处理部位表VO")
public class ModelPartBatchPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "裁片部位id集合")
    @NotEmpty(message = "请选择工序")
    private List<String> idList;

}
