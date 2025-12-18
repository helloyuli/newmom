package com.cnatii.mom.account.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 菜单显示列表VO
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
@Schema(description = "菜单显示列表VO")
public class MenuColumnQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "菜单显示列表主键")
    private String id;

    @Schema(description = "菜单显示列表主键列表")
    private List<String> idList;

    @Schema(description = "菜单表主键")
    private String menuId;

    @Schema(description = "显示列名称")
    private String columnName;

    @Schema(description = "显示列代码")
    private String columnCode;

}
