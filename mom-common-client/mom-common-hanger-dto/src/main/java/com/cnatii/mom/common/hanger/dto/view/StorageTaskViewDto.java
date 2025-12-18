package com.cnatii.mom.common.hanger.dto.view;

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
 * 存储杆呼叫任务主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StorageTaskViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 国家
     */
    private String countryName;

    /**
     * 国家编号
     */
    private String countryCode;

    /**
     * 款式
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String singleFlowMeasures;

    /**
     * 颜色
     */
    private String color;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 组别
     */
    private String lineName;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 站位名称
     */
    private String stationName;

    /**
     * 衣架数量
     */
    private Integer carrierSum;

    /**
     * 是否烘干
     */
    private String dryerStatus;

    /**
     * 任务存储杆id集合
     */
    private String ruleStoreIds;

    /**
     * 任务烘干机id集合
     */
    private String ruleDryerIds;

    /**
     * 任务包装站id集合
     */
    private String rulePackgIds;

    /**
     * 任务包装数
     */
    private Integer packgNum;

    /**
     * 选择员工名称
     */
    private String checkUserName;


    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}
