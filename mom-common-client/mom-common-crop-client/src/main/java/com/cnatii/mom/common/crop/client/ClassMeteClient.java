package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.ClassMeteClientFallback;
import com.cnatii.mom.common.crop.dto.add.ClassMeteAddDto;
import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁剪班组分配 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/classMete", contextId = "ClassMeteClient", fallback = ClassMeteClientFallback.class)
public interface ClassMeteClient {

    /**
     * 新增班组分配
     *
     * @param list 新增数据
     * @return {@link Boolean}
     */
    @PostMapping(value = "/create/batch")
    Boolean batchAdd(@RequestBody List<ClassMeteAddDto> list);

    /**
     * 根据裁剪id删除
     *
     * @param cropPlanId 裁剪id
     * @return {@link Boolean}
     */
    @DeleteMapping(value = "/del/{cropPlanId}")
    Boolean delByCropPlanId(@PathVariable("cropPlanId") String cropPlanId);

    @GetMapping(value = "/query/{cropPlanId}")
    ClassMeteViewDto queryByCropPlanId(@PathVariable("cropPlanId") String cropPlanId);

    /**
     *  查询列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link ClassMeteViewDto }>
     */
    @PostMapping(value = "/queryList")
    List<ClassMeteViewDto> queryList(@RequestBody ClassMeteQueryDto queryDto);

}
