package com.cnatii.mom.common.report.dto.query;

import com.alibaba.excel.annotation.ExcelProperty;
import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
public class YieldApproveSummaryQueryDto extends CommonQueryDto implements Serializable {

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
     * 货号列表
     */
    private List<String> articleNoList;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 工序编码
     */
    @QueryWrapperConfig(field = "process_lib_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processLibCode;
    /**
     * 精准匹配
     */
    private String eqProcessLibCode;

    /**
     * 工序名
     */
    @QueryWrapperConfig(field = "process_lib_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processLibName;

    /**
     * 产线ID
     */
    private String lineId;
    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;


    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 排序状态
     */
    @QueryWrapperConfig( ignore = true)
    private Boolean sortStatus;

    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;
}
