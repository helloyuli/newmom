package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.MatingKittingProgressClient;
import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 配套齐套进度记录表
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@Component
public class MatingKittingProgressClientFallback implements MatingKittingProgressClient {

    @Override
    public Boolean batchAdd(List<MatingKittingProgressAddDto> batchAdd) {
        return false;
    }

    @Override
    public Boolean batchModifyOrderNum(List<MatingKittingProgressModifyDto> batchModify) {
        return false;
    }

    @Override
    public Boolean batchModifyNum(List<MatingKittingProgressModifyDto> batchModify) {
        return false;
    }

    @Override
    public List<MatingKittingProgressViewDto> queryList(MatingKittingProgressQueryDto queryDto) {
        throw new RuntimeException();
    }
}
