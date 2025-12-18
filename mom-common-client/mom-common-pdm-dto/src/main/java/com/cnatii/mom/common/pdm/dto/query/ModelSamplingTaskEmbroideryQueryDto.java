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
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 开发订单印绣花任务表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskEmbroideryQueryDto extends CommonQueryDto implements Serializable {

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
     * 应用授权主键
     */
    private String id;

    /**
     * 应用授权主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 打样任务主键
     */
    private String sampleingTaskId;


    /**
     * 打样任务主键
     */
    private List<String> sampleingTaskIdList;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式基础信息主键列表
     */
    private List<String> modelIdList;


    /**
     * 款式号
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String modelCode;


    /**
     * 颜色组主键
     */
    private String colorGroupId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色名称
     */
    private String colorName;


    /**
     * 基础数据物料主键
     */
    private String materialId;


    /**
     * 材料编码(基础数据-物料code)
     */
    private String materialCode;


    /**
     * 材料名称(基础数据-物料name)
     */
    private String materialName;

    /**
     * 材料名称(模糊 基础数据-物料name)
     */
    @QueryWrapperConfig(field = "material_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeMaterialName;

    /**
     * 物料颜色
     */
    private String itemColor;


    /**
     * 大类代码
     */
    private String bigCategoryCode;


    /**
     * 大类名称
     */
    private String bigCategoryName;


    /**
     * 印绣花类型
     */
    private String printEmbroideryType;


    /**
     * 印绣花编号
     */
    private String printEmbroideryNo;


    /**
     * 印绣花工艺要求
     */
    private String printEmbroiderySpecification;


    /**
     * 印绣花尺寸
     */
    private String printEmbroiderySize;


    /**
     * 适用部位
     */
    private String usePart;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 单位
     */
    private String unit;


    /**
     * 个数
     */
    private Integer number;

    /**
     * 供应商(印绣花厂)
     */
    @QueryWrapperConfig(field = "customer_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String customerName;


    /**
     * 温度
     */
    private BigDecimal temperature;

    /**
     * 送出时间
     */
    private LocalDate sendOutTime;

    /**
     * 预计回期
     */
    private LocalDate expectRecycleTime;

    /**
     * 实际回期
     */
    private LocalDate actualRecycleTime;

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
     * 回收状态
     */
    @QueryWrapperConfig(ignore = true)
    private Integer recycleCode;

    /**
     * 阶段
     */
    private String stageDictionaryDetailCode;

    /**
     * 季度
     */
    private String quarterDictionaryDetailCode;

    /**
     * 品牌
     */
    private String brandId;


    /**
     * 系列主键
     */
    private String seriesId;

    /**
     * 业务板块
     */
    private String businessPieceId;

    /**
     * 针梭织代码
     */
    private String knitWovenCode;


    /**
     * 系列名称
     */
    private String seriesName;


    /**
     * 业务板块名称
     */
    private String businessPieceName;

    /**
     * 产品线
     */
    private String productLine;

    /**
     * 复版(0-否 1-是)
     */
    private Boolean repeatType;
}
