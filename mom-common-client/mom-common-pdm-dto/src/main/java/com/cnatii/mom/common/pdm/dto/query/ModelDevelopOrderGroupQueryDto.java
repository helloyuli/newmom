package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 开发订单货号表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelDevelopOrderGroupQueryDto extends CommonQueryDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键
     */
    private List<String> modelIdList;


    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 款式代码-模糊查询
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeModelCode;

    /**
     * 颜色组主键
     */
    private String colorGroupId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 货号
     */
    private List<String> articleNoList;

    /**
     * 颜色名称
     */
    private String colorName;


    /**
     * 确认状态(0-待确定   1-已确定)
     */
    private Boolean confirmStatus;

    /**
     * 齐套状态(0-待齐套,1-已齐套)
     */
    private Boolean kittingStatus;

    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


    /**
     * 修改人
     */
    private String updater;


    /**
     * 修改人名称
     */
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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 打样任务id
     */
    private List<String> sampleingTaskIdList;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 品牌
     */
    private String brandId;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 开发订单状态(1-正常 2-暂停  3-中止 4-急单)
     */
    private Integer developOrderStatus;

    /**
     * 针梭织
     */
    private String knitWovenCode;

    /**
     * 业务板块ID
     */
    private String businessPieceId;

   /**
     * 系列名称
     */
    private String seriesName;

    /**
     * 产品线
     */
    private String productLine;

}
