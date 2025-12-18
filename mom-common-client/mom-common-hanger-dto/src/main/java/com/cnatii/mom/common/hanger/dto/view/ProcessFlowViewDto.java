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
import java.util.List;

/**
 * <p>
 * 款式信息-款式工序流DTO
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProcessFlowViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 部件主键
     */
    private String componentId;

    /**
     * 部件代码
     */
    private String componentCode;

    /**
     * 部件名称
     */
    private String componentName;

    /**
     * 工序主键
     * */
    private String processId;

    /**
     * 工序编码
     */
    private String processCode;

    /**
     * 工序名称
     * */
    private String processName;

    /**
     * 标准工时
     * */
    private Integer standTime;

    /**
     * 设备主键
     * */
    private String workshopId;

    /**
     * 设备名称
     * */
    private String workshopName;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 产线类型
     */
    private Integer lineType;

    /**
     * 下道工序所属部件
     */
    private String nextComponentProcessId;

    /**
     * 下道工序主键
     */
    private String nextProcessId;

    /**
     * 下道工序名称，含部件
     * */
    private String nextProcessName;

    /**
     * 上道工序名称，含部件
     * */
    private List<String> beforeProcessNameList;

    /**
     * 上道工序所属部件主键以及工序主键(部件主键-工序主键,部件主键-工序主键)
     */
    private String beforeProcessIdStr;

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
     * 货号
     * */
    private String articleNo;
}
