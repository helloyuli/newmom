package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 成品仓装箱区表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PackingAreaQueryDto extends CommonQueryDto implements Serializable {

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
     * 成品出货计划主键
     */
    @QueryWrapperConfig(ignore = true)
    private String finishedShipmentPlanId;

    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;

    /**
     * 模糊匹配款号
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeModelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 模糊匹配货号
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeArticleNo;


    /**
     * 色域信息
     */
    private String colourDetails;


    /**
     * 箱码状态
     */
    private String caseCodeStatus;


    /**
     * 装箱类型
     */
    private String packingType;


    /**
     * 箱码
     */
    private String caseCode;


    /**
     * 箱码列表
     */
    private List<String> caseCodeList;


    /**
     * 采购订单号
     */
    private String poNum;


    /**
     * 行号
     */
    private String rowNo;


    /**
     * 箱号
     */
    private Integer caseNo;

    /**
     * 品名主键
     */
    private String styleClassifyId;


    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 箱规
     */
    private String boxGauge;


    /**
     * 装箱量
     */
    private Integer packingQuantity;

    /**
     * 总装箱量
     */
    private Integer totalPackingQuantity;

    /**
     * 衣服条形码
     */
    private String clothingBarcode;


    /**
     * 重量
     */
    private BigDecimal weight;

    /**
     * 装箱日期
     */
    private LocalDate packingDate;

    /**
     * 装货日期列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> packingDateList;

    /**
     * 入库状态(0-未入库|1-待入库|2-已入库)
     */
    private Integer stockStatus;

    /**
     * 出库状态(0-待出库|1-已出库)
     */
    private Boolean outStatus;

    /**
     * 出货状态(0-待出货|1-已出货)
     */
    private Boolean shippingStatus;

    /**
     * 出库件数
     */
    private Integer outQuantity;

    /**
     * 库区主键
     */
    private String warehouseAreaId;

    /**
     * 库区名称
     */
    private String warehouseAreaName;

    /**
     * 出货日期
     */
    private LocalDate shippingDate;

    /**
     * 入库日期
     */
    private LocalDate receiptDate;

    /**
     * 出货日期列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> shippingDateList;

    /**
     * 入库日期列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> receiptDateList;

    /**
     * 调拨标识
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean transferFlag;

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

}
