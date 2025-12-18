package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.CropSupermarketClientFallback;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/supermarket", contextId = "CropSupermarketClient", fallback = CropSupermarketClientFallback.class)
public interface CropSupermarketClient {

    /**
     * 裁片超市列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link CropSupermarketViewDto}>
     */
    @PostMapping("/queryList")
    List<CropSupermarketViewDto> queryList(@RequestBody CropSupermarketQueryDto queryDto);

    @PostMapping("/batchAddStore")
    Boolean batchAddStore(@RequestBody List<CropSupermarketAddDto> cropSupermarketAddDtos);

    @PostMapping("/deleteByModel")
    Boolean deleteByModel(@RequestBody CropSupermarketQueryDto cropSupermarketQueryDto);

    /**
     *  裁片批量出库
     *
     * @param modifyDtoList 修改参数
     */
    @PostMapping("/batchOutStock")
    void batchOutStock(@RequestBody List<CropSupermarketModifyDto> modifyDtoList);

    /**
     * 校验裁片是否入库
     */
    @PostMapping("/checkWarehouse")
    String checkWarehouse(@RequestBody List<CropSupermarketViewDto> viewDtoList);
}
