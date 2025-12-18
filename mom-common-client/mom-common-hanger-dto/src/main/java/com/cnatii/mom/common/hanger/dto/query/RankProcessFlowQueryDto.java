package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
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
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankProcessFlowQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    private List<String> modelIdList;

    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 货号
     */
    private String articleNo;
    private List<String> articleNoList;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 部件主键
     */
    private String componentId;
    /**
     * 精准匹配
     */
    private String eqComponentId;

    /**
     * 部件代码
     */
    private String componentCode;
    /**
     * 精准匹配
     */
    private String eqComponentCode;

    /**
     * 部件名称
     */
    private String componentName;
    /**
     * 精准匹配
     */
    private String eqComponentName;

    /**
     * 工序主键
     */
    private String processId;
    /**
     * 工序主键
     */
    private List<String> processIdList;
    private List<String> processCodeList;
    /**
     * 精准匹配
     */
    private String eqProcessId;

    /**
     * 工序code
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
     * 标准工时
     */
    private Integer standTime;

    /**
     * 设备主键
     */
    private String workshopId;
    /**
     * 精准匹配
     */
    private String eqWorkshopId;

    /**
     * 设备名称
     */
    private String workshopName;
    /**
     * 精准匹配
     */
    private String eqWorkshopName;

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
     * 精准匹配
     */
    private String eqNextComponentProcessId;

    /**
     * 下道工序主键
     */
    private String nextProcessId;
    /**
     * 精准匹配
     */
    private String eqNextProcessId;

    /**
     * 上道工序所属部件主键以及工序主键(部件主键-工序主键,部件主键-工序主键)
     */
    private String beforeProcessIdStr;
    /**
     * 精准匹配
     */
    private String eqBeforeProcessIdStr;

    /**
     * 人机排位主键
     */
    private String rankId;
    /**
     * 人机排位主键
     */
    private List<String> rankIdList;
    /**
     * 精准匹配
     */
    private String eqRankId;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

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

    /**
     * 回流标志(0-不回流,1-回流)
     * */
    private Integer reflowFlag;

    /**
     * 禁用启用标志(0-启用,1-禁用)
     * */
    private Integer disableFlag;

    /**
     * 产线主键
     * */
    private String lineId;
    /**
     * 部门班组主键
     */
    private String deptId;


    /**
     * 包工人的主键
     */
    private String userId;


    /**
     * 瓶颈工序标志
     */
    private Integer importantProcessFlag;



}
