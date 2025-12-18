package com.cnatii.mom.product.service;


import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;

import java.util.List;

/**
 * <p>
 * 款式基础信息-关联尺码 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
public interface ModelSizeService {

    List<ModelSizeViewDto> queryList(ModelSizeQueryDto queryModelSizeDto);
}
