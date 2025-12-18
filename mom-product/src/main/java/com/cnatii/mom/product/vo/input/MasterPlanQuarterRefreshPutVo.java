package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 主计划-季度计划VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新主计划-季度计划VO")
public class MasterPlanQuarterRefreshPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Size(min = 1, message = "请选择要刷新的记录")
    @Schema(description = "选种的记录ID")
    private List<String> idList;

}
