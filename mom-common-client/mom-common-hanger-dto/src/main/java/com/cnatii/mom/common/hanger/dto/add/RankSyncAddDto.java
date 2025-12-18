package com.cnatii.mom.common.hanger.dto.add;

import lombok.Data;

import java.util.List;

/**
 * 秩同步添加dto
 *
 * @author WangY
 * @date 2023/11/27
 */
@Data
public class RankSyncAddDto {

    /**
     * 人机排位新增任务列表
     * */
    private List<RankAddDto> addList;

}
