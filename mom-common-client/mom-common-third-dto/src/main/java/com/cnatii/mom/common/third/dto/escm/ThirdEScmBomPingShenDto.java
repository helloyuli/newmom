package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class ThirdEScmBomPingShenDto {
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String stage;
    /**
     * 意见
     */
    @JSONField(name = "View")
    private String view;
    /**
     * 评审日期
     */
    @JSONField(name = "ViewDate")
    private String viewDate;
    /**
     * 款号
     */
    @JSONField(name = "StyleNo")
    private String styleNo;
}
