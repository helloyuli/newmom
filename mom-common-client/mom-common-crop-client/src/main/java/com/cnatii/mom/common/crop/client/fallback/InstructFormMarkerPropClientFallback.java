package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.InstructFormMarkerPropClient;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;


import java.util.List;

/**
 * <p>
 * 裁剪任务主表(布种)
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Component
public class InstructFormMarkerPropClientFallback implements InstructFormMarkerPropClient {


    @Override
    public List<InstructFormMarkerPropViewDto> queryList(InstructFormMarkerPropQueryDto queryDto) {
        return List.of();
    }

    @Override
    public Boolean delete(InstructFormMarkerPropModifyDto modifyDto) {
        return false;
    }

    @Override
    public Boolean batchAddByModel(@RequestBody InstructFormMarkerPropAddDto formMarkerPropAddDto) {
        throw new RuntimeException();
    }
}
