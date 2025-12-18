package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataTopicClientFallback;
import com.cnatii.mom.common.data.dto.add.DataTopicAddDto;
import com.cnatii.mom.common.data.dto.query.DataTopicQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * <p>
 * 业务板块库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/topic", contextId = "DataTopicClient", fallback = DataTopicClientFallback.class)
public interface DataTopicClient {

    /**
     * 新增
     *
     * @param addDto
     * @return {@link DataTopicViewDto}
     */
    @PostMapping(value = "/add")
    String add(@RequestBody DataTopicAddDto addDto);

    /**
     * 根据id查询业务板块信息
     *
     * @param id 业务板块id
     * @return 业务板块详情
     */
    @GetMapping(value = "/queryById")
    DataTopicViewDto queryById(@RequestParam("id") String id);

    /**
     * 根据条件查询主题信息
     *
     * @param queryDto 查询dto
     * @return 主题详情
     */
    @PostMapping(value = "/queryByModel")
    DataTopicViewDto queryByModel(@RequestBody DataTopicQueryDto queryDto);

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataTopicViewDto }>
     */
    @PostMapping(value = "/queryList")
    List<DataTopicViewDto> queryList(@RequestBody DataTopicQueryDto queryDto);
}
