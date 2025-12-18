package com.cnatii.mom.common.product.dto.query;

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
 * 产前任务-菲票表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanConfPrintQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;


    /**
     * 产前计划主键
     */
    private String planId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 计划尺码主键
     */
    private String planSizeId;


    /**
     * 计划尺码主键集合
     */
    private List<String> planSizeIdList;


    /**
     * 产前任务主键
     */
    private String jobId;


    /**
     * 产前任务主键列表
     * */
    private List<String> jobIdList;


    /**
     * 流程编码
     */
    private String processCode;


    /**
     * 流程名称
     */
    private String processName;


    /**
     * 打印次数
     */
    private Integer printNum;

    /**
     * 数量
     */
    private Integer quantity;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 是否报工完成(0-否,1-是)
     * */
    private Integer finishFlag;
}
