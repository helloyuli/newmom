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
 * 页面选项表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "页面选项表VO")
@AllArgsConstructor
@NoArgsConstructor
public class LowerCodePageSearchGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "选项主键")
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

    @Schema(description = "选项属性集合-字符串")
    private String fieldPropsStr;

    @Schema(description = "关联属性字符串")
    private String dependenciesStr;

    @Schema(description = "选项属性集合")
    private transient Object fieldProps;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
