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
 * 款详情条码详情表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelDetailBarcodeQueryDto extends CommonQueryDto implements Serializable {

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
     * 尺码(第几件样衣序号)
     */
    private Integer measureSort;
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
     * 货号
     */
    private List<String> modelIdList;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 款条码主键
     */
    private String modelBarcodeId;

    /**
     * 款条码主键集合
     */
    private List<String> modelBarcodeIdList;



    /**
     * 样衣编号
     */
    private String sampleNo;
    private List<String> sampleNoList;


    /**
     * 颜色组主键
     */
    private String colorGroupId;


    /**
     * 颜色名称
     */
    @QueryWrapperConfig(field = "color_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String colorName;


    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号
     */
    private List<String> articleNoList;


    /**
     * 尺码
     */
    @QueryWrapperConfig(field = "measure", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String measure;

    /**
     * 尺码
     */
    @QueryWrapperConfig(field = "measure", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String eqMeasure;


    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 入库状态(0-否 1-是)
     */
    private Boolean stockStuts;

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
     * 打样任务ids是null
     */
    private Boolean isNullSampleingTaskId;

    /**
     * 是否追单(0:否 1:是)
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean chaseOrder;

    /**
     * 样衣编号
     */
    @QueryWrapperConfig(field = "sample_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeSampleNo;
}
