package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 人机排位完成对象
 *
 * @author WangY
 * @date 2024/01/22
 */
@Data
public class RankDoneVo {

    @Schema(description = "人机排位主键")
    private String id;

}
