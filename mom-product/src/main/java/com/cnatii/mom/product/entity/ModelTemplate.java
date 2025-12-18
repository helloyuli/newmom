package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 模板管理主表
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelTemplate extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 申请单号
     */
    private String applyNo;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类名称
     */
    private String styleClassifyName;


    /**
     * 季度代码
     */
    private String quarterCode;


    /**
     * 季度名称
     */
    private String quarterName;

    /**
     * 阶段代码
     */
    private String stageCode;

    /**
     * 阶段名称
     */
    private String stageName;


    /**
     * 申请类型(0-大货申请,1-研发申请,2-补充申请,3-产前申请,4-销样申请)
     */
    private Integer applyType;


    /**
     * 数据类型(0-待设计,1-待制版,2-待领用,3-已完成,4-已回收)
     */
    private Integer dataStatus;


    /**
     * 申请日期
     */
    private LocalDate applyDate;


    /**
     * 计划完成日期
     */
    private LocalDate planFinishDate;


    /**
     * 实际完成日期
     */
    private LocalDate realFinishDate;


    /**
     * 设计日期
     */
    private LocalDate designDate;


    /**
     * 制版日期
     */
    private LocalDate patternMakeDate;


    /**
     * 领用日期
     */
    private LocalDate receiveDate;


    /**
     * 工艺师主键
     */
    private String craftsmanId;


    /**
     * 工艺师名称
     */
    private String craftsmanName;


    /**
     * 设计师主键
     */
    private String designerId;


    /**
     * 设计师名称
     */
    private String designerName;


    /**
     * 制版师主键
     */
    private String patternMakerId;


    /**
     * 制版师名称
     */
    private String patternMakerName;


    /**
     * 通知人主键
     */
    private String noticeId;


    /**
     * 通知人名称
     */
    private String noticeName;

    /**
     * 款号品名组合字段
     */
    private String searchCriteria;


    /**
     * 流水号
     */
    private  Integer serialNumber;

    /**
     * 查看感叹号标识
     */
    private Integer viewMark;

    /**
     * 审核流程类型
     */
    private String auditProcessType;

    /**
     * 审核提交标识(0-未提交 1-已提交)
     */
    private Integer auditSubmitFlag;

    /**
     * 审核状态(0-待审核 1-审核中 2-审核通过 3-审核驳回)
     */
    private Integer auditStatus;

    /**
     * 审核流程配置节点ID
     */
    private String auditProcessNode;

    /**
     * 当前审核人ID
     */
    private String auditPerson;

    /**
     * 当前审核人名称
     */
    private String auditPersonName;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

    /**
     * 审核意见
     */
    private String auditMemo;

    /**
     * 确认人ID(提交审核的人)
     */
    private String confirmPerson;

    /**
     * 确认人名称
     */
    private String confirmPersonName;

    /**
     * 确认时间
     */
    private LocalDateTime confirmTime;

    /**
     * 逻辑删除字段
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 设计人与制版人组合字段
     * */
    private String designPatternMakerId;


    /**
     * 品牌主键
     * */
    private String brandId;

    /**
     * 品牌名称
     * */
    private String brandName;
}
