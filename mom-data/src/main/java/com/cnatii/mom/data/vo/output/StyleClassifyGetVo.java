package com.cnatii.mom.data.vo.output;

import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式分类VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式分类VO")
public class StyleClassifyGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "面辅料分类主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "分类名称")
    private String name;

    @Schema(description = "分类代码")
    private String code;

    @Schema(description = "父级分类主键")
    private String parentId;

    @Schema(description = "父级分类命名成")
    private String parentName;

    @Schema(description = "父级分类代码")
    private String parentCode;

    @Schema(description = "层级主键")
    private String wholeCode;

    @Schema(description = "是否为最后一个层级")
    private Boolean lastNode;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "人均日产量")
    private Integer dailyProduction;

    @Schema(description = "小单定位")
    private Integer styleOrientation;

    @Schema(description = "发送前端小单定位")
    private String styleOrientationName;

    @Schema(description = "款式大类-字典表详情-code")
    private String styleCategoryCode;

    @Schema(description = "款式大类-字典表详情-name")
    private String styleCategoryName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "子节点")
    private List<DataStyleClassifyViewDto> children;

    @Schema(description = "前端所需字段")
    private Boolean needOperation;

    @Schema(description = "来源名称")
    private String sourceName;
}
