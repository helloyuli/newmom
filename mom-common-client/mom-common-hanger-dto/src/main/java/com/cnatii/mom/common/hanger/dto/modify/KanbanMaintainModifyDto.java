package com.cnatii.mom.common.hanger.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;

/**
 * <p>
 * 看板数据维护DTO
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
public class KanbanMaintainModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产线主键
     */
    private String lineId;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 状态(0未维护；1已维护)
     */
    private Boolean status;

    /**
     * 出勤人数
     */
    private Integer attendance;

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
     * @describe 生成的维护日期
     * @author sxm
     * @date 2023/12/29 16:56
     **/
    private LocalDate maintainDate;

    /**
     * @describe 明细
     * @author sxm
     * @date 2023/12/29 16:08
     **/
    private List<KanbanMaintainDetailModifyDto> detailList;

    /**
     * 上班时间code
     */
    private Integer timeCode;

    /**
     * 上班工时
     */
    private Integer workTime;

    /**
     * 部门id
     */
    private String deptId;

    /**
     * 上班开始时间
     */
    private LocalTime workStartTime;

    /**
     * 上班结束时间
     */
    private LocalTime workEndTime;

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
