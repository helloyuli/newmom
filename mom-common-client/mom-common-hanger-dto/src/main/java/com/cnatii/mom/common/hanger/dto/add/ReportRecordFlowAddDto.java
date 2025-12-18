package com.cnatii.mom.common.hanger.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 线外单件流报工表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportRecordFlowAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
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
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 工段主键
     */
    private String workshopId;

    /**
     * 工段编码
     */
    private String workshopCode;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序编码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 报工部门主键
     */
    private String reportDeptId;

    /**
     * 报工部门名称
     */
    private String reportDeptName;

    /**
     * 报工人主键
     */
    private String reportPersonId;

    /**
     * 报工人工号
     */
    private String reportPersonWorkNo;

    /**
     * 报工人名称
     */
    private String reportPersonName;

    /**
     * 报工数量
     */
    private Integer reportNum;

    /**
     * 报工日期
     */
    private LocalDate reportDate;

    /**
     * 报工时间
     */
    private LocalDateTime reportTime;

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


    private String dispatchId;

    /**
     * 尺码
     * */
    private String measure;

    /**
     * 检验类型(1-组检,2-总检)
     * */
    private Integer checkType;

    /**
     * 组检总数
     * */
    private Integer groupCount;

    /**
     * 总检已报数
     * */
    private Integer totalCheckCount;

    /**
     * 剩余可报数
     * */
    private Integer remainingCount;

    /**
     * 报工尺码明细
     */
    private List<SizeCount> sizeCounts;

    /**
     * 单个尺码报工数量
     */
    @Data
    public static class SizeCount {
        private String size;
        /**
         * 总检报工数量
         */
        private Integer totalCheckCount;
        /**
         * 剩余报工数量
         */
        private Integer remainingCount;
    }

    /**
     * 可报工数量
     */
    private Integer allowReportNum;


}
