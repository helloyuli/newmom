package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ThirdEScmTransferSummaryQueryDto {
    /**
     * 品牌
     */
    @JSONField(name = "brand")
    private String brand;
    /**
     * 季度
     */
    @JSONField(name = "season")
    private String season;
}
