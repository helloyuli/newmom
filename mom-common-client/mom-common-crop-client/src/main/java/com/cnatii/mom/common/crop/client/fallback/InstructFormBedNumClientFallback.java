package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.InstructFormBedNumClient;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedNumAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedNumModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedNumQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedNumViewDto;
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
public class InstructFormBedNumClientFallback implements InstructFormBedNumClient {

    @Override
    public List<InstructFormBedNumViewDto> queryList(InstructFormBedNumQueryDto formBedNumQueryDto) {
        throw new RuntimeException();
    }
}
