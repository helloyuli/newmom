package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataBrandClientFallback;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 品牌表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/brand", contextId = "DataBrandClient", fallback = DataBrandClientFallback.class)
public interface DataBrandClient {
    /**
     * 同步SAP数据
     */
    @PostMapping("/syncSap")
    void syncSap(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId);

    /**
     * 根据id查询品牌信息
     *
     * @param id 品牌id
     * @return 品牌详情
     */
    @GetMapping(value = "/queryById")
    DataBrandViewDto queryById(@RequestParam("id") String id);

    /**
     * 根据条件查询品牌信息
     *
     * @param queryDto 查询dto
     * @return 品牌详情
     */
    @PostMapping(value = "/queryByModel")
    DataBrandViewDto queryByModel(@RequestBody DataBrandQueryDto queryDto);

    /**
     * 查询品牌列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataBrandViewDto }>
     */
    @PostMapping(value = "/queryList")
    List<DataBrandViewDto> queryList(@RequestBody DataBrandQueryDto queryDto);
}
