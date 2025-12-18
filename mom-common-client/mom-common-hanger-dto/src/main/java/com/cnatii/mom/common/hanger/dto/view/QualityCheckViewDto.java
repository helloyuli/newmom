package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class QualityCheckViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 单号
     */
    private String billNo;

    /**
     * 车间
     */
    private String workShopId;

    /**
     * 车间
     */
    private String workShopName;

    /**
     * 部门
     */
    private String deptId;

    /**
     * 部门
     */
    private String deptName;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 国家
     */
    private String country;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 质检阶段
     */
    private Integer checkStage;

    /**
     * 审核状态(默认0:未审核|1:待审核|99:已审核)
     */
    private Integer status;

    /**
     * 检验数
     */
    private Integer checkNumber;

    /**
     * 合格数
     */
    private Integer passNumber;

    /**
     * 不良数
     */
    private Integer badNumber;

    /**
     * 合格率
     */
    private BigDecimal passRate;

    /**
     * 备注
     */
    private String remark;


    /**
     * 审核状态
     * AnalysisArticleAudiStatus
     * */
    private String statusName;
    /**
     * 审核流程配置表主键
     */
    private String auditProcessConfigId;

    /**
     * 审批完成时间
     * */
    private LocalDateTime auditTime;

}
