package com.cnatii.mom.common.lower.client.fallback;

import com.cnatii.mom.common.lower.client.LowerCodePageClient;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 页面表
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Component
public class LowerCodePageClientFallback implements LowerCodePageClient {

    /**
     * 查询页面列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageViewDto}>
     */
    @Override
    public List<LowerCodePageViewDto> queryPageList(LowerCodePageQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<LowerCodePageViewDto> queryPageButtonList(LowerCodePageQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
