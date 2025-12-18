package com.cnatii.mom.common.product.dto.modify;

import com.cnatii.mom.common.product.dto.add.PatchTypesAddDto;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 补片管理表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PatchManageModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填  充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 补片管理id
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 班组id
     */
    private String lineId;

    /**
     * 申请人
     */
    private String applicant;

    /**
     * 补片日期
     */
    private LocalDate patchDate;

    /**
     * 工序id
     */
    private String modelAnalysisProcessId;

    /**
     * 补片类型有序拼接数值字段(1,2,3)
     */
    private String patchTypeValues;

    /**
     * 补片类型有序拼接code字段(1,2,3)
     */
    private String patchTypeCodes;

    /**
     * 备注
     */
    private String remark;

    /**
     * 排序
     */
    private Integer sort;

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

    /**
     * 补片类型集合
     */
    private List<PatchTypesAddDto> patchTypePostVoList;

}
