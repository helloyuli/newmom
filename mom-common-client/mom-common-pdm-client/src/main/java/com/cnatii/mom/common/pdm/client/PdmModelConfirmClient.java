package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelConfirmClientFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelConfirmQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelConfirmViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式确认状态 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_confirm", contextId = "PdmModelConfirmClient", fallback = PdmModelConfirmClientFallback.class)
public interface PdmModelConfirmClient {
    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelConfirmViewDto }>
     */
    @PostMapping("/queryList")
    List<ModelConfirmViewDto> queryList(@RequestBody ModelConfirmQueryDto queryDto);

    /**
     * 保存款式确认数据
     *
     * @param addDto
     * @return
     */
    @PostMapping("/save")
    boolean save(@RequestBody ModelConfirmAddDto addDto);
}
