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
 * 品牌完成情况总览DTO
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RuleBrandCompleteMonitorQueryDto extends CommonQueryDto implements Serializable {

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
     * 工厂数据看板规则id
     */
    private String ruleFactoryDataKanbanId;


    /**
     * 品牌id
     */
    private String brandId;


    /**
     * 品牌name
     */
    private String brandName;

    /**
     * 汇总类型(0-材料配套  1-裁剪完成  2-车缝完成)
     */
    private Integer summaryCompleteType;

    /**
     * 汇总时间类型 1-季度 2-年度
     */
    private Integer summaryDateType;

    /**
     * 工厂类型 1-老厂 2-新厂
     */
    private Integer factoryType;

    /**
     * 展示类型 0-真实数据  1-添加前置数量  2-固定数量
     */
    private Integer type;

    /**
     * 自定义数量
     */
    private Integer customNumber;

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
