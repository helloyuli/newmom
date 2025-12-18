package com.cnatii.mom.pdm.service.impl;


import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelConfirmBiz;
import com.cnatii.mom.pdm.service.ModelConfirmService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 款式确认状态 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-27
 */
@Service
@RequiredArgsConstructor
public class ModelConfirmServiceImpl implements ModelConfirmService {

    private final ProductModelClient productModelClient;
    private final ModelConfirmBiz biz;

    @Override
    public Boolean add(ModelConfirmAddDto addDto) {

        ModelViewDto modelViewDto = productModelClient.queryById(addDto.getModelId());
        addDto.setModelCode(modelViewDto.getModelCode());
        addDto.setConfirmStatus(Boolean.TRUE);

        return biz.add(addDto);
    }
}
