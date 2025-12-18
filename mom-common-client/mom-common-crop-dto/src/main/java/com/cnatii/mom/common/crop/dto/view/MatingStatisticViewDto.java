package com.cnatii.mom.common.crop.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 配套统计
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MatingStatisticViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 工作指令单号
     */
    private String instructFormCode;
    /**
     * 工作指令单主键
     */
    private String instructFormId;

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
     * 包次id
     */
    private String printId;
    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String size;

    /**
     * 颜色
     */
    private String color;
    /**
     * 顺序号
     */
    private Integer nextId;
    /**
     * 款式部位ID
     */
    private String modelPartId;
    /**
     * 款式裁片名称
     */
    private String modelPartName;
    /**
     * 布种
     */
    private String partCode;
    /**
     * 件数
     */
    private Integer number;
    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 裁剪任务单号
     */
    private String cropTaskCode;

}
