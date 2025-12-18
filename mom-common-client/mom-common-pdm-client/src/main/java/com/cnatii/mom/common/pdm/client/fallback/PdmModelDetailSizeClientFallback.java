package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelDetailSizeClient;
import com.cnatii.mom.common.pdm.dto.add.ModelDetailSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailSizeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式细码表
 * </p>
 *
 * @author hcy
 * @since 2024-06-29
 */
@Component
public class PdmModelDetailSizeClientFallback implements PdmModelDetailSizeClient {

    @Override
    public Integer queryOrderCount(ModelDetailSizeQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ModelDetailSizeViewDto> queryList(ModelDetailSizeQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchAdd(List<ModelDetailSizeAddDto> addModelDetailSizeDtoList) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        throw new RuntimeException();
    }

    @Override
    public Boolean deleteByModelId(String modelId) {
        throw new RuntimeException();
    }

    @Override
    public Boolean updateBatchById(List<ModelDetailSizeViewDto> addModelDetailSizeDtoList) {
        throw new RuntimeException();
    }

    @Override
    public Boolean importUpdateDetailSize(ModelDetailSizeModifyDto modelDetailSizeModifyDto) {
        return false;
    }
}
