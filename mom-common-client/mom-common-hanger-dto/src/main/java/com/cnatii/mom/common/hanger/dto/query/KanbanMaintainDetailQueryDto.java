package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * <p>
 * 看板数据维护明细DTO
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class KanbanMaintainDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产线主键
     */
    private String lineId;

    /**
     * 产线主键
     */
    @QueryWrapperConfig(field = "line_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> lineIdList;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键集合
     */
    @QueryWrapperConfig(field = "model_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> modelIdList;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 款号列表
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> modelCodeList;

    /**
     * @describe 生成的维护日期
     * @author sxm
     * @date 2023/12/29 16:56
     **/
    private LocalDate maintainDate;

    /**
     * @describe 生成的维护日期集合
     * @author sxm
     * @date 2023/12/29 16:56
     **/
    @QueryWrapperConfig(field = "maintain_date", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<LocalDate> maintainDateList;

    /**
     * 品类ID
     */
    private String styleClassifyId;

    /**
     * 品类名称
     */
    private String styleClassifyName;

    /**
     * 分配数
     */
    private Integer allotmentQuantity;

    /**
     * 计划数
     */
    private Integer plannedQuantity;

    /**
     * 日目标数
     */
    private Integer dailyTargetQuantity;

    /**
     * 后道入库数
     */
    private Integer afterStorageQuantity;

    /**
     * 包装完成数
     */
    private Integer packingQuantity;

    /**
     * 返修次数
     */
    private Integer repairQuantity;


    /**
     * 返修率小于
     */
    private Integer repairRateQuantity;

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
     * 创建日期起
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate startMaintainDate;

    /**
     * 创建日期止
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate endMaintainDate;

    /**
     * @Description: 单件用时分钟 SAH
     * @Author: sxm
     * @Date: 2024/8/6 15:22
     */
    private BigDecimal pieceMinute;

    /**
     * 上班开始时间
     */
    private LocalTime workStartTime;

    /**
     * 上班结束时间
     */
    private LocalTime workEndTime;

    /**
     * 出勤人数
     */
    private Integer attendance;

    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;

    /**
     * 部门id
     */
    private String deptId;

    /**
     * 部门id
     */
    @QueryWrapperConfig(field = "dept_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> deptIdList;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 计算效率人员
     */
    private Integer efficiencyPersonnel;

    /**
     * 应到人数
     */
    private Integer arrivePersonnel;

    /**
     * 实到人数
     */
    private Integer actualArrivalsPersonnel;
}
