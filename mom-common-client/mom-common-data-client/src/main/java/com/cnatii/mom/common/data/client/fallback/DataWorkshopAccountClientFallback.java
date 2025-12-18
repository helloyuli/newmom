package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataWorkshopAccountClient;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 工段用户关联表
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@Component
public class DataWorkshopAccountClientFallback implements DataWorkshopAccountClient {

    @Override
    public List<WorkshopAccountViewDto> queryList(WorkshopAccountQueryDto workshopAccountQueryDto) {
        return null;
    }
}
