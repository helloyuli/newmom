package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.InstructCropClient;
import com.cnatii.mom.common.product.dto.add.InstructCropAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructCropModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructCropQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructCropViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 裁剪指令单主表
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Component
public class InstructCropClientFallback implements InstructCropClient {

    @Override
    public List<InstructCropViewDto> queryList(InstructCropQueryDto queryDto) {
        return List.of();
    }
}
