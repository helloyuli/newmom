package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningStyleClassifyModifyDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningStyleClassifyQueryDto;
import com.cnatii.mom.common.product.dto.view.TeamPositioningStyleClassifyViewDto;
import com.cnatii.mom.product.entity.TeamPositioningStyleClassify;

import java.util.List;
import java.util.Map;

/**
 * 班组定位款式品类
 */
public interface TeamPositioningStyleClassifyBiz extends IService<TeamPositioningStyleClassify> {


    /**
     * 保存班组定位款式品类
     *
     * @param teamPositionId
     * @param styleClassifyList
     */
    void savePositioningStyleClassify(String teamPositionId, List<TeamPositioningStyleClassifyModifyDto> styleClassifyList);

    /**
     * 根据班组定位id查询班组定位款式品类
     *
     * @param teamPositioningIdList
     * @return
     */
    Map<String, List<TeamPositioningStyleClassifyViewDto>> queryMapByTeamPositioningIds(List<String> teamPositioningIdList);

    /**
     * 根据条件查询班组定位款式品类
     *
     * @param queryDto
     * @return
     */
    List<TeamPositioningStyleClassify> queryList(TeamPositioningStyleClassifyQueryDto queryDto);
}
