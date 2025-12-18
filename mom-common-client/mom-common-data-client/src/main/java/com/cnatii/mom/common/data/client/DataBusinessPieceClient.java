package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataBusinessPieceClientFallback;
import com.cnatii.mom.common.data.dto.add.DataBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.query.DataBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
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
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/businessPiece", contextId = "DataBusinessPieceClient", fallback = DataBusinessPieceClientFallback.class)
public interface DataBusinessPieceClient {

    /**
     * 新增
     *
     * @param addDto 查询dto
     * @return 业务系列信息详情
     */
    @PostMapping(value = "/add")
    String add(@RequestBody DataBusinessPieceAddDto addDto);

    /**
     * 根据条件查询业务板块信息
     *
     * @param queryDto 查询dto
     * @return 业务板块详情
     */
    @PostMapping(value = "/queryByModel")
    DataBusinessPieceViewDto queryByModel(@RequestBody DataBusinessPieceQueryDto queryDto);

    /**
     * 根据id查询业务板块信息
     *
     * @param id 业务板块id
     * @return 业务板块信息详情
     */
    @GetMapping(value = "/queryById")
    DataBusinessPieceViewDto queryById(@RequestParam("id") String id);

    /**
     * 查询业务系列列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataBusinessPieceViewDto }>
     */
    @PostMapping(value = "/queryList")
    List<DataBusinessPieceViewDto> queryList(@RequestBody DataBusinessPieceQueryDto queryDto);
}
