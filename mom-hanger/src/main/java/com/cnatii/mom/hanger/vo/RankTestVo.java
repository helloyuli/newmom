package com.cnatii.mom.hanger.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 测试接口
 *
 * @author WangY
 * @date 2023/11/28
 */
@Data
public class RankTestVo {

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号，如果当前条件不传，则默认生成所有货号的人机排位，人机排位记录存在重复性校验")
    private String articleNo;

    @Schema(description = "产线主键")
    private String lineId;

    @Schema(description = "初始化工序流状态，工序流已经有可以同步的地方了，这个状态已经没有作用了。")
    private Boolean initProcessFlag;


}
