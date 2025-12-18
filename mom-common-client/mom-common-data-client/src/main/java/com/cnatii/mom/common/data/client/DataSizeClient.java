package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.fallback.DataSizeClientFallback;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 尺码表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/size", contextId = "DataSizeClient", fallback = DataSizeClientFallback.class)
public interface DataSizeClient {
    /**
     * 同步SAP数据
     */
    @PostMapping("/syncSap")
    void syncSap(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId);


    /**
     * 查询尺码列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataSizeViewDto}>
     */
    @PostMapping("/querySizeList")
    List<DataSizeViewDto> querySizeList(@RequestBody DataSizeQueryDto queryDto);


    /**
     * 通过主键列表获得
     *
     * @param ids ids
     * @return {@link List}<{@link DataSizeViewDto}>
     */
    @PostMapping("/queryMapByIds")
    Map<String, DataSizeViewDto> queryMapByIds(@RequestBody List<String> ids);


    /**
     * 按排序获取所有大小名称
     *
     * @return {@link List }<{@link String }>
     */
    @GetMapping(value = "/all-size/sort")
    List<String> getAllSizeNameBySort();

    @PostMapping("/queryTestList")
    List<DataSizeViewDto> queryTestList(@RequestHeader(GlobalConstants.THIRD_TENANT_ID)  String tenantId,
                                        @RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId,
                                        @RequestBody DataSizeQueryDto queryDto);

}
