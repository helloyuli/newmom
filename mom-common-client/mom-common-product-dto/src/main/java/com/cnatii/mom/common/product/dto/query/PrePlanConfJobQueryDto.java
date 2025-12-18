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
 * 产前计划-当前计划任务表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanConfJobQueryDto extends CommonQueryDto implements Serializable {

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
     * 产前计划主键集合
     */
    private List<String> planIdList;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 流程编码
     */
    private String processCode;

    /**
     * 流程编码
     */
    private List<String> processCodeList;


    /**
     * 流程名称
     */
    private String processName;


    /**
     * 责任人
     */
    private String responsiblePerson;


    /**
     * 责任人名称
     */
    private String responsiblePersonName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
