package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 模板管理明细表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelTemplateDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式模板主键
     */
    private String templateId;

    /**
     * 模板主键列表
     * */
    private List<String> templateIdList;


    /**
     * 领用类型
     */
    private String receiveType;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 部位名称
     */
    private String partName;


    /**
     * 尺码
     */
    private String measure;


    /**
     * 申请数量
     */
    private Long applyNumber;

    /**
     * 完成数量
     */
    private Long finishNumber;

    /**
     * 板材用量(张)
     */
    private Long boardQuantity;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 款号品名组合字段
     * */
    @QueryWrapperConfig(ignore = true)
    private String searchCriteria;

    /**
     * 申请类型(0-大货申请,1-研发申请,2-补充申请)
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer applyType;

    /**
     * 计划完成日期集合
     * */
    @QueryWrapperConfig(ignore = true)
    private List<String> planFinishDateList;


    /**
     * 计划完成日期开始
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate planFinishDateStart;


    /**
     * 计划完成日期结束
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate planFinishDateEnd;
}
