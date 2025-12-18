package com.cnatii.mom.common.wms.client.fallback;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.wms.client.OutReceiptClient;
import com.cnatii.mom.common.wms.dto.query.OutReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * WMS出库单
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Component
public class OutReceiptClientFallback implements OutReceiptClient {

    @Override
    public void outReceiptScheduledTasks() {
        throw new ServiceException("调用WMS出库单服务出错，请检查服务是否正常");
    }

    @Override
    public List<OutReceiptViewDto> queryList(OutReceiptQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public PageInfo<OutReceiptViewDto> queryOutReceiptPage(OutReceiptQueryDto queryOutReceiptDto) {
        throw new RuntimeException();
    }


}
