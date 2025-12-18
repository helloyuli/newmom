package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class ThirdEScmOrderDto {
    /**
     * 品牌
     */
    @JSONField(name = "Brand")
    private String brand;
    /**
     * 季节
     */
    @JSONField(name = "Season")
    private String season;
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String stage;
    /**
     * 订单批次
     */
    @JSONField(name = "OrderBatch")
    private String orderBatch;
    /**
     * 采购订单号
     */
    @JSONField(name = "PONum")
    private String poNum;
    /**
     * 采购订单行项目号
     */
    @JSONField(name = "POPackage")
    private String poPackage;
    /**
     * 销售需求号
     */
    @JSONField(name = "SaleNum")
    private String saleNum;
    /**
     * 销售需求行项目号
     */
    @JSONField(name = "SalePackage")
    private String salePackage;
    /**
     * 开发款号
     */
    @JSONField(name = "StyleNo")
    private String styleNo;
    /**
     * 开发货号
     */
    @JSONField(name = "StyleNum")
    private String styleNum;
    /**
     * 大货款号
     */
    @JSONField(name = "LarStyleNo")
    private String larStyleNo;
    /**
     * 大货货号
     */
    @JSONField(name = "LarStyleNum")
    private String larStyleNum;
    /**
     * 大货成衣厂
     */
    @JSONField(name = "LarFactory")
    private String larFactory;
    /**
     * 品名
     */
    @JSONField(name = "ProductName")
    private String productName;
    /**
     * 颜色名称
     */
    @JSONField(name = "ColorName")
    private String colorName;
    /**
     * 国家地区编码
     */
    @JSONField(name = "CountryRegionCode")
    private String countryRegionCode;
    /**
     * 国家地区名称
     */
    @JSONField(name = "CountryRegionName")
    private String countryRegionName;
    /**
     * 业务板块
     */
    @JSONField(name = "Bussiness")
    private String bussiness;
    /**
     * 零售价
     */
    @JSONField(name = "SalePrice")
    private String salePrice;
    /**
     * 应季属性
     */
    @JSONField(name = "SeasonalProp")
    private String seasonalProp;
    /**
     * 系列
     */
    @JSONField(name = "Series")
    private String series;
    /**
     * 挑选类型
     */
    @JSONField(name = "ChooseType")
    private String chooseType;
    /**
     * 针梭织
     */
    @JSONField(name = "WovenP")
    private String wovenP;
    /**
     * 故事包
     */
    @JSONField(name = "StoryTopic")
    private String storyTopic;
    /**
     * 瓶颈
     */
    @JSONField(name = "Bottleneck")
    private String bottleneck;
    /**
     * 下单数量
     */
    @JSONField(name = "TotalQuantity")
    private Integer totalQuantity;
    /**
     * 模糊数量
     */
    @JSONField(name = "ProspectQuantity")
    private Integer prospectQuantity;
    /**
     * 预下单数量
     */
    @JSONField(name = "PreQty")
    private Integer preQty;
    /**
     * 合同号
     */
    @JSONField(name = "ContractNo")
    private String contractNo;
    /**
     * 确认合同
     */
    @JSONField(name = "CheckContract")
    private Boolean checkContract;
    /**
     * 确认合同人
     */
    @JSONField(name = "CheckContractUser")
    private String checkContractUser;
    /**
     * 确认合同日期
     */
    @JSONField(name = "CheckContractDate")
    private String checkContractDate;
    /**
     * 需求合同期
     */
    @JSONField(name = "NeedContractDate")
    private String needContractDate;
    /**
     * 确认合同期
     */
    @JSONField(name = "ConfirmContractDate")
    private String confirmContractDate;
    /**
     * 成衣厂复材料期
     */
    @JSONField(name = "FabricFacDate")
    private String fabricFacDate;

    /**
     * 材料要求配套期
     */
    @JSONField(name = "RequireMatchingDate")
    private String requireMatchingDate;

    /**
     * 成衣厂复期
     */
    @JSONField(name = "ClothesFacDate")
    private String clothesFacDate;

    /**
     * 销售确认期
     */
    @JSONField(name = "ClothesConfirmDate")
    private String clothesConfirmDate;

    /**
     * 材料配交货期
     */
    @JSONField(name = "MatMatchDate")
    private String matMatchDate;

    /**
     * 计划复销售期
     */
    @JSONField(name = "RefProdDate")
    private String refProdDate;

    /**
     * 生产周期
     */
    @JSONField(name = "SAM")
    private String Sam;

    /**
     * FILA SAM
     */
    @JSONField(name = "BOMSAM")
    private Integer bomSam;

    /**
     * 特殊工艺
     */
    @JSONField(name = "SepProName")
    private String sepProName;

    /**
     * 上市波段
     */
    @JSONField(name = "ListBand")
    private String listBand;

    /**
     * FILA成衣生产周期
     */
    @JSONField(name = "MakeTime")
    private Integer makeTime;
    /**
     * FILA生产周期
     */
    @JSONField(name = "FilaMakeTime")
    private Integer filaMakeTime;
    /**
     * 复销售备注
     */
    @JSONField(name = "RefProdMark")
    private String refProdMark;
    /**
     * 二级供应商
     */
    @JSONField(name = "SecSupplierName")
    private String secSupplierName;
    /**
     * 上市日期
     */
    @JSONField(name = "ListingDate")
    private String listingDate;
    /**
     * POP款
     */
    @JSONField(name = "POPStyle")
    private String pOPStyle;
    /**
     * 开放日期
     */
    @JSONField(name = "OpenDate")
    private String openDate;
    /**
     * 下单日期
     */
    @JSONField(name = "OrderDate")
    private String orderDate;
    /**
     * 子系列
     */
    @JSONField(name = "NextSeries")
    private String nextSeries;
    /**
     * 入仓地点
     */
    @JSONField(name = "WareHouse")
    private String wareHouse;
    /**
     * 销售下单备注
     */
    @JSONField(name = "OrderRemark")
    private String orderRemark;
    /**
     * 销售回复状态
     */
    @JSONField(name = "FRSStatus")
    private String fRSStatus;

    /**
     * 责任方
     */
    @JSONField(name = "ResponsibleParty")
    private String responsibleParty;

    /**
     * 原因分类
     */
    @JSONField(name = "ReasonClassification")
    private String reasonClassification;

    /**
     * 二选备料数量
     */
    @JSONField(name = "TwoStageNum")
    private String twoStageNum;


    /**
     * 备注
     */
    @JSONField(name = "Memo")
    private String memo;

    /**
     * 尺码表
     */
    @JSONField(name = "SizeList")
    private List<ThirdEScmOrderSizeDto> sizeList;
}
