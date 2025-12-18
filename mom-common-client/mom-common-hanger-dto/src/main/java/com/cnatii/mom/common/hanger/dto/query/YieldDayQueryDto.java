package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
public class YieldDayQueryDto extends CommonQueryDto implements Serializable {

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
     * 吊挂日产量汇总主键
     */
    private String id;

    /**
     * 吊挂日产量汇总主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 员工ID
     */
    private String userId;

    /**
     * 员工ID
     */
    private List<String> userIdList;

    /**
     * 员工考勤号
     */
    private String userPresentNum;
    /**
     * 精准匹配
     */
    private String eqUserPresentNum;
    /**
     * 员工姓名
     */
    private String userName;
    /**
     * 工号
     */
    private String eqWorkNo;
    /**
     * 精准匹配
     */
    private String eqUserName;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线ID
     */
    private List<String> lineIdList;

    /**
     * 产线编号
     */
    private String lineCode;
    /**
     * 精准匹配
     */
    private String eqLineCode;

    /**
     * 产线名称
     */
    private String lineName;
    /**
     * 精准匹配
     */
    private String eqLineName;

    /**
     * 站位ID
     */
    private String stationId;

    /**
     * 站位编号
     */
    private String stationCode;
    /**
     * 精准匹配
     */
    private String eqStationCode;

    /**
     * 站位名称
     */
    private String stationName;
    /**
     * 精准匹配
     */
    private String eqStationName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键
     */
    private List<String> modelIdList;


    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 款号列表
     * */
    private List<String> modelCodeList;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号
     */
    private List<String> articleNoList;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;
    /**
     * 尺码
     */
    private List<String> measuresList;

    /**
     * 款式部位主键
     */
    private String modelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;
    /**
     * 精准匹配
     */
    private String eqModelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;
    /**
     * 精准匹配
     */
    private String eqModelPartName;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 工序编码
     */
    private String processLibCode;
    /**
     * 精准匹配
     */
    private String eqProcessLibCode;
    /**
     * 工序编码 集合
     */
    private List<String> processLibCodeList;

    /**
     * 工序编码 集合
     */
    private List<String> neProcessLibCodeList;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 工序名
     */
    private List<String> processLibNameList;

    /**
     * 精准匹配
     */
    private String eqProcessLibName;

    /**
     * 当日产量
     */
    private Integer dayNum;

    /**
     * 当日产量汇总日期年月日
     */
    private LocalDate dayDate;

    /**
     * 当日产量汇总日期年月日
     */
    private List<LocalDate> dayDateList;

    /**
     * 不等于的当日产量汇总日期年月日
     */
    private LocalDate neDayDate;

    /**
     * 人机排位ID
     */
    private String rankId;

    /**
     * 人机对应产线ID
     */
    private String rankLineId;

    /**
     * 人机对应产线ID列表
     * */
    private List<String> rankLineIdList;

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
     * 汇总当日时间组
     */
    private List<String> dayDates;

    /**
     * 产量汇总时间始
     */
    private LocalDate startDayDate;

    /**
     * 产量汇总时间止
     */
    private LocalDate endDayDate;

    /**
     * 是否需要时间条件
     */
    private Boolean isDateSearch;

    /**
     * 季度
     */
    private String quarterDictionaryDetailCode;


    /**
     * 排序状态
     */
    private Boolean sortStatus;

    /**
     * 查询字段
     */
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    private List<String> groupByColumns;
}
