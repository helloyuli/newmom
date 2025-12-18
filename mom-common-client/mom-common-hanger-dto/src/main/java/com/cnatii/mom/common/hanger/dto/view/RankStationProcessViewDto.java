package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 秩站过程视图dto
 * <p>
 * 人机排位站位工序表DTO
 * </p>
 *
 * @author WangY
 * @date 2023/11/26
 * @since 2023-11-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankStationProcessViewDto implements Serializable {


    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 人机排位站位表
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 人机排位主表主键
     */
    private String rankId;

    /**
     * 人机排位站位表主键
     */
    private String rankStationId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 产线类型
     */
    private Integer lineType;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 标准工时
     */
    private Integer standTime;


    /**
     * 排单时间(秒)
     * */
    private Integer leadTime;

    /**
     * 状态
     */
    private Integer status;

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
     * 下一道工序主键
     * */
    private String nextProcessId;

    /**
     * 上一个工序的主键
     * */
    private String beforeProcessId;

    /**
     * 站位代码
     * */
    private String stationCode;

    /**
     * 站位名称
     * */
    private String stationName;

    /**
     * 站位操作员名称
     * */
    private String stationUserName;


    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 上一道工序代码
     */
    private String beforeProcessCode;

    /**
     * 下一道工序代码
     */
    private String nextProcessCode;

    /**
     * 回流标志(0-不回流,1-回流)
     * */
    private Integer reflowFlag;

    /**
     * 回流标志名称
     * */
    private String reflowFlagName;
}
