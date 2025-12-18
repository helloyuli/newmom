package com.cnatii.mom.common.lower.client;

import com.cnatii.mom.common.lower.client.fallback.LowerCodePageClientFallback;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 页面表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@FeignClient(value = "${application.lower.name}", path = "/remote/codePage", contextId = "LowerCodePageClient", fallback = LowerCodePageClientFallback.class)
public interface LowerCodePageClient {


    /**
     * 查询页面列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageViewDto}>
     */
    @PostMapping("/queryListHasSon")
    List<LowerCodePageViewDto> queryPageList(@RequestBody LowerCodePageQueryDto queryDto);

    /**
     * 查询页面按钮列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link LowerCodePageViewDto }>
     */
    @PostMapping(value = "/query/button")
    List<LowerCodePageViewDto> queryPageButtonList(@RequestBody LowerCodePageQueryDto queryDto);

}
