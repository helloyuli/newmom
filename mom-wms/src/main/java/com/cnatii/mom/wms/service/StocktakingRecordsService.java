package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.StocktakingRecordsAddDto;
import com.cnatii.mom.common.wms.dto.modify.StocktakingRecordsModifyDto;
import com.cnatii.mom.common.wms.dto.query.StocktakingRecordsQueryDto;
import com.cnatii.mom.common.wms.dto.view.StocktakingRecordsViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 盘点记录 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
public interface StocktakingRecordsService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/14 14:39:16
     */
    Boolean add(StocktakingRecordsAddDto addDto);

    /**
     * 查询盘点记录页面
     *
     * @param queryStocktakingRecordsDto 查询盘点记录dto
     * @return {@link PageInfo }<{@link StocktakingRecordsViewDto }>
     * @author lifuhao
     * @date 2024/10/14 14:47:54
     */
    PageInfo<StocktakingRecordsViewDto> queryStocktakingRecordsPage(StocktakingRecordsQueryDto queryStocktakingRecordsDto);
}
