package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.query.SupermarketStockQueryDto;
import com.cnatii.mom.common.crop.dto.view.SupermarketStockViewDto;
import com.cnatii.mom.crop.entity.SupermarketStock;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 裁片库存表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
public interface SupermarketStockService {

    PageInfo<SupermarketStockViewDto> querySupermarketStockPage(SupermarketStockQueryDto querySupermarketStockDto);

    SupermarketStockViewDto queryById(String id);
}
