package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 产前样技术DTO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PreProductionSampleQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 产前任务主键
     */
    private String preJobId;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键集合
     */
    private List<String> modelIdList;

    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;

    /**
     * 款号-模糊匹配
     */
    @QueryWrapperConfig(ignore = true)
    private String likeModelCode;

    /**
     * 品类主键
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyId;

    /**
     * 基础数据品牌-主键
     */
    @QueryWrapperConfig(ignore = true)
    private String brandId;

    /**
     * 季度-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 任务状态(0:待分配|1:已分配|2:已完成)
     */
    private Integer taskStatus;

    /**
     * 节点(0:制版|1:唛架)
     */
    private Integer tsakNode;

    /**
     * 分配人(员工id,员工id)
     */
    private String assigneePeoples;

    /**
     * 分配人(员工id,员工id)
     */
    @QueryWrapperConfig(field = "assignee_peoples", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeAssigneePeoples;


    /**
     * 完成人
     */
    private String completePeople;


    /**
     * 完成时间
     */
    private LocalDateTime completeTime;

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
