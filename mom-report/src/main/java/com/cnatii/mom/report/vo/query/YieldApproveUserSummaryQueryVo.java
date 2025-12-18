package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂产量上报汇总表VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产量上报汇总表VO")
public class YieldApproveUserSummaryQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序编码-模糊")
    private String likeProcessLibCode;

    @Schema(description = "工序名称")
    private String processLibName;

    @Schema(description = "工序名称-模糊")
    private String likeProcessLibName;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "员工ID")
    private String userId;

    @Schema(description = "员工工号")
    private String userWorkCode;

    @Schema(description = "员工名称")
    private String userName;
    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;
}
