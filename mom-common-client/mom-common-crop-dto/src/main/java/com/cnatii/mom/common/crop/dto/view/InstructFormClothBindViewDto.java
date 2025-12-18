package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import java.io.Serializable;
import java.time.LocalDateTime;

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
public class InstructFormClothBindViewDto implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;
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

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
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

}
