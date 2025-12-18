package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂检修表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OverhaulQueryDto extends CommonQueryDto implements Serializable {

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
     * 吊挂检修主键
     */
    private String id;

    /**
     * 吊挂检修主键列表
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
     * 单件流ID
     */
    private String singleFlowId;
    /**
     * 精准匹配
     */
    private String eqSingleFlowId;

    /**
     * 单件流编码
     */
    private String singleFlowCode;
    /**
     * 精准匹配
     */
    private String eqSingleFlowCode;

    /**
     * 衣架编号
     */
    private String carrierCode;
    /**
     * 精准匹配
     */
    private String eqCarrierCode;

    /**
     * 检修类型(1:组检|2:返修:3:终检)
     */
    private Integer overhaulType;

    private List<Integer> overhaulTypeList;

    /**
     * 检修状态(0:瑕疵|默认1:合格)
     */
    private Boolean overhaulStatus;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线ID
     */
    private List<String> lineIdList;

    /**
     * 检修站位ID
     */
    private String stationId;
    /**
     * 精准匹配
     */
    private String eqStationId;

    /**
     * 检修站位编码
     */
    private String stationCode;
    /**
     * 精准匹配
     */
    private String eqStationCode;

    /**
     * 检修站位名称
     */
    private String stationName;
    /**
     * 精准匹配
     */
    private String eqStationName;

    /**
     * 检修是否完成(0:否|1:是|2:废弃)
     */
    private Integer finishStatus;

    /**
     * 检修疵点项数量
     */
    private Integer flawNum;

    /**
     * 检修疵点工序数量
     */
    private Integer processNum;

    /**
     * 检修次数(单件流检修次数)
     */
    private Integer overhaulNum;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;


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
     * 产线类型: 1线内, 2线外
     */
    private Integer lineType;
    /**
     * 款号
     */
    private String modelCode;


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
