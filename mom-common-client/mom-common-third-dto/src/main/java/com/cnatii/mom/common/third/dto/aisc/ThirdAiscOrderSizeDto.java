package com.cnatii.mom.common.third.dto.aisc;

import lombok.Data;
/**
 * 获取订单数据模型
 */
@Data
public class ThirdAiscOrderSizeDto {
    /**
     * 表头ID
     */
    private String escmId;
    /**
     * 货号
     */
    private String styleNum;
    /**
     * 尺码号
     */
    private String sizeNo;
    /**
     * 尺码
     */
    private String sizeCaption;
    /**
     * 下单数量
     */
    private Integer qty;
    /**
     * 已开裁数量
     */
    private Integer kaiCaiNums;
    /**
     * 包装量
     */
    private Integer baoZhuangNums;
    /**
     * 已车缝数量
     */
    private Integer cheFengNums;
    /**
     * 最后编辑时间
     */
    private String eTime;
}
