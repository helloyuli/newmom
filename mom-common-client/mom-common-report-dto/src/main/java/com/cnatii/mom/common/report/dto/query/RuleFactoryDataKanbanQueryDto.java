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
 * 工厂数据看板规则DTO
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
public class RuleFactoryDataKanbanQueryDto extends CommonQueryDto implements Serializable {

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
     * 规则名称
     */
    private String name;


    /**
     * 规则code
     */
    private String code;


    /**
     * 区域类型(1-本年度数据 2-季度数据  3-数据监控 4-今日概览)
     */
    private Integer regionType;

    /**
     * 展示类型 0-真实数据  1-添加前置数量  2-固定数量
     */
    private Integer showType;

    /**
     * 显示使用状态(0:未启用|默认1:已启用)
     */
    private Boolean showStatus;

    /**
     * 展示类型配置,使用 , 拼接(0,1,2),同展示类型
     */
    private String typeConfigure;


    /**
     * 自定义数量
     */
    private BigDecimal customNumber;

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
