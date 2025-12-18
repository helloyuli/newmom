package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 工段表
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataWorkshopClientFallback implements DataWorkshopClient {

    @Override
    public DataWorkshopViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataWorkshopViewDto queryByCode(String code) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataWorkshopViewDto> queryList(DataWorkshopQueryDto queryWorkshopDto) {
        return null;
    }

    /**
     * 通过指定条件查询工段对象
     *
     * @param queryDto 查询dto
     * @return {@link DataWorkshopViewDto }
     */
    @Override
    public DataWorkshopViewDto queryModel(DataWorkshopQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
