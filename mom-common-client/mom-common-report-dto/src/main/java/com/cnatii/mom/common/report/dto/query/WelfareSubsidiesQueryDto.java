package com.cnatii.mom.common.report.dto.query;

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
 * 固定薪及非福利性补贴DTO
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WelfareSubsidiesQueryDto extends CommonQueryDto implements Serializable {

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
     * 固定薪及非福利性补贴
     */
    private String id;

    /**
     * 固定薪及非福利性补贴列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;


    /**
     * 月份
     */
    private String month;


    /**
     * 项目
     */
    private String project;


    /**
     * 金额
     */
    private BigDecimal amountOfMoney;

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
