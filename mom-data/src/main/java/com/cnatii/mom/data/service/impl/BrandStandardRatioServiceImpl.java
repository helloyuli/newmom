package com.cnatii.mom.data.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.BrandStandardRatioAddDto;
import com.cnatii.mom.common.data.dto.modify.BrandStandardRatioModifyDto;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.biz.BrandStandardRatioBiz;
import com.cnatii.mom.data.biz.WorkshopBiz;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.entity.BrandStandardRatio;
import com.cnatii.mom.data.entity.Workshop;
import com.cnatii.mom.data.mapper.BrandStandardRatioMapper;
import com.cnatii.mom.data.service.BrandStandardRatioService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 品牌订单标准比例表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@Service
@RequiredArgsConstructor
public class BrandStandardRatioServiceImpl implements BrandStandardRatioService {
    @Resource
    private BrandStandardRatioBiz biz;

    @Resource
    private BrandBiz brandBiz;

    @Resource
    private WorkshopBiz workshopBiz;

    /**
     * 新增品牌订单标准比例表
     *
     * @param addDto 新增品牌订单标准比例表参数
     * @return 新增品牌订单标准比例表结果
     */
    @Override
    public Boolean add(BrandStandardRatioAddDto addDto) {
        return biz.add(addDto);
    }

    /**
     * 同安-新增品牌订单标准比例表
     *
     * @param addDto 同安-新增品牌订单标准比例表参数
     * @return 同安-新增品牌订单标准比例表结果
     */
    @Override
    public Boolean taAdd(BrandStandardRatioAddDto addDto) {
        //根据品牌和工段查询数量范围是否已经存在
        List<BrandStandardRatio> list = biz.queryList(BrandStandardRatioQueryDto.builder()
                .brandId(addDto.getBrandId())
                .workshopId(addDto.getWorkshopId())
                .build());

        if (CollUtil.isNotEmpty(list)) {
            //比较品牌和工段是否已经在同一个数量范围内
            for (BrandStandardRatio brandStandardRatio : list) {
                if (brandStandardRatio.getMinOrderNum().compareTo(addDto.getMinOrderNum()) >= 0
                        && brandStandardRatio.getMinOrderNum().compareTo(addDto.getMaxOrderNum()) < 0) {
                    throw new ServiceException("该品牌和工段的“数量起”已存在范围包含内");
                }

                if (brandStandardRatio.getMaxOrderNum().compareTo(addDto.getMinOrderNum()) <= 0
                        && brandStandardRatio.getMaxOrderNum().compareTo(addDto.getMaxOrderNum()) >= 0) {
                    throw new ServiceException("该品牌和工段的“数量止”已存在范围包含内");
                }
            }
        }

        //查询品牌信息
        Brand brand = brandBiz.queryById(addDto.getBrandId());
        if (brand == null) {
            throw new ServiceException("品牌不存在");
        }
        addDto.setBrandName(brand.getBrandName());
        addDto.setBrandCode(brand.getBrandCode());

        //查询工段信息
        Workshop workshop = workshopBiz.queryById(addDto.getWorkshopId());
        if (workshop == null) {
            throw new ServiceException("工段不存在");
        }
        addDto.setWorkshopName(workshop.getName());
        addDto.setWorkshopCode(workshop.getCode());

        return biz.add(addDto);
    }

    /**
     * 根据ID查询信息
     *
     * @param id
     * @return
     */
    @Override
    public BrandStandardRatioViewDto queryById(String id) {
        BrandStandardRatio brandStandardRatio = biz.queryById(id);
        return BrandStandardRatioMapper.INSTANCE.entity2ViewDto(brandStandardRatio);
    }

    /**
     * 修改信息
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(BrandStandardRatioModifyDto modifyDto) {
        //根据品牌和工段查询数量范围是否已经存在
        List<BrandStandardRatio> list = biz.queryList(BrandStandardRatioQueryDto.builder()
                .brandId(modifyDto.getBrandId())
                .workshopId(modifyDto.getWorkshopId())
                .build());

        if (CollUtil.isNotEmpty(list)) {
            //比较品牌和工段是否已经在同一个数量范围内
            for (BrandStandardRatio brandStandardRatio : list) {
                if (brandStandardRatio.getMinOrderNum().compareTo(modifyDto.getMinOrderNum()) >= 0
                        && brandStandardRatio.getMinOrderNum().compareTo(modifyDto.getMaxOrderNum()) < 0) {
                    throw new ServiceException("该品牌和工段的“数量起”已存在范围包含内");
                }

                if (brandStandardRatio.getMaxOrderNum().compareTo(modifyDto.getMinOrderNum()) <= 0
                        && brandStandardRatio.getMaxOrderNum().compareTo(modifyDto.getMaxOrderNum()) >= 0) {
                    throw new ServiceException("该品牌和工段的“数量止”已存在范围包含内");
                }
            }
        }

        //查询品牌信息
        Brand brand = brandBiz.queryById(modifyDto.getBrandId());
        if (brand == null) {
            throw new ServiceException("品牌不存在");
        }
        modifyDto.setBrandName(brand.getBrandName());
        modifyDto.setBrandCode(brand.getBrandCode());

        //查询工段信息
        Workshop workshop = workshopBiz.queryById(modifyDto.getWorkshopId());
        if (workshop == null) {
            throw new ServiceException("工段不存在");
        }
        modifyDto.setWorkshopName(workshop.getName());
        modifyDto.setWorkshopCode(workshop.getCode());

        return biz.update(modifyDto);
    }

    /**
     * 根据条件查询品牌订单标准比例表列表
     *
     * @param queryBrandStandardRatioDto 查询条件
     * @return 品牌订单标准比例表列表
     */
    @Override
    public List<BrandStandardRatioViewDto> queryList(BrandStandardRatioQueryDto queryBrandStandardRatioDto) {
        List<BrandStandardRatio> brandStandardRatios = biz.queryList(queryBrandStandardRatioDto);
        return BrandStandardRatioMapper.INSTANCE.entityList2ViewDtoList(brandStandardRatios);
    }
}
