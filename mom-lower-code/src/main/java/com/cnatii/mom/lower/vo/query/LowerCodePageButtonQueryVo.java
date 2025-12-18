package com.cnatii.mom.lower.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class LowerCodePageButtonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "按钮主键")
    private String id;

    @Schema(description = "按钮主键列表")
    private List<String> idList;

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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
