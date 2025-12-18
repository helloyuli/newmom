package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.InstructFormBedClient;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 裁剪任务床次唛架
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Component
public class InstructFormBedClientFallback implements InstructFormBedClient {

    @Override
    public List<InstructFormBedViewDto> queryList(InstructFormBedQueryDto formBedQueryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean saveOrUpdateSync(InstructFormBedModifyDto bedModifyDto) {
        throw new RuntimeException();
    }
}
