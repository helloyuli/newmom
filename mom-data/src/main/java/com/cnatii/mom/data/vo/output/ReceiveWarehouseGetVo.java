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

/**
 * <p>
 * 收货仓VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "收货仓VO")
@AllArgsConstructor
@NoArgsConstructor
public class ReceiveWarehouseGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "收货仓主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "收货仓代码")
    private String code;

    @Schema(description = "收货仓名称")
    private String name;

    @Schema(description = "交期提前量(天)")
    private Integer advanceDays;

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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "前端所需字段")
    private Boolean needOperation;

    @Schema(description = "来源名称")
    private String sourceName;
}
