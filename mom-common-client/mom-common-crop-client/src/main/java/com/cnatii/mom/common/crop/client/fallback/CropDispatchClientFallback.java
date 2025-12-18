package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.CropDispatchClient;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 裁片收发
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@Component
public class CropDispatchClientFallback implements CropDispatchClient {

    @Override
    public List<CropDispatchViewDto> queryList(CropDispatchQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
