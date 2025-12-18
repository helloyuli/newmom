package com.cnatii.mom.common.third.dto.aisc;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;
/**
 * 获取订单数据
 */
@Data
public class ThirdAiscOrderDto {
    /**
     * escmId
     */
    private String escmId;
    /**
     * 品牌
     */
    private String brand;
    /**
     * 季节
     */
    private String season;
    /**
     * 阶段
     */
    private String stage;
    /**
     * 订单类型
     */
    private String orderBatch;
    /**
     * 大货款号
     */
    private String larStyleNo;
    /**
     * 大货货号
     */
    private String larStyleNum;
    /**
     * 国家/地区代码
     */
    private String countryCode;
    /**
     * 颜色名称
     */
    private String colorName;
    /**
     * 计划开裁日期
     */
    private String pCutingDate;
    /**
     * 计划车缝上线日期
     */
    private String pOnLineDate;
    /**
     * 开裁累计数量
     */
    private Integer totalCutNum;
    /**
     * 车缝累计完成数
     */
    private Integer totalStitchNum;
    /**
     * 累计包装量
     */
    private Integer totalPackingNum;
    /**
     * 累计入库数量
     */
    private Integer totalInquiryNum;
    /**
     * 二级供应商
     */
    private String secSupplierName;
    /**
     * 印绣花计划送片期
     */
    private String yxhPlateDate;
    /**
     * 印绣花发出|总量
     */
    private String yxhFloralPieceNum;
    /**
     * 印绣花回厂际完成日期
     */
    private String yxhRealGetDate;
    /**
     * 印绣花回厂|总量
     */
    private String yxhBackFloralPieceNum;
    /**
     * 分厂
     */
    private String subName;
    /**
     * 合同交期
     */
    private String confirmContractDate;
    /**
     * 订单数量（到货号维度汇总）
     */
    private Integer totalQuantity;

    /**
     * 预估数量
     */
    private Integer estimateQty;

    /**
     * 业务类型
     */
    private String business;
    /**
     * 最后编辑时间
     */
    private String eTime;

    /**
     * 入仓地点
     */
    private String wareHouse;

    /**
     * 采购订单号
     */
    private String orderPo;

    /**
     * 行项目号
     */
    private String packagePO;

    /**
     * 吊牌品名
     */
    private String styleName;

    /**
     * 快反类型
     */
    private String reType;

    /**
     * SAP业务类型
     */
    private String sapBusType;

    /**
     * 订单单位
     */
    private String orderUnit;

    /**
     * 订单下发颜色
     */
    private String orderColor;

    /**
     * 合同号
     */
    private String contractNo;

    /**
     * 供应链需求合同期
     */
    private String supplyRequireDate;

    /**
     * 销售需求编号
     */
    private String saleOrderNo;


    /**
     * 销售需求行号
     */
    private String saleOrderRowNo;

    /**
     * 采购单号
     */
    private String poNo;

    /**
     * 采购行项目号
     */
    private String poRowNo;

    /**
     * 主面料名称
     */
    private String fabricName;

    /**
     * 面料确认配套期
     */
    private String fabricReadyDate;

    /**
     * 材料确认配套期
     */
    private String materialReadyDate;


    /**
     * 供应商采购主体编码
     */
    private String supplierSubjectCode;

    /**
     * 供应商采购主体
     */
    private String supplierSubject;

    /**
     * 采购主体编码
     */
    private String brandSubjectCode;

    /**
     * 采购主体
     */
    private String brandSubject;

    /**
     * 开发成品供应商简称
     */
    private String devSupplier;

    /**
     * 原款号
     */
    private String sourceMatCode;

    /**
     * 原货号
     */
    private String mainMatDevCode;

    /**
     * 原货号-新
     */
    private String sourceSkcCode;

    /**
     * 订单名称
     */
    private String orderName;

    /**
     * 精准单数量
     */
    private Integer qty;

    /**
     * 计划业务分类
     */
    private String planBusCata;

    /**
     * 订单属性
     */
    private String orderAttrib;


    /**
     * 尺码表
     */
    private List<ThirdAiscOrderSizeDto> jinDuDetail;
}
