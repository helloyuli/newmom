package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
public class ProcessFlowQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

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
    private String  eqTenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
    * 精准匹配
    */
    private String  eqModelCode;

    /**
     * 部件主键
     */
    private String componentId;
    /**
    * 精准匹配
    */
    private String  eqComponentId;

    /**
     * 部件代码
     */
    private String componentCode;
    /**
    * 精准匹配
    */
    private String  eqComponentCode;

    /**
     * 部件名称
     */
    private String componentName;
    /**
    * 精准匹配
    */
    private String  eqComponentName;

    /**
    * 精准匹配
    */
    private String  eqProcessId;

    /**
    * 精准匹配
    */
    private String  eqProcessName;

    /**
    * 精准匹配
    */
    private String  eqWorkshopId;

    /**
    * 精准匹配
    */
    private String  eqWorkshopName;


    /**
     * 工序主键
     * */
    private String processId;

    /**
     * 工序主键列表
     * */
    private List<String> processIdList;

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
    * 精准匹配
    */
    private String  eqNextComponentProcessId;

    /**
     * 下道工序主键
     */
    private String nextProcessId;
    /**
    * 精准匹配
    */
    private String  eqNextProcessId;

    /**
     * 上道工序所属部件主键以及工序主键(部件主键-工序主键,部件主键-工序主键)
     */
    private String beforeProcessIdStr;
    /**
    * 精准匹配
    */
    private String  eqBeforeProcessIdStr;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;
    /**
     * 创建时间(排序用)
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 人机排位主键
     * */
    private String rankId;

    /**
     * 货号
     * */
    private String articleNo;
}
