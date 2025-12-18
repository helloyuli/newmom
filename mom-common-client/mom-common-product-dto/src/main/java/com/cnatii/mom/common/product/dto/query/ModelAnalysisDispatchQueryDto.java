package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 工序派工货号表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisDispatchQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 工序分析主键
     */
    private String analysisId;

    /**
     * 工序分析主键集合
     */
    private List<String> analysisIdList;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String modelCode;


    /**
     * 品牌主键
     */
    private String brandId;
    private List<String> brandIdList;


    /**
     * 品牌名称
     */
    private String brandName;


    /**
     * 季度编码
     */
    private String quarterCode;
    private List<String> quarterCodeList;


    /**
     * 季度名称
     */
    private String quarterName;


    /**
     * 阶段编码
     */
    private String stageCode;
    private List<String> stageCodeList;


    /**
     * 阶段名称
     */
    private String stageName;


    /**
     * 款式分类主键
     */
    private String styleClassifyId;


    /**
     * 款式分类名称
     */
    @QueryWrapperConfig(field = "style_classify_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String styleClassifyName;


    /**
     * 货号
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String articleNo;

    /**
     * 货号
     */
    private List<String> articleNoList;


    /**
     * 颜色
     */
    private String color;


    /**
     * 状态(0-未派工,1-已派工,2-已完成)
     */
    private Integer status;
    private List<Integer> statusList;

    /**
     * 派工类型(0:配套|1:车缝)
     */
    private Boolean dispatchType;

    /**
     * 部门主键
     */
    private String deptId;


    /**
     * 部门名称
     */
    private String deptName;


    /**
     * 开始生产日期
     */
    private LocalDateTime productStartDate;

    /**
     * 结束生产日期
     */
    private LocalDateTime productEndDate;

    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


    /**
     * 修改人
     */
    private String updater;


    /**
     * 修改人名称
     */
    private String updateName;


    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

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
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 工段id
     */
    private String workshopId;

    /**
     * 工段编码
     */
    private String workshopCode;


    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 部件
     */
    private String component;

    /**
     * 部件名称
     * */
    private String componentName;
}
