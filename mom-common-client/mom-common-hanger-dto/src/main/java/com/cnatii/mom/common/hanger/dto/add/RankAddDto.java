package com.cnatii.mom.common.hanger.dto.add;

import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationViewDto;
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
 * 人机排位主表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RankAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     * */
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
     * 部门班组主键
     */
    private String deptId;

    /**
     * 部门班组名称
     */
    private String deptName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类名称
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
     * 状态
     */
    private Integer status;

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
     * 站位新增列表
     * */
    private List<RankStationAddDto> stationAddList;

    /**
     * 工序列表
     * */
    private List<RankProcessFlowViewDto> processFlowList;

    /**
     * 站位列表
     * */
    private List<RankStationViewDto> stationList;

    /**
     * 当前人机排位
     * */
    private String rankId;

    /**
     * 拷贝的人机排位
     * */
    private String copyRankId;

    /**
     * 进入生产时间
     * */
    private LocalDate productDate;

    /**
     * 季度代码
     */
    private String quarterCode;

    /**
     * 季度名称
     */
    private String quarterName;

    /**
     * 阶段代码
     */
    private String stageCode;

    /**
     * 阶段名称
     */
    private String stageName;
}
