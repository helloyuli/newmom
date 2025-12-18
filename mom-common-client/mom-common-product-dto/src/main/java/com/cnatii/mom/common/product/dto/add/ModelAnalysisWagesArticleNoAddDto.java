package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 工序工价提交货号记录表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisWagesArticleNoAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 工序分析主键
     */
    private String analysisId;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 工段
     */
    private String workshop;

    /**
     * 工段代码
     */
    private String workshopNo;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 工段类型 1-线内报工  2-线外报工
     */
    private Boolean workshopType;

    /**
     * 是否拆分(默认0:否 1:是)
     */
    private Boolean splitArticleNoStatus;

    /**
     * 推送类型(1-正常 2-正常拆分货号 3-套装正常 4-套装拆分)
     */
    private Integer pushType;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 生产货号
     */
    private String produceArticleNo;
    /**
     * 部门代码
     */
    private String wageDeptNo;

    /**
     * 工序类别代码
     */
    private String wageRouteType;

    /**
     * 工序类别名称
     */
    private String wageRouteTypeNm;
    /**
     * 部门名称
     */
    private String wageDeptNm;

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

}
