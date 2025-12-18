package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.MarkerPropBedClient;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 唛架床次表
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Component
public class MarkerPropBedClientFallback implements MarkerPropBedClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询参数
     * @return java.util.List<com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto>
     */
    @Override
    public List<MarkerPropBedViewDto> queryList(MarkerPropBedQueryDto queryDto) {
        return List.of();
    }

    /**
     * 修改推送状态
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updatePushPushStatus(MarkerPropBedModifyDto modifyDto) {
        return true;
    }

    @Override
    public String splitFormBed(MarkerPropBedModifyDto modifyDto) {
        throw new RuntimeException();
    }

    @Override
    public MarkerPropViewDto mergeMarkerPropFormBed(MarkerPropBedModifyDto modifyDto) {
        throw new RuntimeException();
    }

    /**
     * 拆分拉布剩余层数，新增床次
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean deleteAndDeductBedStorey(MarkerPropBedModifyDto modifyDto) {
        throw new RuntimeException();
    }

    @Override
    public Integer incrementalBedCode(MarkerPropBedQueryDto bedQueryDto) {
        throw new RuntimeException();
    }
}
