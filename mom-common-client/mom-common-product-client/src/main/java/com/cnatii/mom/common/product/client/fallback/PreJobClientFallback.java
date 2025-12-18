package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.PreJobClient;
import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 产前任务
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Component
public class PreJobClientFallback implements PreJobClient {

    @Override
    public List<PreJobViewDto> queryList(PreJobQueryDto queryDto) {
        throw new RuntimeException("调用远程接口异常");
    }

    @Override
    public Boolean updatePreJobStatus(PreJobModifyDto modifyDto) {
        throw new RuntimeException();
    }
}
