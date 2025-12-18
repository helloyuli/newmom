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
public class YieldApproveGetOutLineUndoneVo implements Serializable {

    @Schema(description = "产线名称")
    private String lineName;
    @Schema(description = "产线编码")
    private String lineCode;
    @Schema(description = "货号")
    private String articleNo;
    /**
     * 顺序号
     */
    @Schema(description = "顺序号")
    private String printNextIdList;
}
