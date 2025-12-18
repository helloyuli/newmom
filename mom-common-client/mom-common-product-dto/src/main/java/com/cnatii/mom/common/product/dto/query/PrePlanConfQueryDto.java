package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 产前计划-计划配置DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanConfQueryDto extends CommonQueryDto implements Serializable {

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
     * 产前计划主键
     */
    private List<String> planIdList;



    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 是否启用(0-否,1-是)
     */
    private Boolean activeFlag;

    /**
     * 流程编码
     */
    private String processCode;


    /**
     * 流程编码集合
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
     * 计划完成时间
     */
    private LocalDate planFinishDate;

    /**
     * 确认人
     */
    private String confirmPerson;


    /**
     * 确认人名称
     */
    private String confirmPersonName;


    /**
     * 实际完成时间
     */
    private LocalDate realFinishDate;

    /**
     * 状态(0-未完成,1-已完成)
     */
    private Byte status;

    /**
     * 不等于的状态
     * */
    private Byte neStatus;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 计划类型为空标志
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer nonProcessFlag;

    /**
     * 排序值
     * */
    private Integer sort;
}
