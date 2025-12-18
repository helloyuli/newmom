package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.InstructSettingSortClient;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 工作指令单裁款式设置
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Component
public class InstructSettingSortClientFallback implements InstructSettingSortClient {

    @Override
    public List<InstructSettingSortViewDto> queryList(InstructSettingSortQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
