package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataMaterialClassifyClientFallback;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 面辅料分类 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/materialClassify", contextId = "DataMaterialClassifyClient", fallback = DataMaterialClassifyClientFallback.class)
public interface DataMaterialClassifyClient {
    /**
     * 同步SAP数据
     */
    @PostMapping("/syncSap")
    void syncSap(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId);

    /**
     * 根据id查询面辅料分类信息
     *
     * @param id 面辅分类id
     * @return 面辅分类详情
     */
    @GetMapping(value = "/queryById")
    DataMaterialClassifyViewDto queryById(@RequestParam("id") String id);

    /**
     * 根据条件查询面辅料分类信息
     * <p>
     * <p>
     * queryDto 条件
     *
     * @param queryDto 查询dto
     * @return {@link DataMaterialClassifyViewDto }
     */
    @PostMapping(value = "/queryByModel")
    DataMaterialClassifyViewDto queryByModel(@RequestBody DataMaterialClassifyQueryDto queryDto);
}
