package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 线用量工序明细VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "线用量工序明细VO")
public class LineUsageProcessItemListQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "线用量item ID不能为空")
    @Schema(description = "线用量item ID")
    private String lineUsageId;

    @Schema(description = "工序名称")
    private String likeProcessName;

    @Schema(description = "工段编码")
    private String workshop;

}
