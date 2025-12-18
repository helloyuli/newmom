package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataProcessLibInfoDataClientFallback;
import com.cnatii.mom.common.data.dto.query.DataProcessLibInfoDataQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibInfoDataViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 款式工序分析基础数据获取远程调用方法
 * 注:因为款式工序分析中用到基础数据的方法比较多,需要频繁的feign调用,因此为了性能,这里对基础数据进行一个统一的收集
 *
 * @author WangY
 * @date 2024/04/02
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/processLibInfoData", contextId = "DataProcessLibInfoDataClient", fallback = DataProcessLibInfoDataClientFallback.class)
public interface DataProcessLibInfoDataClient {

    /**
     * 获取信息数据
     *
     * @param queryDto 查询dto
     * @return {@link DataProcessLibInfoDataViewDto}
     */
    @PostMapping("/queryInfo")
    DataProcessLibInfoDataViewDto getInfoData(@RequestBody DataProcessLibInfoDataQueryDto queryDto);
}
