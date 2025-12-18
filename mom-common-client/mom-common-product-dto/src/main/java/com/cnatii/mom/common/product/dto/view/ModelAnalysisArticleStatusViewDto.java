package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工价创建货号状态表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisArticleStatusViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 工价上传状态
     */
    private Integer status;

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
     * 工价
     * */
    private BigDecimal wages;


    /**
     * 审核状态(0-待审核,1-审核中,2-已审核,3-已驳回)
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
     * 款号
     * */
    private String modelCode;

    /**
     * 工序列表
     * */
    private List<ModelAnalysisProcessViewDto> processList;

    /**
     * 审核流程配置表主键
     */
    private String auditProcessConfigId;

    /**
     * 生产货号
     */
    private String produceArticleNo;
}
