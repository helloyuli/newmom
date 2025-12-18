package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataSupplierClient;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 供应商信息维护
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@Component
public class DataSupplierClientFallback implements DataSupplierClient {

    @Override
    public List<DataSupplierViewDto> queryList(DataSupplierQueryDto dataSupplierQueryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
