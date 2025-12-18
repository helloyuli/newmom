package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelClientFallback;
import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ZZMesSyncParam;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.other.ModelConditionDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式基础信息 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productModel", contextId = "ProductModelClient", fallback = ProductModelClientFallback.class)
public interface ProductModelClient {

    /**
     * 同步赞助MES
     */
    @PostMapping(value = "/syncByZZMes")
    String syncByZZMes(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody ZZMesSyncParam queryDto);


    /**
     * 查询所有款式集合
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    @PostMapping(value = "/all-model")
    List<ModelViewDto> queryAllModelList(@RequestBody ModelQueryDto queryDto);

    /**
     * 按照条件查询款式集合
     *
     * @param queryDto 查询dto
     * @return 款式集合
     */
    @PostMapping("/queryModelConditionList")
    ModelConditionDto queryModelConditionList(@RequestBody ModelViewDto queryDto);

    /**
     * 通过主键查询款式信息
     *
     * @param id id
     * @return {@link ModelViewDto}
     */
    @GetMapping(value = "/queryById/{id}")
    ModelViewDto queryById(@PathVariable("id") String id);

    /**
     * 通过code查询款式信息
     *
     * @param code
     * @return {@link ModelViewDto}
     */
    @GetMapping(value = "/queryByCode/{code}")
    ModelViewDto queryByCode(@PathVariable("code") String code);

    /**
     * 创建款式
     * @param addDto
     * @return
     */
    @PostMapping("/create")
    boolean create(@RequestBody ModelAddDto addDto);

    /**
     * 根据条件查询款式列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    @PostMapping("/queryList")
    List<ModelViewDto> queryList(@RequestBody ModelQueryDto queryDto);
    /**
     * 根据条件查询款式列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    @PostMapping("/queryIdList")
    List<String> queryIdList(@RequestBody ModelQueryDto queryDto);
    /**
     * 分页查询款式数据
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/page")
    PageInfo<ModelViewDto> page(@RequestBody ModelQueryDto queryDto);

    /**
     * 分页查询款式数据
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/page")
    PageInfo<ModelViewDto> page(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody ModelQueryDto queryDto);

    /**
     * 更新款式数据
     *
     * @param modifyDto
     */
    @PostMapping("/update")
    Boolean update(@RequestBody ModelModifyDto modifyDto);

    /**
     * 配套统计分页(其他方法别乱调用，这边会关联订单)
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/statisticsPage")
    PageInfo<ModelViewDto> statisticsPage(@RequestBody ModelQueryDto queryDto);

    /**
     * 批量更新款式数据
     *
     * @param modifyDtos
     */
    @PostMapping("/updateBatch")
    Boolean updateBatch(@RequestBody List<ModelModifyDto> modifyDtos);

    /**
     * 分页查询款式分页
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelViewDto }>
     */
    @PostMapping("/queryModelPage")
    PageInfo<ModelViewDto> queryModelPage(@RequestBody ModelQueryDto queryDto);

    /**
     * 查询模型简单列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelViewDto }>
     */
    @PostMapping("/queryModelSimpleList")
    List<ModelViewDto> queryModelSimpleList(@RequestBody ModelQueryDto queryDto);
}
