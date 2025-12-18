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
 * 页面按钮表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "页面按钮表VO")
@AllArgsConstructor
@NoArgsConstructor
public class LowerCodePageButtonGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "按钮主键")
    private String id;

    @Schema(description = "页面主键")
    private String pageId;

    @Schema(description = "按钮类型(1-页面按钮，2-行内按钮)")
    private Byte buttonType;

    @Schema(description = "调用方法类型")
    private String funType;

    @Schema(description = "按钮名称")
    private String title;

    @Schema(description = "跳转类型(1-普通API调用,2-跳转具体页面)")
    private Integer targetType;

    @Schema(description = "目标页面主键")
    private String targetPageId;

    @Schema(description = "按钮调用API")
    private String interfaceId;

    @Schema(description = "父按钮主键（当按钮类型为跳转表格时，存在子按钮）")
    private String parentButtonId;

    @Schema(description = "下载页面模板主键")
    private String templateId;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
