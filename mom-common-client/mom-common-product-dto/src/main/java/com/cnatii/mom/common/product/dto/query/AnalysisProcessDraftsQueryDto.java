package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 工序分析草稿箱表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AnalysisProcessDraftsQueryDto extends CommonQueryDto implements Serializable {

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
     * 工序分析草稿箱主键
     */
    private String id;

    /**
     * 工序分析草稿箱主键列表
     */
    private List<String> idList;

    /**
     * 不等于的主键
     */
    private String neId;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 工序分析主键
     */
    private String analysisId;
    /**
     * 精准匹配
     */
    private String eqAnalysisId;

    /**
     * 工序分析主键列表
     */
    private List<String> analysisIdList;

    /**
     * 货号
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 工序代码
     */
    @QueryWrapperConfig(field = "process_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processCode;
    /**
     * 精准匹配
     */
    private String eqProcessCode;
    /**
     * 工序代码集合
     */
    @QueryWrapperConfig(field = "process_code", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> processCodeList;

    /**
     * 工序名称
     */
    @QueryWrapperConfig(field = "process_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processName;
    /**
     * 精准匹配
     */
    private String eqProcessName;

    /**
     * 工序名称列表
     */
    private List<String> processNameList;

    /**
     * 组件代码
     */
    private String componentCode;
    /**
     * 精准匹配
     */
    private String eqComponentCode;

    /**
     * 组件名称
     */
    private String componentName;
    /**
     * 精准匹配
     */
    private String eqComponentName;

    /**
     * 工段编号
     */
    private String workshopNo;

    /**
     * 工段代码
     */
    private String workshopCode;
    /**
     * 精准匹配
     */
    private String eqWorkshopCode;

    /**
     * 工段名称
     */
    private String workshopName;
    /**
     * 精准匹配
     */
    private String eqWorkshopName;

    /**
     * 不等于的工段名称
     */
    private String neWorkshopName;

    /**
     * 工段名称列表
     */
    private List<String> workshopNameList;

    /**
     * 针布代码
     */
    private String clothingTypeCode;
    /**
     * 精准匹配
     */
    private String eqClothingTypeCode;

    /**
     * 针布名称
     */
    private String clothingTypeName;
    /**
     * 精准匹配
     */
    private String eqClothingTypeName;

    /**
     * 机种
     */
    private String machineType;
    /**
     * 精准匹配
     */
    private String eqMachineType;

    /**
     * 机种名称
     */
    private String machineTypeName;
    /**
     * 精准匹配
     */
    private String eqMachineTypeName;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 异常时间(秒)
     */
    private Integer abnormalTime;

    /**
     * 工序等级
     */
    private String processLevel;
    /**
     * 精准匹配
     */
    private String eqProcessLevel;

    /**
     * 工序等级名称
     */
    private String processLevelName;
    /**
     * 精准匹配
     */
    private String eqProcessLevelName;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;

    /**
     * 排单时间
     */
    private Integer leadTime;

    /**
     * 错误类型(0-无错误,1-草稿箱内名称重复,2-临时工序库名称重复，3-工序禁用)
     */
    private Integer errorFlag;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 成本顺序号
     */
    private Integer costSortNumber;

    /**
     * 款号
     */
    private String modelCode;
}
