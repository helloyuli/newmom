package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.QualityTestProjectClientFallback;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * <p>
 * 检验项目 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/cropQualityTestProject", contextId = "QualityTestProjectClient", fallback = QualityTestProjectClientFallback.class)
public interface QualityTestProjectClient {
    /**
     * 根据ID查询对应的质检疵点内容
     *
     * @param id
     * @return
     */
    @GetMapping(value = "/queryById/{id}")
    QualityTestProjectViewDto queryById(@PathVariable("id") String id);

    /**
     * 根据类型代码查询质检信息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link QualityTestProjectViewDto }>
     */
    @PostMapping("/queryListByCode")
    List<QualityTestProjectViewDto> queryListByCode(@RequestBody QualityTestProjectQueryDto queryDto);
}
