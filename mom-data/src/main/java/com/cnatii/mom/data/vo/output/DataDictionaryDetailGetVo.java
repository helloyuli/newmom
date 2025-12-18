package com.cnatii.mom.data.vo.output;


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
 * 数据字典详情表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "数据字典详情表VO")
@AllArgsConstructor
@NoArgsConstructor
public class DataDictionaryDetailGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "数据字典详情表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "数据字典主键")
    private String dictionaryCode;

    @Schema(description = "编码")
    private String dictCode;

    @Schema(description = "名称")
    private String dictName;

    @Schema(description = "默认标志")
    private Boolean defaultFlag;

    @Schema(description = "排序")
    private Integer dictSort;

    @Schema(description = "备注")
    private String memo;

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


    @Schema(description = "前端所需字段")
    private Boolean needOperation;
}
