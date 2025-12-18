package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.MarkerPropArticleNoMergeClient;
import com.cnatii.mom.common.product.dto.query.MarkerPropArticleNoMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropArticleNoMergeViewDto;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 唛架配比货号合并裁剪主表
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
@Component
public class MarkerPropArticleNoMergeClientFallback implements MarkerPropArticleNoMergeClient {

    @Override
    public List<MarkerPropArticleNoMergeViewDto> queryList(MarkerPropArticleNoMergeQueryDto mergeQueryDto) {
        throw new RuntimeException();
    }

    @Override
    public MarkerPropArticleNoMergeViewDto queryOneModel(MarkerPropArticleNoMergeQueryDto mergeQueryDto) {
        throw new RuntimeException();
    }
}
