package com.cnatii.mom.pdm.vo.output;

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
 * 跳码配置基础码详情表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "跳码配置基础码详情表VO")
public class ModelJumpYardSizeDetailGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "跳码主表ID")
    private String jumpYardId;

    @Schema(description = "跳码基础尺码主键")
    private String jumpYardSizeId;

    @Schema(description = "尺码")
    private String sizeLabel;

    @Schema(description = "尺码数据")
    private String sizeData;

    @Schema(description = "尺码类型：1-正常尺码 2-基础尺码")
    private Integer sizeType;

    @Schema(description = "排序号")
    private Integer sortNum;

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
