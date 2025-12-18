package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 订单和款式基础信息DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAndOrderViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式主键id
     */
    private String modelId;

    /**
     * 订单主键id
     */
    private String orderId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 品牌
     */
    private String brandName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;


    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailName;

    /**
     * 订单类型
     */
    private String orderType;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;

    /**
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;

    /**
     * 计量单位
     */
    private String orderUnit;

    /**
     * 订单数量
     */
    private Integer totalQuantity;


    /**
     * 销售类型
     */
    private String saleType;

    /**
     * 订单属性
     */
    private String orderAttribute;

    /**
     * 挑选类型
     */

    /**
     * 入库仓库
     */
    private String warehouseName;

    /**
     * 业务板块
     */
    private String businessPieceName;

    /**
     * 系列
     */
    private String seriesName;

    /**
     * 基础数据主题-主键
     */
    private String topicId;
    /**
     *  主题name
     */
    private String topicName;


    /**
     * 子系列
     */


    /**
     * 故事包
     */
    private String storyPack;

    /**
     * 大货成衣厂
     */
    private String larFactory;

    /**
     * 客户国家
     */
    private String countryName;

    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 客户名称
     */
    private String customerName;

    /**
     * 送达方名称
     */
    private String serviceCustomerName;

    /**
     * 客户参考
     */
    private String customerExample;

    /**
     * 订单来源
     */
    private String source;

    /**
     * 下单日期
     */
    private LocalDate orderTime;

    /**
     * 开放日期
     */
    private LocalDateTime openDate;

    /**
     * 确认合同期
     */
    private LocalDateTime confirmContractDate;

    /**
     * 瓶颈/工厂反馈
     */


    /**
     * 是否免费
     */
    private String freeFlag;

    /**
     * 上市波段
     */
    /**
     * 上市时间
     */
    private LocalDateTime listTime;

    /**
     * 原因分类
     */

    /**
     * 主责方
     */

    /**
     * 款式图片集合
     */
    private List<String> imgUrlList;

}
