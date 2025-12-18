package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanTimesDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesDetailQueryDto;
import com.cnatii.mom.product.biz.CropPlanTimesDetailBiz;
import com.cnatii.mom.product.entity.CropPlanTimesDetail;
import com.cnatii.mom.product.service.CropPlanTimesDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪计划裁次详情表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Service
public class CropPlanTimesDetailServiceImpl implements CropPlanTimesDetailService {

    private final CropPlanTimesDetailBiz detailBiz;

    @Autowired
    public CropPlanTimesDetailServiceImpl(CropPlanTimesDetailBiz detailBiz) {
        this.detailBiz = detailBiz;
    }

    /**
     * 更新顺序号
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean update(ProductCropPlanTimesDetailModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getSortList())) {
            throw new ServiceException("请选择顺序号");
        }
        modifyDto.setSortNumber(modifyDto.getSortList().stream().map(String::valueOf).collect(Collectors.joining("/")));
        return detailBiz.update(modifyDto);
    }

    /**
     * 批量更新顺序号
     *
     * @param modifyDtoList 修改dto列表
     * @return {@link Boolean}
     */
    @Override
    public Boolean batchUpdateSortNumber(List<ProductCropPlanTimesDetailModifyDto> modifyDtoList) {
        if (CollUtil.isEmpty(modifyDtoList)) {
            return Boolean.TRUE;
        }
        List<String> cropInfoIdList = modifyDtoList.stream().map(ProductCropPlanTimesDetailModifyDto::getInstructFormCropInfoId).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isNotEmpty(cropInfoIdList)) {
            List<CropPlanTimesDetail> detailList = detailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().instructFormCropInfoIdList(cropInfoIdList).build());
            if (CollUtil.isNotEmpty(detailList)) {
                for (CropPlanTimesDetail cropPlanTimesDetail : detailList) {
                    for (ProductCropPlanTimesDetailModifyDto modifyDto : modifyDtoList) {
                        if (StrUtil.equals(cropPlanTimesDetail.getInstructFormCropInfoId(), modifyDto.getInstructFormCropInfoId())) {
                            cropPlanTimesDetail.setSortNumber(modifyDto.getSortNumber());
                        }
                    }
                }
                return detailBiz.updateBatchById(detailList);
            }
        }
        return Boolean.TRUE;
    }
}
