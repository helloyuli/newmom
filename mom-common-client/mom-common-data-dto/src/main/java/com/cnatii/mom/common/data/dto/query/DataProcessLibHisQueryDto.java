package com.cnatii.mom.common.data.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 工序库历史表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataProcessLibHisQueryDto implements Serializable {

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
     * 工序库历史表主键
     */
    private String id;

    /**
     * 工序库历史表主键列表
     */
    private List<String> idList;

    /**
     * 工序库主键
     */
    private String processId;
    /**
     * 精准匹配
     */
    private String eqProcessId;

    /**
     * 工序版本
     */
    private Integer version;

    /**
     * 工序代码
     */
    private String processCode;
    /**
     * 精准匹配
     */
    private String eqProcessCode;

    /**
     * 工序名称
     */
    private String processName;
    /**
     * 精准匹配
     */
    private String eqProcessName;

    /**
     * 机种
     */
    private String machineType;
    /**
     * 精准匹配
     */
    private String eqMachineType;

    /**
     * 工段
     */
    private String workshop;
    /**
     * 宽放
     */
    private BigDecimal widthSite;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;
    /**
     * 款式类型
     */
    private String styleType;

    /**
     * 部件
     */
    private String component;

}
