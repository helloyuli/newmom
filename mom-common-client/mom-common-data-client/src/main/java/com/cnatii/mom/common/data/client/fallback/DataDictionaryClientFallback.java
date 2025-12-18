package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataDictionaryClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 数据字典表
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataDictionaryClientFallback implements DataDictionaryClient {

    @Override
    public DataDictionaryViewDto queryByModel(DataDictionaryQueryDto dataDictionaryQueryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
