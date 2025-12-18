package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 工价创建货号状态表
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelAnalysisArticleStatus extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 工序分析主键
     */
    private String analysisId;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 生产货号
     */
    private String produceArticleNo;

    /**
     * 工价上传状态
     * AnalysisArticleStatus
     */
    private Integer status;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 产线名称
     */
    private String lineId;

    /**
     * 生产人数
     */
    private Integer produceNumber;

    /**
     * 接单工费
     */
    private BigDecimal laborCosts;

    /**
     * 裁剪工价
     */
    private BigDecimal croppingWages;

    /**
     * 后道工价
     */
    private BigDecimal backEndWages;


    /**
     * 审核状态(0-待审核,1-审核中,2-已审核,3-已驳回)
     * AnalysisArticleAudiStatus
     * */
    private Integer auditStatus;

    /**
     * 审批人
     * */
    private String auditPerson;

    /**
     * 审批人名称
     * */
    private String auditPersonName;

    /**
     * 审批完成时间
     * */
    private LocalDateTime auditTime;

    /**
     * 确认人
     * */
    private String confirmPerson;

    /**
     * 确认人名称
     * */
    private String confirmPersonName;

    /**
     * 确认完成时间
     * */
    private LocalDateTime confirmTime;

    /**
     * 同步状态(0-未同步,1-已同步)
     * */
    private Integer syncFlag;

    /**
     * 审批路径
     */
    private String passAuditPath;

    /**
     * 确认备注
     * */
    private String confirmMemo;

    /**
     * 审核备注
     * */
    private String auditMemo;

    /**
     * 审核提交状态(0-未提交,1-已提交)
     * */
    private Integer auditSubmitFlag;


    /**
     * 工序编排新增工序自动同步(0-无新增,1-有新增)
     */
    private Boolean processArrangeStatus;

    /**
     * 审核流程配置表主键
     */
    private String auditProcessConfigId;

    /**
     * 版本号
     */
    private Integer versionNumber;

}
