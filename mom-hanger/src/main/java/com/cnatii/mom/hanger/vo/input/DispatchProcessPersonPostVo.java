package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 派工工序员工表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增派工工序员工表VO")
public class DispatchProcessPersonPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "派工工序主键")
    private String dispatchProcessId;

    @Schema(description = "员工主键")
    private String userId;


}
