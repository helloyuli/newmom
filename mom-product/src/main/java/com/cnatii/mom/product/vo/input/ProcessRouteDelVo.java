package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 工艺路线表VO
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "删除工艺路线表VO")
public class ProcessRouteDelVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "删除ID集合")
    private List<String> idList;
}
