package com.cnatii.mom.lower.service;

import com.cnatii.mom.common.lower.dto.query.LowerCodePageSearchQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageSearchViewDto;

import java.util.List;

/**
 * <p>
 * 页面选项表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodePageSearchService {

    /**
     * 查询选项列表结果，并根据相应的规则整理数据
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageSearchViewDto}>
     */
    List<LowerCodePageSearchViewDto> querySearchList(LowerCodePageSearchQueryDto queryDto);

}
