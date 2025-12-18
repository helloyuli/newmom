package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 获取大货成衣进度详情请求参数
 *
 * @author WangY
 * @date 2025/06/29
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ThirdEscmBulkGarmentProgressDetailQueryDto {

    @JSONField(name = "Season")
    private String Season;

    @JSONField(name = "Stage")
    private String Stage;

    @JSONField(name = "StyleNo")
    private String StyleNo;

    @JSONField(name = "ETime")
    private String ETime;
}
