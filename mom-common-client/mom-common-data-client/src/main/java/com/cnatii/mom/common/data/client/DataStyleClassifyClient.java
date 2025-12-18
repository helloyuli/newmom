package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataStyleClassifyClientFallback;
import com.cnatii.mom.common.data.dto.add.DataStyleClassifyAddDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * <p>
 * 款式分类 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/styleClassify", contextId = "DataStyleClassifyClient", fallback = DataStyleClassifyClientFallback.class)
public interface DataStyleClassifyClient {

    /**
     * 根据id查询款式分类信息
     *
     * @param id 款式分类id
     * @return 式分类详情
     */
    @GetMapping(value = "/queryById")
    DataStyleClassifyViewDto queryById(@RequestParam("id") String id);

    /**
     * 根据条件查询款式分类信息
     *
     * @param queryDto 查询dto
     * @return 款式分类详情
     */
    @PostMapping(value = "/queryByModel")
    DataStyleClassifyViewDto queryByModel(@RequestBody DataStyleClassifyQueryDto queryDto);

    /**
     * @param addDto
     * @return
     */
    @PostMapping(value = "/add")
    String add(@RequestBody DataStyleClassifyAddDto addDto);

    /**
     * 查询款式分类列表
     *
     * @param queryDto 查询dto
     * @return 款分类列表
     */
    @PostMapping(value = "/queryList")
    List<DataStyleClassifyViewDto> queryList(@RequestBody DataStyleClassifyQueryDto queryDto);

}
