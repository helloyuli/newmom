package com.cnatii.mom.common.third.dto.aisc;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * 回写AISC订单进度数据
 * */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdAiscReceiveOrderDataParam implements Serializable {
    /**
     * escmId
     */
    private String escmId;
    /**
     * 季度
     */
    private String season;
    /**
     * 阶段
     */
    private String stage;
    /**
     * 采购订单号
     */
    private String orderPo;
    /**
     * 品牌
     */
    private String brand;
    /**
     * 订单批次
     */
    private String orderBatch;
    /**
     * 款号
     */
    private String larStyleNo;
    /**
     * 货号
     */
    private String larStyleNum;





    /**
     * 国家/地区代码
     */
    private String countryCode;
    /**
     * 颜色
     */
    private String colorName;
    /**
     * 计划开裁日期
     */
    private String pCutingDate;
    /**
     * 实际上线日期
     */
    private String actStartDate;
    /**
     * 计划车缝人数
     */
    private String planPersonNo;
    /**
     * 标准工时/件(分钟)
     */
    private String standardTime;
    /**
     * 生产环节
     */
    private String prdProcess;
    /**
     * 当天生产实时工时数
     */
    private String dailyHour;
    /**
     * 生产日期
     */
    private String submitDate;
    /**
     * 提报日期
     */
    private String reportDate;
    /**
     * 计划上线日期
     */
    private String pOnLineDate;
    /**
     * 组别
     */
    private String facGroup;
    /**
     * 实际人数
     */
    private String peopleNums;
    /**
     * 二级供应商名称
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
     * 印绣花回厂|总量
     */
    private String yxhBackFloralPieceNum;
    /**
     * 分厂
     */
    private String subName;
    /**
     * 尺码表
     */
    private transient List<ThirdAiscOrderSizeParam> jinDuDetail;
}
