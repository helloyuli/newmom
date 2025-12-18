package com.cnatii.mom.product.service;

import com.cnatii.mom.product.dto.view.LineUsageProcessItemListViewDto;
import com.cnatii.mom.product.vo.input.LineUsageProcessItemListPostVo;
import com.cnatii.mom.product.vo.query.LineUsageProcessItemListQueryVo;

import java.util.List;

/**
 * <p>
 * 线用量工序明细 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
public interface LineUsageProcessItemService {

    List<LineUsageProcessItemListViewDto> verifyAndConvert(List<LineUsageProcessItemListPostVo> convertPostVo);

    Boolean saveItemList(List<LineUsageProcessItemListPostVo> saveVoList);

    List<LineUsageProcessItemListViewDto> queryItemList(LineUsageProcessItemListQueryVo queryLineUsageProcessItemDto);
}
