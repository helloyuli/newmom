package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂产量上报汇总表DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldApproveUserSummaryQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 工序编码
     */
    private String processLibCode;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;
    /**
     * 精准匹配
     */
    private String eqLineCode;

    /**
     * 产线名称
     */
    private String lineName;
    /**
     * 精准匹配
     */
    private String eqUserId;

    /**
     * 员工工号
     */
    private String userWorkCode;
    /**
     * 精准匹配
     */
    private String eqUserWorkCode;

    /**
     * 员工名称
     */
    private String userName;
    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;

    /**
     * 工序编码-模糊
     */
    @QueryWrapperConfig(ignore = true)
    private String likeProcessLibCode;

    /**
     * 工序名-模糊
     */
    @QueryWrapperConfig(ignore = true)
    private String likeProcessLibName;
}
