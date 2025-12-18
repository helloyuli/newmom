package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 补裁计划明细表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RestockPlanDetailQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 补裁计划明细主键
     */
    private String id;

    /**
     * 补裁计划明细主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 裁剪计划主键
     */
    private String cropPlanId;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 班组主键
     */
    private String deptId;

    /**
     * 班组名称
     */
    private String deptName;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 布种
     */
    private String partCode;


    /**
     * 顺序号
     */
    private Integer sortNumber;

    /**
     * 编号
     */
    private String code;

    /**
     * 是否新增辅料(0否|是)
     */
    private Boolean isAddAccessory;

    /**
     * 责任人主键
     */
    private String responsiblePersonId;

    /**
     * 责任人名称
     */
    private String responsiblePersonName;

    /**
     * 备注
     */
    private String remark;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
