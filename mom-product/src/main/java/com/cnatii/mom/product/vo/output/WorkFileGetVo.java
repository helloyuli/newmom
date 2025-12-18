package com.cnatii.mom.product.vo.output;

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
 * 生产文件库VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "生产文件库VO")
@AllArgsConstructor
@NoArgsConstructor
public class WorkFileGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "文件库主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "相关主键")
    private String linkId;

    @Schema(description = "文件产生的相关节点")
    private String fileNode;

    @Schema(description = "文件类型")
    private String fileType;

    @Schema(description = "链接")
    private String url;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
