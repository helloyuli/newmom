package com.cnatii.mom.lower.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 页面选项表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "更新页面选项表VO")
public class LowerCodePageSearchPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "选项主键", required = true)
    @NotBlank(message = "选项主键不能为空")
    private String id;

    @Schema(description = "页面主键")
    private String pageId;

    @Schema(description = "选项代码")
    private String dataIndex;

    @Schema(description = "选项名称")
    private String title;

    @Schema(description = "格数(可以理解为宽度，总共24格)")
    private Integer col;

    @Schema(description = "选项类型")
    private String valueType;

    @Schema(description = "初始值")
    private String initValue;

    @Schema(description = "选项数据来源(1-接口调用,2-枚举加载)")
    private Integer linkType;

    @Schema(description = "接口主键")
    private String interfaceId;

    @Schema(description = "接口参数")
    private String params;

    @Schema(description = "属性提示信息")
    private String placeholder;

    @Schema(description = "枚举code")
    private String enumCode;

    @Schema(description = "是否必传(1-是, 0-否)")
    private Boolean required;

    @Schema(description = "提示信息")
    private String requiredMsg;

    @Schema(description = "选项属性集合")
    private String fieldProps;

    @Schema(description = "关联属性字符串")
    private String dependenciesStr;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}
