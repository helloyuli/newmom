package com.cnatii.mom.common.product.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式工序法分析表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式工序分析主键
     */
    private String id;

    /**
     * 款式工序分析主键
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 款式主键列表
     * */
    private List<String> modelIdList;

    /**
     * 阶段
     */
    private Integer stage;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 冻结状态(0未冻结|1已冻结)
     */
    private Boolean freezeStatus;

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
     * 宽放
     */
    private BigDecimal timeAllowance;

    /**
     * 订单系数
     */
    private BigDecimal orderCoefficient;

    /**
     * 秒标准工价
     * */
    private BigDecimal secondStandPrice;

    /**
     * @Description: 工序分析工段主键列表
     * @Author: sxm
     * @Date: 2024/3/22 14:59
     */
    private List<String> analysisWorkshopIdList;


    /**
     * 是否存在人机的状态
     * */
    private Integer existRankFlag;

    /**
     * 是否存在派工的状态(0-否,1-是,2-部分同步)
     */
    private Integer existDispatchFlag;


    /**
     * 工价创建货号状态表主键
     */
    private String articleStatusId;

    /**
     * 是否为定时任务的状态
     * */
    private Boolean jobFlag;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 货号列表
     */
    private List<String> articleNoList;

    /**
     * 预估工价
     * */
    private BigDecimal estimateWages;

    /**
     * 套装标识单个(T1,T2)
     * */
    private String suit;

    /**
     * 数量统计（冗余字段用于修改工序分析状态标识）
     */
    private Integer allocationNum;


    /**
     * 修改状态字段（0-人机|1-派工）
     */
    private Integer statusFlag;

    /**
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 生产货号列表
     */
    private List<String> produceArticleNoList;
}
