package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 人机排位任务同步接口
 *
 * @author WangY
 * @date 2023/11/27
 */
@Data
public class RankSyncPostVo {

    @Schema(description = "人机排位新增任务列表")
    private List<RankPostVo> addList;
}
