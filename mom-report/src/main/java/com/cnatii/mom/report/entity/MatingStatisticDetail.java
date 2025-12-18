package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 包+工段+工序完成数量
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MatingStatisticDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 工作指令单主键
     */
    private String instructFormId;
    /**
     * 工作指令单号
     */
    private String instructFormCode;

    /**
     * 工段id
     */
    private String workshopId;

    /**
     * 工段code
     */
    private String workshopCode;

    /**
     * 工段name
     */
    private String workshopName;

    /**
     * 生产数量
     */
    private Integer number;
    /**
     * 顺序号总数量
     */
    private Integer totalQuality;
    /**
     * 顺序号
     */
    private Integer nextId;
    /**
     * 裁剪任务单号
     */
    private String cropTaskCode;
    /**
     * 布种
     */
    private String partCode;
    /**
     * 款式裁片ID
     */
    private String modelPartId;

    /**
     * 款式裁片名称
     */
    private String modelPartName;

    /**
     * 工序库主键
     */
    private String processId;
    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;
    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 状态
     */
    private int status;
}
