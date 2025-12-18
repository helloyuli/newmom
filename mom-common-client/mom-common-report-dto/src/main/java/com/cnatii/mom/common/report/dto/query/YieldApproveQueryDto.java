package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂产量上报表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldApproveQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 款式主键
     */
    private String modelId;


    /**
     * 款式主键
     */
    private List<String> modelIdList;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;
    /**
     * 模糊匹配
     */
    private String likeModelCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;
    /**
     * 模糊匹配
     */
    private String likeArticleNo;

    /**
     * 工序库主键
     */
    private String processLibId;
    /**
     * 工序库主键
     */
    @QueryWrapperConfig(field = "process_lib_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> processLibIdList;

    /**
     * 工序编码
     */
    @QueryWrapperConfig(field = "process_lib_code", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String processLibCode;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(field = "process_lib_code", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqProcessLibCode;
    /**
     * 模糊匹配
     */
    @QueryWrapperConfig(field = "process_lib_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeProcessLibCode;
    /**
     * 精准匹配
     */
    @QueryWrapperConfig(ignore = true)
    private String eqProcessLibName;
    /**
     * 模糊匹配
     */
    @QueryWrapperConfig(ignore = true)
    private String likeProcessLibName;

    /**
     * 工序名称-模糊匹配冗余
     */
    @QueryWrapperConfig(field = "process_lib_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processLibName;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线ID
     */
    private List<String> lineIdList;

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
    private String eqLineName;

    /**
     * 员工ID
     */
    private String userId;

    /**
     * 员工工号
     */
    private String userWorkCode;

    /**
     * 员工工号-模糊匹配
     */
    @QueryWrapperConfig(field = "user_work_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeUserWorkCode;

    /**
     * 员工名称
     */
    private String userName;
    /**
     * 精准匹配
     */
    private String eqUserName;
    /**
     * 模糊匹配
     */
    private String likeUserName;

    /**
     * 精准匹配
     */
    private String eqPresentUserName;
    /**
     * 报工日期(年月日)
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> presentDates;
    /**
     * 报工日期(年月日)
     */
    private LocalDate presentDate;
    /**
     * 报工日期起
     */
    @QueryWrapperConfig(field = "present_date", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDate startPresentDate;

    /**
     * 报工日期止
     */
    @QueryWrapperConfig(field = "present_date", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDate endPresentDate;

    /**
     * 审核状态(默认0:未审核|1:待审核|2:已审核)
     */
    private Integer approveStatus;
    /**
     * 同步时间
     */
    private LocalDateTime syncTime;

    /**
     * 审核状态列表，枚举值同审核状态
     */
    private List<Integer> approveStatusList;

    /**
     * 账单日期(年月日)
     */
    private LocalDate billDate;
    /**
     * 账单日期(年月日)
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> billDates;
    /**
     * 账单日期起
     */
    private LocalDate startBillDate;

    /**
     * 账单日期止
     */
    private LocalDate endBillDate;

    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;
    /**
     * 顺序号
     */
    private Integer printNextId;
    /**
     * 顺序号列表
     */
    private List<Integer> printNextIdList;

    /**
     * 重新汇算时间
     */
    private LocalDate reSummarizeDate;

    /**
     * 停用标志(0-启用,1-停用)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer disableFlag;

    /**
     * 创建时间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimeList;

    /**
     * 创建时间起
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;
}
