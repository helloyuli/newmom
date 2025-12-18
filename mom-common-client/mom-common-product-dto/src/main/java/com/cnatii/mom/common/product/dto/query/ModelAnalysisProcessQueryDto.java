package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisProcessQueryDto extends CommonQueryDto implements Serializable {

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
     * 排序序号
     */
    private Integer sortNumber;
    /**
     * 成本排序序号
     * */
    private Integer costSortNumber;
    /**
     * 款式工序分析工序主键
     */
    private String tenantId;
    /**
     * 款式工序分析工序主键
     */
    private String id;

    /**
     * 款式工序分析工序主键列表
     */
    private List<String> idList;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键
     */
    private List<String> modelIdList;

    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式工序分析表主键
     */
    private String analysisId;

    /**
     * 款式工序分析表主键
     */
    private List<String> analysisIdList;

    /**
     * 精准匹配
     */
    private String eqAnalysisId;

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
     * 工序代码列表
     */
    private List<String> processCodeList;

    /**
     * 工序名称
     */
    @QueryWrapperConfig(field = "process_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processName;
    /**
     * 工序名称
     */
    private String eqProcessName;

    /**
     * 工序描述
     */
    private String processDescribe;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 针梭织代码
     */
    private String knittingCode;

    /**
     * 针梭织名称
     */
    private String knittingName;

    /**
     * 针布代码
     */
    private String clothingTypeCode;

    /**
     * 针布名称
     */
    private String clothingTypeName;

    /**
     * 款式类型
     */
    private String styleType;

    /**
     * 部件
     */
    private String component;
    /**
     * 精准匹配
     */
    private String eqComponent;

    /**
     * 工段
     */
    private String workshop;
    /**
     * 精准匹配
     */
    private String eqWorkshop;

    /**
     * 工段主键列表
     */
    @QueryWrapperConfig(field = "workshop", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> workShopIdList;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

    /**
     * 宽放
     */
    private BigDecimal widthSite;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 排流水时间:分析时间*0.7
     */
    private Integer drainageTime;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 工段名称
     */
    private String workshopName;

    private String neWorkshopName;

    /**
     * 精准查询工段名称
     */
    private String eqWorkshopName;

    /**
     * 工段名称列表
     */
    private List<String> workshopNameList;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 版本列表
     */
    private List<Integer> versionNumberList;

    /**
     * 货号列表
     */
    private List<String> articleNoList;

    private List<String> processIdList;

    /**
     * 款式工序分析审核状态(1-待审核,2-审核通过,3-审核失败)
     */
    private Integer processStatus;

    /**
     * 编辑状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean updateFlag;


    /**
     * 前端请求标识:标识数据具体取审核还是反审核(传1,返回需要审核的数据，传2，返回需要反审核的数据
     */
    @QueryWrapperConfig(ignore = true)
    private Integer approvedFlag;

    /**
     * 停用标志(0-启用,1-停用)
     */
    private Integer disableFlag;

    /**
     * 工段代码
     */
    private String workshopNo;

    /**
     * 工段代码为空
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean isNullWorkshopNo;

    /**
     * 工段代码
     */
    private String neWorkshopNo;


    /**
     * 异常时间(秒)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer abnormalTime;

    /**
     * 工序等级名称
     */
    @QueryWrapperConfig(ignore = true)
    private String processLevelName;

    /**
     * 通知人列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> recipentList;

    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;

    /**
     * 阶段
     */
    @QueryWrapperConfig(ignore = true)
    private Integer stage;

}
