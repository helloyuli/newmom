package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataProcessLibInfoDataClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLibInfoDataQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibInfoDataViewDto;
import org.springframework.stereotype.Component;

/**
 * 款式工序分析基础数据获取远程调用方法   回写类
 * 注:因为款式工序分析中用到基础数据的方法比较多,需要频繁的feign调用,因此为了性能,这里对基础数据进行一个统一的收集
 *
 * @author WangY
 * @date 2024/04/02
 */
@Component
public class DataProcessLibInfoDataClientFallback implements DataProcessLibInfoDataClient {


    /**
     * 获取信息数据
     *
     * @param queryDto 查询dto
     * @return {@link DataProcessLibInfoDataViewDto}
     */
    @Override
    public DataProcessLibInfoDataViewDto getInfoData(DataProcessLibInfoDataQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
