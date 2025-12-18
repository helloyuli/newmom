package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataDictionaryClientFallback;
import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 数据字典表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/dictionary", contextId = "DataDictionaryClient", fallback = DataDictionaryClientFallback.class)
public interface DataDictionaryClient {

    /**
     * 根据条件查询字典表
     *
     * @param queryDto 查询dto
     * @return 字典信息
     */
    @PostMapping(value = "queryByModel")
    DataDictionaryViewDto queryByModel(@RequestBody DataDictionaryQueryDto queryDto);
}
