package com.cnatii.mom.lower.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 页面表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "页面表VO")
@AllArgsConstructor
@NoArgsConstructor
public class LowerCodePageGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页面表主键")
    private String id;

    @Schema(description = "页面名称")
    private String name;

    @Schema(description = "模块主键")
    private String modelId;

    @Schema(description = "仅展示数据")
    private Byte onlyData;

    @Schema(description = "缩写名称")
    private String shortName;

    @Schema(description = "页面类型")
    private String pageType;

    @Schema(description = "页面配置")
    private String tableConfig;

    @Schema(description = "接口主键")
    private String interfaceId;

    @Schema(description = "通用接口接口类型")
    private String commonInterfaceType;

    @Schema(description = "组件主键")
    private String componentId;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
