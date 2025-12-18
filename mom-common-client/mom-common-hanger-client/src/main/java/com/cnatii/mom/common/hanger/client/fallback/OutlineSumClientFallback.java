package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.OutlineSumClient;
import com.cnatii.mom.common.hanger.dto.add.OutLineSumBatchModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OutlineSumQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OutlineSumViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 线外报工统计表
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Component
public class OutlineSumClientFallback implements OutlineSumClient {

    /**
     * 批量修改
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void batchModify(OutLineSumBatchModifyDto modifyDto) {
        throw new RuntimeException();
    }

    /**
     * 查询线外报工统计列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OutlineSumViewDto }>
     */
    @Override
    public List<OutlineSumViewDto> queryList(OutlineSumQueryDto queryDto) {
        throw new RuntimeException();
    }
}
