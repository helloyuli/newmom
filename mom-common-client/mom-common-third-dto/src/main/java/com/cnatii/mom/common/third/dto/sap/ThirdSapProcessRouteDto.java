package com.cnatii.mom.common.third.dto.sap;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;


/**
 * 获取sap工艺路线主数据-返回参数
 *
 * @author zyj
 * @date 2025/07/17
 */
@Data
public class ThirdSapProcessRouteDto {

    /**
     * 消息状态
     */
    @JSONField(name = "MSG_TYPE")
    private String msgType;

    /**
     * 消息文本
     */
    @JSONField(name = "MSG_TEXT")
    private String msgText;

    /**
     * 工厂
     */
    @JSONField(name = "WERKS")
    private String werks;

    /**
     * 货号
     */
    @JSONField(name = "MATNR")
    private String matnr;
}
