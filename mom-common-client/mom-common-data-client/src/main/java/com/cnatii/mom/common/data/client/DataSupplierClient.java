package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataSupplierClientFallback;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 供应商信息维护 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_supplier", contextId = "DataSupplierClient", fallback = DataSupplierClientFallback.class)
public interface DataSupplierClient {


    /**
     * 查询列表
     *
     * @param dataSupplierQueryDto 数据供应商查询dto
     * @return {@link List }<{@link DataSupplierViewDto }>
     * @author lifuhao
     * @date 2024/06/07 16:05:46
     */
    @GetMapping("/queryList")
    List<DataSupplierViewDto> queryList(@RequestBody DataSupplierQueryDto dataSupplierQueryDto);


}
