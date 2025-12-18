package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 车缝质检
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class QualityCheck extends TenantEntity implements Serializable {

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
     * 国家
     */
    private String country;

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
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;



    /**
     * 状态
     */
    private Integer status;
    /**
     * 状态
     * */
    private String statusName;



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
