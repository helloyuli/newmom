package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新VO")
public class SystemFunctionPutVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;

    @Schema(description = "功能代码")
    private String functionPath;

    @Schema(description = "功能名称")
    private String functionName;

    @Schema(description = "模块类型")
    private String moduleType;

}
