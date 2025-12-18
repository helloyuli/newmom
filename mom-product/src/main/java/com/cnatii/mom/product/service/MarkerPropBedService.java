package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;

import java.util.List;

/**
 * <p>
 * 唛架床次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface MarkerPropBedService {


    /**
     * 唛架床次列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link MarkerPropBedViewDto}>
     */
    List<MarkerPropBedViewDto> queryList(MarkerPropBedQueryDto queryDto);

}
