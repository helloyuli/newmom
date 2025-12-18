package com.cnatii.mom.common.hanger.dto.view;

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
 * 派工主表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DispatchViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 部门主键
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款式分类主键
     */
    private String styleClassifyId;

    /**
     * 款式分类名称
     */
    private String styleClassifyName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 状态(0-未派工,1-已派工,2-已完成)
     */
    private Integer status;

    /**
     * 状态名称
     * */
    private String statusName;

    /**
     * btns状态
     */
    private Integer btnsStatus;

    /**
     * 开始生产日期
     */
    private LocalDateTime productStartDate;

    /**
     * 结束生产日期
     */
    private LocalDateTime productEndDate;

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
     * 品牌主键
     * */
    private String brandId;

    /**
     * 品牌名称
     * */
    private String brandName;

    /**
     * 季度编码
     * */
    private String quarterCode;

    /**
     * 季度名称
     * */
    private String quarterName;

    /**
     * 查询参数(款号，品名，货号)
     * */
    private String selectParam;

    /**
     * 工序列表
     */
    private List<RankProcessFlowViewDto> processList;

    /**
     * 今日累计报工数量
     */
    private Integer todayReportNum;

    /**
     * 当前款累计报工数量
     */
    private Integer modelReportNum;

    /**
     * 最后一次报工时间
     */
    private LocalDateTime lastReportTime;

    /**
     * 关键报工工序
     */
    private RankProcessFlowViewDto reportProcess;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 阶段
     * */
    private String stageName;

    /**
     * 尺码
     * */
    private String measure;

    /**
     * 顺序号
     * */
    private Integer nextId;

    /**
     * 菲票数量
     * */
    private Integer printNum;

    /**
     * 已报数量
     * */
    private Integer alreadyReportNum;

    /**
     * 菲票主键
     * */
    private String instructFormPrintId;

    /**
     * 质检今日报工数
     * */
    private Integer checkTodayReportNum;

    /**
     * 质检返工数
     * */
    private Integer reworkNum;

    /**
     * 报工人主键
     */
    private String dispatchUserId;


    /**
     * 报工人名称
     */
    private String dispatchUserName;
}
