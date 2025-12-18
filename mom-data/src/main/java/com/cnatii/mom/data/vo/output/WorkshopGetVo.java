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
 * 工段表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "工段表VO")
@NoArgsConstructor
@AllArgsConstructor
public class WorkshopGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "工段表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工段代码")
    private String code;

    @Schema(description = "工段名称")
    private String name;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "工段名称-简称(缩写)")
    private String nameAbbreviation;

    @Schema(description = "通用字段(1-是  0-否)")
    private Boolean currencyStatus;

    @Schema(description = "通用字段-name")
    private String currencyStatusName;

    @Schema(description = "菲票打印显示字段(1-是  0-否)")
    private Boolean philippineTicketShowStatus;

    @Schema(description = "菲票打印显示字段(1-是  0-否)")
    private String philippineTicketShowStatusName;

    @Schema(description = "工段所属阶段(0-产前准备阶段   1-生产阶段)")
    private Integer workshopPhase;

    @Schema(description = "工段所属阶段")
    private String workshopPhaseName;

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
