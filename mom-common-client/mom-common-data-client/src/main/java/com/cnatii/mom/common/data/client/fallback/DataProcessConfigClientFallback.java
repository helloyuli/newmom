package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataProcessConfigClient;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 流程配置表
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Component
public class DataProcessConfigClientFallback implements DataProcessConfigClient {

    @Override
    public List<ProcessConfigViewDto> queryList(ProcessConfigQueryDto queryDto) {
        throw new RuntimeException();
    }
}
