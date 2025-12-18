package com.cnatii.mom.hanger.ina.vo;


import java.io.Serializable;
import java.util.List;
import lombok.Data;


@Data
public class TagInfo implements Serializable{

    /**
     * "请求示例：
     * {
     *     ""Seq"": ""71C8D400-DF6B-4C76-8132-9A8796B37490"",
     *     ""CarrierId"": ""鸟勾载具号""
     *     ""TagInfoList"": [
     *         {
     *             ""ExternalId"": ""条码号 或 滚轮载具号 或 其他芯片号"",
     *             ""TagCustomCode"": ""同ExternalId"",
     *             ""OrderCode"": ""订单号"",
     *             ""BatchCode"": ""批号"",
     *             ""BindingQuantity"": 1,
     *             ""RequestTime"": ""2023-12-19 10:27:06"",
     *             ""TagAttributeList"": [
     *                 {
     *                     ""Attribute"": ""Style"",
     *                     ""AttributeName"": ""款式"",
     *                     ""AttributeDetailName"": ""冬季款"",
     *                     ""AttributeDetailValue"": ""W""
     *                 },
     *                 {
     *                     ""Attribute"": ""Color"",
     *                     ""AttributeName"": ""颜色"",
     *                     ""AttributeDetailName"": ""红色"",
     *                     ""AttributeDetailValue"": ""R""
     *                 },
     *                 {
     *                     ""Attribute"": ""Size"",
     *                     ""AttributeName"": ""尺码"",
     *                     ""AttributeDetailName"": ""大码"",
     *                     ""AttributeDetailValue"": ""L""
     *                 },
     *                 {
     *                     ""Attribute"": ""Area"",
     *                     ""AttributeName"": ""地区"",
     *                     ""AttributeDetailName"": ""中国"",
     *                     ""AttributeDetailValue"": ""C""
     *                 }
     *             ]
     *         }
     *     ]
     * }
     *
     */

    /**
     * 获取信息的唯一标识码(条码号 或 滚轮载具号 或 其他芯片号	)
     */
    private String ExternalId;

    /**
     * 自定义标签码(同ExternalId)
     */
    private String TagCustomCode;

    /**
     * 订单号
     */
    private String OrderCode;

    /**
     * 批号
     */
    private String BatchCode;

    /**
     * 绑定数量
     */
    private Integer BindingQuantity;

    /**
     * 标签属性列表
     */
    private List<TagAttribute> TagAttributeList;

    /**
     * 推送时间
     */
    private String RequestTime;

}
