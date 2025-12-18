package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelConfirmClient;
import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelConfirmQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelConfirmViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式确认状态
 * </p>
 *
 * @author hcy
 * @since 2024-06-27
 */
@Component
public class PdmModelConfirmClientFallback implements PdmModelConfirmClient {

    @Override
    public List<ModelConfirmViewDto> queryList(ModelConfirmQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public boolean save(ModelConfirmAddDto addDto) {
        throw new RuntimeException("访问接口异常");
    }
}
