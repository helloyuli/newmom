package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.QualityTestTypeClientFallback;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestTypeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * <p>
 * 质检分类 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/cropQualityTestType", contextId = "QualityTestTypeClient", fallback = QualityTestTypeClientFallback.class)
public interface QualityTestTypeClient {
    /**
     * 查询列表
     *
     * @param qualityTestTypeQueryDto 质量测试类型查询dto
     * @return {@link List }<{@link QualityTestTypeViewDto }>
     */
    @PostMapping("/queryList")
    List<QualityTestTypeViewDto> queryList(@RequestBody QualityTestTypeQueryDto qualityTestTypeQueryDto);
}
