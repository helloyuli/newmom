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
 * 页面列表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "页面列表VO")
@AllArgsConstructor
@NoArgsConstructor
public class LowerCodePageHeaderGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "表头主键")
    private String id;

    @Schema(description = "页面主键")
    private String pageId;

    @Schema(description = "父表头主键")
    private String parentId;

    @Schema(description = "类型")
    private String valueType;

    @Schema(description = "表头名称")
    private String title;

    @Schema(description = "表头代码")
    private String dataIndex;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
