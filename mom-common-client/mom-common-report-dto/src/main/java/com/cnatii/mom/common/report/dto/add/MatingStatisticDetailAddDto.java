package com.cnatii.mom.common.report.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 报工记录表DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MatingStatisticDetailAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 布种
     */
    private String partCode;

    /**
     * 数量
     */
    private Integer number;
    /**
     * 顺序号
     */
    private Integer nextId;
    /**
     * 裁剪任务单号
     */
    private String cropTaskCode;
    /**
     * 款式部位ID
     */
    private String modelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;

    /**
     * 款式部位名称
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
     * 包次id
     */
    private String printId;
}
