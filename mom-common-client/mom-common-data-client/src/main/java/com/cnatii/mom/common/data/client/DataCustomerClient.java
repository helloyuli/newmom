package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataCustomerClientFallback;
import com.cnatii.mom.common.data.dto.add.DataSapSyncDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 客商档案 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/customer", contextId = "DataCustomerClient", fallback = DataCustomerClientFallback.class)
public interface DataCustomerClient {
    /**
     * 同步SAP数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncSap")
    Boolean syncSap(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody DataSapSyncDto param);

    /**
     * 根据id查询客商档案信息
     *
     * @param id 客商档案id
     * @return 客商档案详情
     */
    @GetMapping(value = "/queryById")
    DataCustomerViewDto queryById(@RequestParam("id") String id);

    /**
     * 根据条件查询客商信息
     *
     * @param queryDto 查询dto
     * @return 客商详情
     */
    @PostMapping(value = "/queryByModel")
    DataCustomerViewDto queryByModel(@RequestBody DataCustomerQueryDto queryDto);

    /**
     * 根据条件查询列表
     *
     * @param queryDto 查询dto
     * @return 返回列表
     */
    @PostMapping("/queryList")
    List<DataCustomerViewDto> queryList(@RequestBody DataCustomerQueryDto queryDto);


    /**
     * 通过主键列表获得
     *
     * @param ids ids
     * @return {@link List}<{@link DataCustomerViewDto}>
     */
    @PostMapping("/queryMapByIds")
    Map<String, DataCustomerViewDto> queryMapByIds(@RequestBody List<String> ids);
}
