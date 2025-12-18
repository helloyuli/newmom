package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.InspectClient;
import com.cnatii.mom.common.crop.dto.query.InspectQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 裁剪检验
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Component
public class InspectClientFallback implements InspectClient {

    @Override
    public List<InspectViewDto> queryList(InspectQueryDto queryDto) {
        return List.of();
    }
}
