package com.cnatii.mom.common.pdm.dto.view;


import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 缝制报工表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SeamingReportViewDto implements Serializable {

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
     * 款式id
     */
    private String modelId;

    /**
     * 款式编码
     */
    private String modelCode;


    /**
     * 款条码主键
     */
    private String modelBarcodeId;


    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 领料表id
     */
    private String pickMaterialId;

    /**
     * 报工人id
     */
    private String reportPersonId;

    /**
     * 报工人名称
     */
    private String reportPersonName;

    /**
     * 报工数量
     */
    private Integer reportNum;

    /**
     * 报工审核状态(0-待审核,1-审核通过,2-审核不通过)
     */
    private Byte reportStatus;

    /**
     * 审核数量
     */
    private Integer auditQuantity;

    /**
     * 审核人id
     */
    private String auditPersonId;


    /**
     * 审核人name
     */
    private String auditPersonName;

    /**
     * 报工备注
     */
    private String memo;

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
     * 套装标识单个(T1，T2)
     */
    private String suit;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measure;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 协助人name
     */
    private String assistUserName;

    /**
     * 工时
     */
    private BigDecimal hours;

    /**
     * 颜色名称
     */
    private String colorName;

    /**
     * 组别名称
     */
    private String groupName;

    /**
     * 员工账号
     */
    private String employeeAccount;

}
