package com.cnatii.mom.common.hanger.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 人机排位工序流DTO
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankProcessFlowAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 主键
     * */
    private String id;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 回流标志(0-不回流,1-回流)
     * */
    private Integer reflowFlag;

    /**
     * 货号
     */
    private String articleNo;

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
     */
    private String processId;

    /**
     * 工序code
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 标准工时
     */
    private Integer standTime;

    /**
     * 排单时间
     * */
    private Integer leadTime;

    /**
     * 设备主键
     */
    private String workshopId;

    /**
     * 设备名称
     */
    private String workshopName;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 产线类型
     */
    private Byte lineType;

    /**
     * 下道工序所属部件
     */
    private String nextComponentProcessId;

    /**
     * 下道工序主键
     */
    private String nextProcessId;

    /**
     * 上道工序所属部件主键以及工序主键(部件主键-工序主键,部件主键-工序主键)
     */
    private String beforeProcessIdStr;

    /**
     * 人机排位主键
     */
    private String rankId;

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
     * 工序主键列表
     * */
    private List<String> processIdList;

    /**
     * 是否停用标志(1-启用,0-停用)
     * */
    private Integer disableFlag;

    /**
     * 是否为关键工序(0-否,1-是)
     * */
    private Integer importantProcessFlag;
}
