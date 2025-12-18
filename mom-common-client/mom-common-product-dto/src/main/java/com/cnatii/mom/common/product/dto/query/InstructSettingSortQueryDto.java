package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工作指令单裁款式设置DTO
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructSettingSortQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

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
    private String neId;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 款式主键
     */
    private String modelId;
    private List<String> modelIdList;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 不是空的数据
     */
    @QueryWrapperConfig(field = "instruct_form_id", queryWrapperEnum = QueryWrapperEnum.ISNOTNULL)
    private Boolean notBlankInstructFormId;


    /**
     * 工作指令单主键列表
     */
    private List<String> instructFormIdList;


    /**
     * 国家合并规则品牌主键
     */
    private String mergingRuleBrandId;


    /**
     * 国家合并规则品牌主键
     */
    private List<String> mergingRuleBrandIdList;

    /**
     * 国家合并规则城市关联名称拼接(中国,美国,其他)
     */
    private String countryNameJoint;

    /***
     * 品牌名称
     */
    private String brandName;

    /**
     * 手工维护,最大顺序号
     */
    private Integer maxNumber;

    /**
     * 唛架配比批次表主键
     */
    private String markerPropBatchId;
    private List<String> markerPropBatchIdList;
    /**
     * 唛架批次
     */
    private String batchNo;
    /**
    * 精准匹配
    */
    private String  eqBatchNo;


    /**
     * 布种
     */
    private String partCode;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
