package com.cnatii.mom.data.vo.output;

//import com.cnaii.mom.common.core.util.CustomLocalDateTimeDeserializer;
//import com.cnaii.mom.common.core.util.CustomLocalDateTimeNormalSerializer;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 尺码表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "尺码表VO")
@NoArgsConstructor
@AllArgsConstructor
public class SizeGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "尺码主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "尺码名称")
    private String name;

    @Schema(description = "尺码类型")
    private String sizeType;

    @Schema(description = "尺码类型的枚举主键")
    private String sizeTypeDictId;

    @Schema(description = "尺码类型名称")
    private String sizeTypeName;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

//    @Schema(description = "修改人")
//    private String updater;
//
//    @Schema(description = "修改时间")
//    private LocalDateTime updateTime;

    @Schema(description = "前端所需字段")
    private Boolean needOperation;

    @Schema(description = "前端所需字段2")
    private Integer btnsStatus;

    @Schema(description = "来源名称")
    private String sourceName;

    @Schema(description = "特殊码标志(0-否,1-是)")
    private Integer specialFlag;

    @Schema(description = "基码标志(0-否,1-是)")
    private Integer basicSizeFlag;

    @Schema(description = "特殊码标志名称")
    private String specialFlagName;

    @Schema(description = "基码标志名称")
    private String basicSizeFlagName;

    @Schema(description = "子集数据")
    private List<SizeGetVo> children;
}
