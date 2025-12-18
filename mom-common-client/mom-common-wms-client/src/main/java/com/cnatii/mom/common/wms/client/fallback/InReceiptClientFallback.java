package com.cnatii.mom.common.wms.client.fallback;

import com.cnatii.mom.common.wms.client.InReceiptClient;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * WMS入库单主表
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@Component
public class InReceiptClientFallback implements InReceiptClient {

    @Override
    public List<InReceiptViewDto> queryList(InReceiptQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public PageInfo<InReceiptViewDto> queryInReceiptPage(InReceiptQueryDto queryInReceiptDto) {
        throw new RuntimeException();
    }
}
