package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 日件资产量报表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DailyAssetVolumeQueryDto extends CommonQueryDto implements Serializable {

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
     * 产线ID
     */
    private String lineId;

    /**
     * 产线列表
     * */
    private List<String> lineIdList;

    /**
     * 产线编号
     */
    private String lineCode;


    /**
     * 产线名称
     */
    private String lineName;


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
     * 员工工号列表
     */
    private List<String> workNoList;


    /**
     * 员工姓名
     */
    private String userName;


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
     * 工序库主键
     */
    private String processLibId;


    /**
     * 工序编码
     */
    private String processLibCode;


    /**
     * 工序名称
     */
    private String processLibName;


    /**
     * 当日产量
     */
    private Integer dayNum;

    /**
     * 当日统计日期(年月日)
     */
    private LocalDate dayDate;

    /**
     * 最早日期
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate minDayDate;

    /**
     * 最晚日期
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate maxDayDate;


    /**
     * 开始统计日期
     * */
    private LocalDate startDayDate;

    /**
     * 结束统计日期
     * */
    private LocalDate endDayDate;


    /**
     * 单价
     */
    private BigDecimal price;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 考勤状态(0缺勤|1出勤)
     */
    private Boolean attendStatus;

    /**
     * 最小金额
     * */
    @QueryWrapperConfig(ignore = true)
    private BigDecimal minAmount;

    /**
     * 最大金额
     * */
    @QueryWrapperConfig(ignore = true)
    private BigDecimal maxAmount;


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

    /**
     * 品类主键
     * */
    private String styleClassifyId;

    /**
     * 品类名称
     * */
    private String styleClassifyName;

    /**
     * 款号，品类名称组合字段
     * */
    private String modelCodeConcat;
}
