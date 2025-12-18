package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 销售订单同步SAP返回对象
 *
 * @author WangY
 * @date 2024/06/29
 */
@Data
public class ThirdSapSyncOrderLineDto {

    /**
     * 尺码
     */
    @JSONField(name = "SIZE")
    private String size;
    /**
     * 行号
     */
    @JSONField(name = "VBELP")
    private String vbelp;

}
