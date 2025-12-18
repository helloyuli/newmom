package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 时段产量汇总表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-11-12
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldHourQueryDto extends CommonQueryDto implements Serializable {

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
     * 吊挂时段产量汇总主键
     */
    private String id;

    /**
     * 吊挂时段产量汇总主键列表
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
     * 员工考勤号
     */
    private String userPresentNum;


    /**
     * 员工工号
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
     * 当前时段产量
     */
    private Integer hourNum;

    /**
     * 当日统计日期(年月日)
     */
    private LocalDate dayDate;

    /**
     * 当日统计时间(仅到小时)
     */
    private Integer dayTime;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
