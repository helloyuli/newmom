package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.data.dto.add.DataStyleClassifyAddDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式分类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataStyleClassifyClientFallback implements DataStyleClassifyClient {

    @Override
    public DataStyleClassifyViewDto queryById(String styleClassifyId) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataStyleClassifyViewDto queryByModel(DataStyleClassifyQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public String add(DataStyleClassifyAddDto addDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataStyleClassifyViewDto> queryList(DataStyleClassifyQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
