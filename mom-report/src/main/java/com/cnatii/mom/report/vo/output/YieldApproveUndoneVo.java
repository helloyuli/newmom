package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂产量上报表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产量上报表VO")
public class YieldApproveUndoneVo implements Serializable {

    @Schema(description = "工序编码")
    private String processLibCode;
    @Schema(description = "工序编码")
    private String processLibName;
    @Schema(description = "货号")
    private String articleNo;
    /**
     * 报工产量
     */
    @Schema(description = "报工产量")
    private Integer num;
    /**
     * 停用标志(0-启用,1-停用)
     * */
    private Integer disableFlag;

    /**
     * 停用标志名称
     * */
    @Schema(description = "停用标志名称")
    private String disableFlagName;
}
