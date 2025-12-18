package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.InstructFormRelationClient;
import com.cnatii.mom.common.crop.dto.add.InstructFormRelationAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 裁剪床次报工记录表
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@Component
public class InstructFormRelationClientFallback implements InstructFormRelationClient {

    @Override
    public List<InstructFormRelationViewDto> queryList(InstructFormRelationQueryDto queryInstructFormRelationDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean addBatch(List<InstructFormRelationAddDto> addInstructFormRelationDtoList) {
        throw new RuntimeException("访问接口异常");
    }
}
