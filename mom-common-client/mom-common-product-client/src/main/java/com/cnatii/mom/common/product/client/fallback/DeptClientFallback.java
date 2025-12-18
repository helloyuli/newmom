package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.DeptMapClient;
import com.cnatii.mom.common.product.dto.view.DeptMapViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-21
 */
@Component
public class DeptClientFallback implements DeptMapClient {

    @Override
    public List<DeptMapViewDto> queryALL() {
        return null;
    }
}
