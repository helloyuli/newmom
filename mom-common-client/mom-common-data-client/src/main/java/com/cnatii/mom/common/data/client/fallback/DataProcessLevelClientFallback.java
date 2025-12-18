package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataProcessLevelClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 工序等级
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataProcessLevelClientFallback implements DataProcessLevelClient {

    @Override
    public List<DataProcessLevelViewDto> queryList(DataProcessLevelQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 查询模型
     *
     * @param queryDto 查询dto
     * @return {@link DataProcessLevelViewDto }
     */
    @Override
    public DataProcessLevelViewDto queryModel(DataProcessLevelQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 根据主键查询对应的数据
     *
     * @param id 身份证件
     * @return {@link DataProcessLevelViewDto }
     */
    @Override
    public DataProcessLevelViewDto queryById(String id) {
        throw new RuntimeException();
    }
}
