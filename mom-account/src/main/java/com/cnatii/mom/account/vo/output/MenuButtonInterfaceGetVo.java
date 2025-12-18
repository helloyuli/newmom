package com.cnatii.mom.account.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 菜单按钮接口表VO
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
@Schema(description = "菜单按钮接口表VO")
public class MenuButtonInterfaceGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜单按钮表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "菜单表主键")
    private String menuId;

    @Schema(description = "菜单按钮表主键")
    private String menuButtonId;

    @Schema(description = "接口名称")
    private String interfaceName;

    @Schema(description = "接口地址")
    private String interfacePath;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
