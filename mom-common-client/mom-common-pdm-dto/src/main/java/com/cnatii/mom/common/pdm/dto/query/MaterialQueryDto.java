package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * pdm物料档案DTO
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MaterialQueryDto extends CommonQueryDto implements Serializable {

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
     * 物料档案主键
     */
    private String id;

    /**
     * 物料档案主键列表
     */
    private List<String> idList;

    /**
     * 租户主键
     */
    private String tenantId;


    /**
     * 物料id
     */
    private String dataMaterialId;

    /**
     * 物料主键列表
     */
    private List<String> dataMaterialIdList;


    /**
     * 物料代码
     */
    private String materialCode;
    /**
     * 物料编码列表
     */
    private List<String> materialCodeList;

    /**
     * 物料编号模糊匹配
     */
    @QueryWrapperConfig(field = "material_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeMaterialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 物料名称模糊匹配
     */
    @QueryWrapperConfig(field = "material_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeMaterialName;


    /**
     * 供应商主键
     */
    private String customerId;


    /**
     * 供应商名称
     */
    private String customerName;

    /**
     * 供应商名称模糊匹配
     */
    @QueryWrapperConfig(field = "customer_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeCustomerName;

    /**
     * 颜色
     */
    private String color;


    /**
     * 库存数量
     */
    private Integer inventoryNumber;

    /**
     * 计量单位
     */
    private String unit;


    /**
     * 计量单位名称
     */
    private String unitName;


    /**
     * 采购单位
     */
    private String purchaseUnit;


    /**
     * 规格
     */
    private String specs;

    /**
     * 入库来源类型(1-采购入库 5-其他)
     */
    private Integer sourceType;


    /**
     * 大类名称
     */
    private String bigCategoryName;


    /**
     * 备注
     */
    private String memo;


    /**
     * 款式编码-模糊
     */
    private String likeModelCode;

    /**
     * 基础数据品牌-主键
     */
    @QueryWrapperConfig(ignore = true)
    private String brandId;

    /**
     * 针梭织代码
     */
    @QueryWrapperConfig(ignore = true)
    private String knitWovenCode;

    /**
     * 季度-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 基础数据业务板块-主键
     */
    @QueryWrapperConfig(ignore = true)
    private String businessPieceId;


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
     * 功能性
     */
    private String functionality;


    /**
     * 后整理
     */
    private String fabricFinish;


    /**
     * 阶段
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDetailCode;


    /**
     * 防止查询唯一方便(用库表后期数据多方便)
     * 物料编号,物料名称,颜色,后整理,功能性,阶段汇总
     */
    private String combinationSummary;
    /**
     * 防止查询唯一方便(用库表后期数据多方便)
     * 物料编号,物料名称,颜色,后整理,功能性,阶段汇总
     */
    private List<String> combinationSummaryList;
}
