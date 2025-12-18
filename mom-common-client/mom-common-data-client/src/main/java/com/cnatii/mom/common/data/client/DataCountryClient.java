package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataCountryClientFallback;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 国家 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/country", contextId = "DataCountryClient", fallback = DataCountryClientFallback.class)
public interface DataCountryClient {
    /**
     * 同步SAP数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncSap")
    Boolean syncSap(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId);

    /**
     * 根据id查询国家
     *
     * @param id
     * @return
     */
    @GetMapping("/queryById/{id}")
    DataCountryViewDto queryById(@PathVariable(value = "id") String id);

    /**
     * 根据条件查询国家
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<DataCountryViewDto> queryList(@RequestBody DataCountryQueryDto queryDto);

}
