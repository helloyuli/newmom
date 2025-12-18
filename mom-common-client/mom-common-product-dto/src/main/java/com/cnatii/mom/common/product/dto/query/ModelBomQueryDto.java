package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelBomQueryDto extends CommonQueryDto implements Serializable {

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
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 不等于 款式基础信息主键
     */
    private String neModelId;

    /**
     * 款式信息主键列表
     */
    private List<String> modelIdList;

    /**
     * 款式色域主键
     */
    private String modelColourGroupId;

    /**
     * 款式色域主键
     */
    private List<String> modelColourGroupIdList;


    /**
     * 颜色信息(bom手动填写)
     */
    private String itemColour;


    /**
     * 基础数据物料主键
     */
    private String materialId;

    /**
     * 基础数据物料主键列表
     */
    private List<String> materialIdList;
    /**
     * 精准匹配
     */
    private String eqMaterialId;

    /**
     * 材料编码(基础数据-物料code)
     */
    private String materialCode;
    private List<String> materialCodeList;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 材料名称(基础数据-物料name)
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;


    /**
     * 部位代码(字典数据)
     */
    private String partCode;
    private String eqPartCode;

    /**
     * 部位代码标识
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean partCodeFlag;

    /**
     * escmPartCode
     * */
    private String escmPartCode;

    /**
     * 部位代码(布种) 查询列表
     */
    private List<String> partCodeList;

    /**
     * 使用部位
     */
    private String usedPart;
    /**
     * 精准匹配
     */
    private String eqUsedPart;

    /**
     * 材料商(基础数据-客商-主键)
     */
    private String customerId;
    /**
     * 精准匹配
     */
    private String eqCustomerId;

    /**
     * 单件用量
     */
    private BigDecimal oneAmountUsed;

    /**
     * 采购开发用量
     */
    private BigDecimal batchAmountUsed;

    /**
     * 松布时间（分钟）
     */
    private Integer looseFabricTiming;
    /**
     * 精准匹配
     */
    private String eqModelColourGroupJoint;

    /**
     * 大类名称
     * */
    private String bigCategoryName;


    /**
     * 大类代码
     * */
    private String bigCategoryCode;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 货号
     */
    @QueryWrapperConfig(ignore = true)
    private String articleNo;
    @QueryWrapperConfig(ignore = true)
    private List<String> articleNoList;


    /**
     * 货号
     */
    @QueryWrapperConfig(ignore = true)
    private String colourArticleNo;

    /**
     * 款式bom指令单对照列表查询条件
     *
     * 请求:
     * [ {"modelId:"",partCodeList:"" } ,{ modelId:"",partCode:"" },{ modelId:"",partCode:"" },{ modelId:"",partCode:"" }]
     * 返回:
     */
    @QueryWrapperConfig(ignore = true)
    private HashMap<String,List<String>> modelBomInstructCondition;

    /**
     * bom行颜色
     */
    private Integer rowColorType;

    /**
     * 预计用量
     */
    private BigDecimal expectedQty;

    /**
     * 收货数量
     */
    private BigDecimal deliveryQty;

    /**
     * 收货日期
     */
    private LocalDate deliveryDate;

    /**
     * 收货备注
     */
    private String deliveryRemark;

    /**
     * 出库数量
     */
    private BigDecimal outboundQty;

    /**
     * 剩余数量
     */
    private BigDecimal surplusQty;

    /**
     * 出库备注
     */
    private String outboundRemark;
    /**
     * 同步SAP标志(0-未同步,1-已同步)
     * */
    private Integer syncSapFlag;


    /**
     * 套装标识
     * */
    @QueryWrapperConfig(field = "suit_type",queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String suitType;


    /**
     * 默认是
     * bom布种齐套设置状态(0-否 1-是)
     */
    private Boolean kittingSettingStatus;


    /**
     * 裁剪指令单主表id
     */
    @QueryWrapperConfig(ignore = true)
    private String productInstructCropId;
}
