package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.query.CropSupermarketDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketDetailViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <p>
 * 裁片超市详情 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
public interface SupermarketDetailService {
    /**
     * 分页查询出入库明细
     *
     * @param queryDetailDto
     * @return
     */
    PageInfo<CropSupermarketDetailViewDto> querySupermarketDetailPage(CropSupermarketDetailQueryDto queryDetailDto);

    /**
     * 导出裁片超市详情
     * @param response
     * @param querySupermarketDetailDto
     */
    void exportXls(HttpServletResponse response, CropSupermarketDetailQueryDto querySupermarketDetailDto);
}
