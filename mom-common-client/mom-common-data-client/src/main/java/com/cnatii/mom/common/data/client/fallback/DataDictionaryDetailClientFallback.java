package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.add.DataDictionaryDetailAddDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 数据字典详情表
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataDictionaryDetailClientFallback implements DataDictionaryDetailClient {

    @Override
    public DataDictionaryDetailViewDto queryByModel(DataDictionaryDetailQueryDto dataDictionaryDetailQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataDictionaryDetailViewDto add(DataDictionaryDetailAddDto addDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataDictionaryViewDto> queryDict(DataDictionaryDetailQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataDictionaryDetailViewDto> queryList(DataDictionaryDetailQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataDictionaryDetailViewDto> queryList(String jobTenantId, DataDictionaryDetailQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
