package com.cnatii.mom.common.crop.dto.query;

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
 * 菲票打印卷包绑定表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormClothBindQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    private String id;

    /**
     * 列表
     */
    private List<String> idList;
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 裁剪任务id
     */
    private String instructFormId;
    /**
     * 列表
     */
    private List<String> instructFormIdList;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;

    /**
     * 关联拉布详情主键
     */
    private String instructSpreaderDetailId;
    /**
     * 精准匹配
     */
    private String eqInstructSpreaderDetailId;

    /**
     * 关联拉布详情主键
     */
    private List<String> instructSpreaderDetailIdList;

    /**
     * 款式id
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 裁剪计划裁次主键
     */
    private String cropPlanTimesId;
    /**
     * 精准匹配
     */
    private String eqCropPlanTimesId;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 包次
     */
    private String piecesCopy;
    /**
     * 精准匹配
     */
    private String eqPiecesCopy;

    /**
     * 件份
     */
    private String pgNumber;
    /**
     * 精准匹配
     */
    private String eqPgNumber;

    /**
     * 菲票编号
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
