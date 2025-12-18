package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.InstructFormCropSortClientFallback;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪顺序信息表 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_instruct_form_crop_sort", contextId = "InstructFormCropSortClient", fallback = InstructFormCropSortClientFallback.class)
public interface InstructFormCropSortClient {


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link InstructFormCropSortViewDto }>
     */
    @PostMapping("/queryList")
    public List<InstructFormCropSortViewDto> queryList(@RequestBody InstructFormCropSortQueryDto queryDto);

    /**
     * 页
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link InstructFormCropSortViewDto }>
     */
    @PostMapping("/page")
    PageInfo<InstructFormCropSortViewDto> page(@RequestBody InstructFormCropSortQueryDto queryDto);


    /**
     * 查询
     *
     * @param queryDto 查询dto
     * @return {@link InstructSettingSortViewDto }
     */
    @PostMapping("/queryCountry")
    public InstructSettingSortViewDto queryCountry(@RequestBody InstructFormCropSortQueryDto queryDto);

    /**
     * 通过款式主键查询各个款式的数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link InstructFormCropSortViewDto }>
     */
    @PostMapping("/querySumQualityByModelId")
    List<InstructFormCropSortViewDto> querySumQualityByModelId(@RequestBody InstructFormCropSortQueryDto queryDto);
}
