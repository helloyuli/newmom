package com.cnatii.mom.wms.service.impl;


import com.cnatii.mom.common.wms.dto.add.StocktakingRecordsAddDto;
import com.cnatii.mom.common.wms.dto.query.StocktakingRecordsQueryDto;
import com.cnatii.mom.common.wms.dto.view.StocktakingRecordsViewDto;
import com.cnatii.mom.wms.biz.StocktakingRecordsBiz;
import com.cnatii.mom.wms.service.StocktakingRecordsService;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 盘点记录 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Service
@RequiredArgsConstructor
public class StocktakingRecordsServiceImpl implements StocktakingRecordsService {

    private final StocktakingRecordsBiz biz;


    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/14 14:39:23
     */
    @Override
    public Boolean add(StocktakingRecordsAddDto addDto) {

        if (addDto.getStockQuantity()!= null && addDto.getStocktakingQuantity() != null){
            if (addDto.getStockQuantity().compareTo(addDto.getStocktakingQuantity())<0){
                addDto.setStocktakingType(1);
            }else if (addDto.getStockQuantity().compareTo(addDto.getStocktakingQuantity())>0){
                addDto.setStocktakingType(2);
            }
        }

        biz.add(addDto);

        return Boolean.TRUE;
    }

    /**
     * 查询盘点记录页面
     *
     * @param queryStocktakingRecordsDto 查询盘点记录dto
     * @return {@link PageInfo }<{@link StocktakingRecordsViewDto }>
     * @author lifuhao
     * @date 2024/10/14 14:48:40
     */
    @Override
    public PageInfo<StocktakingRecordsViewDto> queryStocktakingRecordsPage(StocktakingRecordsQueryDto queryStocktakingRecordsDto) {
        PageInfo<StocktakingRecordsViewDto> stocktakingRecordsViewDtoPageInfo = biz.queryStocktakingRecordsPage(queryStocktakingRecordsDto);

        if (stocktakingRecordsViewDtoPageInfo == null){
            return null;
        }
        List<StocktakingRecordsViewDto> stocktakingRecordsViewDtoList = stocktakingRecordsViewDtoPageInfo.getList();
        for (StocktakingRecordsViewDto stocktakingRecordsViewDto : stocktakingRecordsViewDtoList) {
            if (stocktakingRecordsViewDto.getStocktakingType() != null){
                if (stocktakingRecordsViewDto.getStocktakingType() == 1){
                    stocktakingRecordsViewDto.setStocktakingTypeName("盘盈");
                }else if (stocktakingRecordsViewDto.getStocktakingType() == 2) {
                    stocktakingRecordsViewDto.setStocktakingTypeName("盘亏");
                }
            }
        }
        return stocktakingRecordsViewDtoPageInfo;
    }
}
