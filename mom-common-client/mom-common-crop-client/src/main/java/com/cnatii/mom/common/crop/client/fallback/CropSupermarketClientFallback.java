package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.CropSupermarketClient;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author csy
 * @since 2023-10-24
 */
@Component
public class CropSupermarketClientFallback implements CropSupermarketClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link CropSupermarketViewDto}>
     */
    @Override
    public List<CropSupermarketViewDto> queryList(CropSupermarketQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean batchAddStore(@RequestBody List<CropSupermarketAddDto> cropSupermarketAddDtos){
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean deleteByModel(CropSupermarketQueryDto cropSupermarketQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void batchOutStock(List<CropSupermarketModifyDto> modifyDtoList) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public String checkWarehouse(List<CropSupermarketViewDto> viewDtoList) {
        throw new RuntimeException("访问接口异常");
    }
}