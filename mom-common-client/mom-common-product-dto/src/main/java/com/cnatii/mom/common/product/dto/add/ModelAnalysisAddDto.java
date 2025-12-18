package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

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
public class ModelAnalysisAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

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
     * 款式工序主键
     * */
    private String analysisId;

    /**
     * 货号
     * */
    private String articleNo;

    /**
     * 部件
     * */
    private String component;

    /**
     * 工段
     * */
    private String workshop;

    /**
     * 工序列表（仅需要传工序名称，工序代码，顺序号）
     * */
    private List<ModelAnalysisProcessAddDto> processList;

    /**
     * 拷贝参数
     * */
    private String param;

    /**
     * 工序主键列表
     * */
    private List<String> processIdList;

    /**
     * 是否存在人机的状态
     * */
    private Integer existRankFlag;

    /**
     * 是否存在派工的状态(0-否,1-是,2-部分同步)
     */
    private Integer existDispatchFlag;

    /**
     * 预估工价
     * */
    private BigDecimal estimateWages;

    /**
     * 套装标识单个(T1,T2)
     * */
    private String suit;

    /**
     * 请求来源 0-车缝工价创建 1-配套工价创建
     */
    private Integer source;

    /**
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 默认工序代码列表
     */
    private List<String> defaultProcessCodeList;
}
