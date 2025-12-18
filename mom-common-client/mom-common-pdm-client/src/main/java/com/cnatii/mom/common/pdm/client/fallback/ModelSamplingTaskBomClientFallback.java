package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.ModelSamplingTaskBomClient;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskBomAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskBomViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 开发订单打样物料数据
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@Component
public class ModelSamplingTaskBomClientFallback implements ModelSamplingTaskBomClient {

    @Override
    public Boolean syncTaskBom(ModelSamplingTaskBomModifyDto modifyDto) {
        throw new RuntimeException();
    }
}
