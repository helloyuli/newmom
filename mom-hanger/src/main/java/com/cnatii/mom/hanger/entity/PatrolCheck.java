package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PatrolCheck extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 审核状态(PatrolCheckStatus)
     */
    private Integer status;
    /**
     * 审核状态
     * */
    private String statusName;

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
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;



    /**
     * 审核状态
     */
    private Integer auditStatus;
    /**
     * 审核状态
     * AnalysisArticleAudiStatus
     * */
    private String auditStatusName;
    /**
     * 审核流程配置表主键
     */
    private String auditProcessConfigId;

    /**
     * 审批完成时间
     * */
    private LocalDateTime auditTime;
}
