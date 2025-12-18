package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.QualityTestTypeClient;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestTypeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 质检分类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Component
public class QualityTestTypeClientFallback implements QualityTestTypeClient {

    @Override
    public List<QualityTestTypeViewDto> queryList(QualityTestTypeQueryDto qualityTestTypeQueryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
