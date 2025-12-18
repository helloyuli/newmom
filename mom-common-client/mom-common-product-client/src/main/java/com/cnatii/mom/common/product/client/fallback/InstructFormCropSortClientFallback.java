package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.InstructFormCropSortClient;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪顺序信息表
 * </p>
 *
 * @author fyname
 * @since 2023-10-19
 */
@Component
public class InstructFormCropSortClientFallback implements InstructFormCropSortClient {

    @Override
    public List<InstructFormCropSortViewDto> queryList(InstructFormCropSortQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public PageInfo<InstructFormCropSortViewDto> page(InstructFormCropSortQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }


    @Override
    public InstructSettingSortViewDto queryCountry(InstructFormCropSortQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 通过款式主键查询各个款式的数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link InstructFormCropSortViewDto }>
     */
    @Override
    public List<InstructFormCropSortViewDto> querySumQualityByModelId(InstructFormCropSortQueryDto queryDto) {
        throw new RuntimeException();
    }
}
