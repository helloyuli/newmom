package com.cnatii.mom.common.wms.client.fallback;

import com.cnatii.mom.common.wms.client.QualityReceiptClient;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * WMS检验单
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Component
public class QualityReceiptClientFallback implements QualityReceiptClient {

    @Override
    public List<QualityReceiptViewDto> queryList(QualityReceiptQueryDto queryDto) {
        return new ArrayList<>();
    }
}
