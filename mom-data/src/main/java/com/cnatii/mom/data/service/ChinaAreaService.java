package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.view.DataChinaAreaViewDto;

import java.util.List;

/**
 * <p>
 * 中国城市四级信息表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-12
 */
public interface ChinaAreaService {


    /**
     * 查询省市区的树型结构数据
     *
     * @return {@link List}<{@link DataChinaAreaViewDto}>
     */
    List<DataChinaAreaViewDto> queryTree();

}
