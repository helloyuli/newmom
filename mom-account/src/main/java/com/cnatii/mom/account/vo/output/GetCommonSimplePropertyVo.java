package com.cnatii.mom.account.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 公共加载简单属性对象
 *
 * @author leon
 * @date 2023/03/24
 */
@Data
public class GetCommonSimplePropertyVo {

    @Schema(description = "标题1", example = "")
    private String label;

    @Schema(description = "属性值", example = "")
    private String value;

    @Schema(description = "属性值2", example = "")
    private String key;

    @Schema(description = "属性值3", example = "")
    private String code;

    @Schema(description = "标题2", example = "")
    private String name;

    @Schema(description = "标题3", example = "")
    private String title;

    @Schema(description = "属性值", example = "")
    private List<GetCommonSimplePropertyVo> children;
}
