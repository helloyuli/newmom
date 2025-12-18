package com.cnatii.mom.system.vo.output;

import com.cnatii.mom.common.entity.vo.BasicVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * <p>
 * 功能菜单映射VO
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "功能菜单映射VO")
public class SystemFunctionMenuMapGetVo extends BasicVO {

    private static final long serialVersionUID = 1L;
    private String id;

    @Schema(description = "功能ID")
    private String functionId;

    @Schema(description = "功能代码")
    private String functionPath;
    /**
     * 功能名称
     */
    @Schema(description = "功能名称")
    private String functionName;

    @Schema(description = "菜单主键")
    private String menuCode;

    @Schema(description = "菜单名称")
    private String menuName;

    /**
     * 是否统计次数
     */
    private Boolean statisticsEnabled;
    /**
     * 是否统计次数
     */
    private String statisticsEnabledName;
}
