package com.cnatii.mom.report.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 主页查询条件对象
 *
 * @author WangY
 * @date 2024/09/09
 */
@Data
public class HomePageQueryVo {

    @Schema(description = "季度")
    private String quarterCode;

    @Schema(description = "课室")
    private Integer classRoomCode;

}
