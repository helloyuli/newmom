package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.QualityTestProjectClient;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 检验项目
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Component
public class QualityTestProjectClientFallback implements QualityTestProjectClient {

    @Override
    public QualityTestProjectViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 根据类型代码查询质检信息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link QualityTestProjectViewDto }>
     */
    @Override
    public List<QualityTestProjectViewDto> queryListByCode(QualityTestProjectQueryDto queryDto) {
        throw new RuntimeException();
    }
}
