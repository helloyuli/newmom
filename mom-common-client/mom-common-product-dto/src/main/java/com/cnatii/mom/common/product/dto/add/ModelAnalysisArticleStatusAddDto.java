package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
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
public class ModelAnalysisArticleStatusAddDto implements Serializable {

    @Serial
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


    private LocalDateTime createTime;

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
     * 工价创建状态表主键
     * */
    private List<String> articleStatusIdList;

    /**
     * 工价创建状态表主键
     * */
    private String articleStatusId;

    /**
     * 审核结果,枚举:AuditEnum
     * */
    private Integer auditResult;

    /**
     * 返回设置,枚举:BackConfEnum
     * */
    private Integer backConf;

    /**
     * 审批人
     * */
    private List<String> auditPersonIdList;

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
     * 确认人
     * */
    private List<String> confirmPersonIdList;

    /**
     * 审核提交状态(0-未提交,1-已提交)
     * */
    private Integer auditSubmitFlag;

    /**
     * 审核流程配置表主键
     */
    private String auditProcessConfigId;

    /**
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 生产货号
     */
    private String produceArticleNo;
}
