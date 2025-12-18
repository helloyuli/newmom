package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataUnitClientFallback;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 计量单位 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/unit", contextId = "DataUnitClient", fallback = DataUnitClientFallback.class)
public interface DataUnitClient {
    /**
     * 同步SAP数据
     */
    @PostMapping("/syncSap")
    void syncSap(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId);

    /**
     * 查询计量单位列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataUnitViewDto}>
     */
    @PostMapping("/queryUnitList")
    List<DataUnitViewDto> queryUnitList(@RequestBody DataUnitQueryDto queryDto);


    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link DataUnitViewDto }
     */
    @GetMapping("/queryById/{id}")
    DataUnitViewDto queryById(@PathVariable("id") String id);

}
