package com.cnatii.mom.common.pdm.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 样衣借出表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SampleClothingLoanModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 库位主键
     */
    private String localId;

    /**
     * 库位代码
     */
    private String localCode;

    /**
     * 样衣编号
     */
    private String sampleNo;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 归还时间
     */
    private LocalDate returnTime;

    /**
     * 借出人id
     */
    private String loanPersonId;

    /**
     * 借出人姓名
     */
    private String loanPersonName;

    /**
     * 借出状态 0-借入 1-归还 2-借出
     */
    private Integer loanStatus;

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
