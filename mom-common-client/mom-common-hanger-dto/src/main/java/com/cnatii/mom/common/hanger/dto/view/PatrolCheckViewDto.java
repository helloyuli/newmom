package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PatrolCheckViewDto implements Serializable {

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
     * 款号
     */
    private String modelCode;
    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 审核状态(默认0:未审核|1:待审核|2:已审核|已同步:99)
     */
    private Integer status;

    /**
     * 检验数
     */
    private Integer checkNumber;

    /**
     * 不良数
     */
    private Integer badNumber;

    /**
     * 备注
     */
    private String remark;

    /**
     * 耗时（分钟数）
     */
    private Integer timeConsuming;

    /**
     * 工艺核对
     */
    private String processVerification;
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
