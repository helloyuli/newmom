package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

/**
 * 工艺路线同步sap三方接口参数类
 *
 * @author zyj
 * @date 2025/07/17
 */
@Data
public class ThirdSapSyncProcessRouteParam {

    /**
     * 抬头
     */
    @JSONField(name = "CHECKBOX")
    private String checkBox;

    /**
     * 工艺线路明细
     */
    @JSONField(name = "ITEM")
    private List<ThirdSapSyncProcessRouteItemParam> item;
}
