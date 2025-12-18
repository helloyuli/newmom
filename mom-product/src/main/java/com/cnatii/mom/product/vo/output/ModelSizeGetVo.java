package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式基础信息-关联尺码VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式基础信息-关联尺码VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelSizeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式尺码Id")
    private String id;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "尺码类型-字典表详情-name")
    private String sizeDictionaryDetailName;

    @Schema(description = "尺码类型-字典表详情-code")
    private String sizeDictionaryDetailCode;

    @Schema(description = "基础数据-尺码id")
    private String dataSizeId;

    @Schema(description = "基础数据-尺码name")
    private String dataSizeName;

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
