package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
public class RankQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 人机排位主键
     */
    private String id;

    /**
     * 人机排位主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 产线主键
     */
    private String lineId;

    /**
     * 产线主键列表
     */
    private List<String> lineIdList;
    /**
     * 精准匹配
     */
    private String eqLineId;

    /**
     * 产线名称
     */
    private String lineName;
    /**
     * 精准匹配
     */
    private String eqLineName;

    /**
     * 部门班组主键
     */
    private String deptId;
    /**
     * 精准匹配
     */
    private String eqDeptId;

    /**
     * 部门班组名称
     */
    private String deptName;
    /**
     * 精准匹配
     */
    private String eqDeptName;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 不等于的款式主键
     * */
    private String neModelId;

    /**
     * 款式主键list
     */
    private List<String> modelIdList;

    /**
     * 款式代码
     */
    private String modelCode;
    /**
     * 款式代码集合
     */
    private List<String> modelCodeList;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyId;

    /**
     * 品类名称
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

    /**
     * 货号
     */
    private String articleNo;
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
     * 状态
     */
    private Integer status;

    /**
     * 状态列表
     * */
    private List<Integer> statusList;

    /**
     * <>状态
     */
    private Integer neStatus;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 不等于的人机排位主键
     * */
    private String neId;

    /**
     * 人机排位主键
     * */
    private String rankId;

    /**
     * 是否同款(0-否,1-是)
     * */
    private Integer currentModel;


    /**
     * 进入生产时间起
     */
    private LocalDate startProductDate;

    /**
     *  进入生产时间止
     * */
    private LocalDate endProductDate;

    /**
     * 进入生产时间
     * */
    private LocalDate productDate;


    /**
     * 进入生产时间是否为空
     */
    private Boolean nullProductDateFlag;

    /**
     * 季度代码
     * */
    private String quarterCode;

    /**
     * 阶段代码
     * */
    private String stageCode;

    /**
     * 季度为空标志
     * */
    private Boolean blankQuarterFlag;


    /**
     * 阶段为空标志
     */
    private Boolean blankStageFlag;

    /**
     * 模糊匹配货号
     */
    private String likeArticleNo;
}
