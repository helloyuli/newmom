package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdEScmQueryStyleRepeatDto implements Serializable {
    /**
     * 季度
     */
    @JSONField(name = "Season")
    private String Season;
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String Stage;
    /**
     * 款号
     */
    @JSONField(name = "StyleNo")
    private String StyleNo;

    /**
     * 品牌
     */
    @JSONField(name = "Brand")
    private String Brand;

    /**
     * 业务板块
     */
    @JSONField(name = "Business")
    private String Business;

//    /**
//     * 针梭织
//     */
//    @JSONField(name = "Woven")
//    private String Woven;
}
