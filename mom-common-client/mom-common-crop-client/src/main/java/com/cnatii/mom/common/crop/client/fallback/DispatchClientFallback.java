package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.DispatchClient;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropMatingStatisticQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.crop.dto.view.MatingStatisticViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Component
public class DispatchClientFallback implements DispatchClient {

    @Override
    public List<MatingStatisticViewDto> matingStatistic(CropMatingStatisticQueryDto queryDto) {
        return null;
    }

    /**
     * 裁片外发列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link CropDispatchViewDto}>
     */
    @Override
    public List<CropDispatchViewDto> queryList(CropDispatchQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
