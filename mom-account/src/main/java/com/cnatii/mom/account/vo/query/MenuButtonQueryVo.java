package com.cnatii.mom.account.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
 * 菜单按钮表VO
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "菜单按钮表VO")
public class MenuButtonQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "菜单表主键")
    private String menuId;

    /**
     * 前端使用的菜单主键（用于跨租户关联Menu表）
     */
    private String targetId;

    /**
     * 客户端ID（用于跨租户关联Menu表）
     */
    private String clientId;


}
