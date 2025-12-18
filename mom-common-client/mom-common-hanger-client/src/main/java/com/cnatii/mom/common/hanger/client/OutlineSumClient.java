package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.OutlineSumClientFallback;
import com.cnatii.mom.common.hanger.dto.add.OutLineSumBatchModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OutlineSumQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OutlineSumViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 线外报工统计表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_outline_sum", contextId = "OutlineSumClient", fallback = OutlineSumClientFallback.class)
public interface OutlineSumClient {


    /**
     * 批量修改
     *
     * @param modifyDto 修改数据
     */
    @PostMapping("/batchModify")
    void batchModify(@RequestBody OutLineSumBatchModifyDto modifyDto);


    /**
     * 查询线外报工统计列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OutlineSumViewDto }>
     */
    @PostMapping("/queryList")
    List<OutlineSumViewDto> queryList(@RequestBody OutlineSumQueryDto queryDto);
}
