package com.cnatii.mom.common.crop.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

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
public class InstructFormClothBindAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;
    private String tenantId;

    /**
     * 裁剪任务id
     */
    private String instructFormId;

    /**
     * 关联拉布详情主键
     */
    private String instructSpreaderDetailId;


    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 裁剪计划裁次主键
     */
    private String cropPlanTimesId;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 颜色
     */
    private String color;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 件数
     */
    private Integer number;

    /**
     *  件次编码 （ 总数量 + "/" + 当前数量）
     */
    private String pgNumberCode;

    /**
     * 包次
     */
    private String piecesCopy;

    /**
     * 件份
     */
    private String pgNumber;

    /**
     * 菲票编号
     */
    private String code;
    private String creator;
    private String createName;
    private String updater;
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
     * 新增列表
     */
    private List<InstructFormClothBindAddDto> instructFormClothBindList;

}
