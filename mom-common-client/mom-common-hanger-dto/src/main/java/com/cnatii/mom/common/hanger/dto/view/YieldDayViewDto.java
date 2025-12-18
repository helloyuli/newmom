package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 日产量汇总表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldDayViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂日产量汇总主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 员工ID
     */
    private String userId;

    /**
     * 员工考勤号
     */
    private String userPresentNum;

    /**
     * 工号
     */
    private String workNo;


    /**
     * 员工姓名
     */
    private String userName;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 部门班组主键
     */
    private String deptId;

    /**
     * 部门班组名称
     */
    private String deptName;

    /**
     * 站位ID
     */
    private String stationId;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 站位名称
     */
    private String stationName;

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
     * 尺码
     */
    private String measures;

    /**
     * 款式部位主键
     */
    private String modelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 工序编码
     */
    private String processLibCode;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 当日产量
     */
    private Integer dayNum;

    /**
     * 当日产量汇总日期年月日
     */
    private LocalDate dayDate;

    /**
     * 人机排位ID
     */
    private String rankId;

    /**
     * 人机对应产线ID
     */
    private String rankLineId;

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
     * 工序序号
     */
    private int sort;

//    /**
//     * 同步标识(0-未同步 1-已同步)
//     */
//    private Boolean summaryStatus;

    /**
     * 组件产量
     * */
    private Integer dayNumGroupCheck;

    /**
     * 最早的上线时间
     * */
    private LocalDate minDayDate;

    /**
     * 最大的上线时间
     * */
    private LocalDate maxDayDate;

    /**
     * 车缝数量
     * */
    private Long cropNum;

    /**
     * 大烫数量
     * */
    private Long ironNum;


    /**
     * 月产出
     */
    private Long monthProduct;

    /**
     * 月投入
     */
    private Long monthPush;


    /**
     * 产线产出
     */
    private Integer lineProduct;


    /**
     * 产线投入
     */
    private Integer linePush;
}
