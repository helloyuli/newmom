package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 模板管理出借记录表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelTemplateLendViewDto implements Serializable {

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
     * 款式模板主键
     */
    private String templateId;

    /**
     * 出借日期
     */
    private LocalDateTime lendDate;

    /**
     * 出借人
     */
    private String lendPerson;

    /**
     * 出借/归还人名称
     */
    private String lendPersonName;

    /**
     * 出借类型(0-出借,1-归还)
     */
    private Integer lendType;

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
     * 领用详情列表
     * */
    private List<ModelTemplateLendDetailViewDto> lendDetailList;

    /**
     * 领用/归还数量合计
     */
    private Long lendCount;
}
