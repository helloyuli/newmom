package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.MarkerPropArticleNoMergeClientFallback;
import com.cnatii.mom.common.product.dto.query.MarkerPropArticleNoMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropArticleNoMergeViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 唛架配比货号合并裁剪主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_marker_prop_article_no_merge", contextId = "MarkerPropArticleNoMergeClient", fallback = MarkerPropArticleNoMergeClientFallback.class)
public interface MarkerPropArticleNoMergeClient {

    @PostMapping("/queryList")
    List<MarkerPropArticleNoMergeViewDto> queryList(@RequestBody MarkerPropArticleNoMergeQueryDto mergeQueryDto);

    @PostMapping("/queryOneModel")
    MarkerPropArticleNoMergeViewDto queryOneModel(@RequestBody MarkerPropArticleNoMergeQueryDto mergeQueryDto);
}
