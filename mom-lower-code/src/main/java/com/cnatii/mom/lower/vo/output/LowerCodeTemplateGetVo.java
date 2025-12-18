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
 * 导入模板表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "导入模板表VO")
@AllArgsConstructor
@NoArgsConstructor
public class LowerCodeTemplateGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "模板表主键")
    private String id;

    @Schema(description = "模板名称")
    private String name;

    @Schema(description = "模板下载地址")
    private String templateUrl;

    @Schema(description = "下载文件名")
    private String fileName;

    @Schema(description = "下载文件类型")
    private String fileType;

    @Schema(description = "模板备注")
    private String memo;

    @Schema(description = "创建人主键")
    private Long creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人主键")
    private Long updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
