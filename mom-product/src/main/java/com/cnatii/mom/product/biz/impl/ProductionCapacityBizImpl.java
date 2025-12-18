package com.cnatii.mom.product.biz.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.ProductionCapacityBiz;
import com.cnatii.mom.product.dao.ProductionCapacityDao;
import com.cnatii.mom.product.dto.add.ProductionCapacityAddDto;
import com.cnatii.mom.product.dto.modify.ProductionCapacityModifyDto;
import com.cnatii.mom.product.dto.query.ProductionCapacityQueryDto;
import com.cnatii.mom.product.dto.view.ProductionCapacityViewDto;
import com.cnatii.mom.product.entity.ProductionCapacity;
import com.cnatii.mom.product.mapper.ProductionCapacityMapper;
import com.cnatii.mom.product.vo.input.poi.EasyPoiProductionCapacityViewDto;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 生产产能表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Service
public class ProductionCapacityBizImpl extends ServiceImpl<ProductionCapacityDao, ProductionCapacity> implements ProductionCapacityBiz {

    private final ProductionCapacityDao dao;

    @Autowired(required = false)
    public ProductionCapacityBizImpl(ProductionCapacityDao dao) {
        this.dao = dao;
    }


    /**
     * 新增生产产能表信息
     *
     * @param addProductionCapacityDto 新增生产产能表信息
     * @return 新增生产产能表信息
     */
    @Override
    public Boolean add(ProductionCapacityAddDto addProductionCapacityDto) {
        ProductionCapacity info = ProductionCapacityMapper.INSTANCE.addDto2Entity(addProductionCapacityDto);
        if (addProductionCapacityDto.getIsAutoFillSpecial() != null && addProductionCapacityDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setKnitWovenDictionaryDetailName(StringUtils.defaultString(info.getKnitWovenDictionaryDetailName()));
        info.setKnitWovenDictionaryDetailCode(StringUtils.defaultString(info.getKnitWovenDictionaryDetailCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增生产产能表信息
     *
     * @param addProductionCapacityDtoList 批量新增生产产能表信息
     * @return 批量新增生产产能表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProductionCapacityAddDto> addProductionCapacityDtoList) {
        List<ProductionCapacity> infoList = ProductionCapacityMapper.INSTANCE.addDtoList2Entity(addProductionCapacityDtoList);
        if (addProductionCapacityDtoList.get(0).getIsAutoFillSpecial() != null && addProductionCapacityDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ProductionCapacity info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setKnitWovenDictionaryDetailName(StringUtils.defaultString(info.getKnitWovenDictionaryDetailName()));
            info.setKnitWovenDictionaryDetailCode(StringUtils.defaultString(info.getKnitWovenDictionaryDetailCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新生产产能表信息
     *
     * @param modifyProductionCapacityDto 更新生产产能表信息
     * @return 更新生产产能表信息
     */
    @Override
    public Boolean update(ProductionCapacityModifyDto modifyProductionCapacityDto) {
        ProductionCapacity info = ProductionCapacityMapper.INSTANCE.modifyDto2Entity(modifyProductionCapacityDto);
        if (modifyProductionCapacityDto.getIsAutoFillSpecial() != null && modifyProductionCapacityDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ProductionCapacity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProductionCapacity::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除生产产能表信息
     *
     * @param id 生产产能表Id
     * @return 删除生产产能表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProductionCapacity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionCapacity::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询生产产能表 信息
     *
     * @param queryProductionCapacityDto 查询生产产能表dto
     * @return 生产产能表 信息
     */
    @Override
    public ProductionCapacity queryByModel(ProductionCapacityQueryDto queryProductionCapacityDto) {
        QueryWrapper<ProductionCapacity> queryWrapper = buildQueryWrapper(queryProductionCapacityDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据生产产能表ID查询生产产能表信息
     *
     * @param id 生产产能表ID
     * @return 根据生产产能表ID查询生产产能表信息
     */
    @Override
    public ProductionCapacity queryById(String id) {
        QueryWrapper<ProductionCapacity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionCapacity::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询生产产能表列表（不分页）
     *
     * @param queryProductionCapacityDto 查询生产产能表dto
     * @return 生产产能表列表
     */
    @Override
    public List<ProductionCapacity> queryList(ProductionCapacityQueryDto queryProductionCapacityDto) {

        // 1、查询生产产能表列表信息
        return dao.selectList(buildQueryWrapper(queryProductionCapacityDto));
    }


    /**
     * 分页查询生产产能表列表
     *
     * @param queryProductionCapacityDto 查询生产产能表dto
     * @return 生产产能表列表
     */
    @Override
    public PageInfo<ProductionCapacityViewDto> queryProductionCapacityPage(ProductionCapacityQueryDto queryProductionCapacityDto) {
        if (queryProductionCapacityDto.getIndex() != null && queryProductionCapacityDto.getSize() != null) {
            PageHelper.startPage(queryProductionCapacityDto.getIndex(), queryProductionCapacityDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询生产产能表列表信息
        List<ProductionCapacity> infoList = dao.selectList(buildQueryWrapper(queryProductionCapacityDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProductionCapacity> srcPageInfo = new PageInfo<>(infoList);

        return ProductionCapacityMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean updateProductionCapacity(ProductionCapacityModifyDto modifyDto) {
        ProductionCapacity info = ProductionCapacity.builder()
                .id(modifyDto.getId())
                .productionCapacity(modifyDto.getProductionCapacity())
                .build();
        VOUtil.fillUpdate(info);
        UpdateWrapper<ProductionCapacity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProductionCapacity::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void importExcel(MultipartFile file) {
        ImportParams params = new ImportParams();
        //起始的sheet
        params.setStartSheetIndex(0);
        //表头行数
        params.setTitleRows(0);
        //是否校验
        params.setNeedVerify(false);
        try {
            List<EasyPoiProductionCapacityViewDto> importList = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiProductionCapacityViewDto.class, params);
            if (CollUtil.isEmpty(importList)) {
                throw new CheckedException("导入生产产能数据为空！");
            }

            List<ProductionCapacity> productionCapacities = importList.stream().map(i -> ProductionCapacity.builder()
                            .id(i.getId())
                            .productionCapacity(i.getProductionCapacity())
                            .build())
                    .filter(i -> StrUtil.isNotBlank(i.getId()) && i.getProductionCapacity() != null)
                    .toList();

            if (CollUtil.isNotEmpty(productionCapacities)) {
                updateBatchById(productionCapacities);
            }
        } catch (Exception e) {
            throw new CheckedException("导入生产产能数据失败 : " + e.getMessage());
        }
    }

    @Override
    public void exportExcel(HttpServletResponse response, ProductionCapacityQueryDto queryDto) {
        List<String> idList = queryDto.getIdList();
        List<ProductionCapacityViewDto> exportDataList;
        if (CollUtil.isEmpty(idList)) {
            queryDto.setIndex(1);
            queryDto.setSize(10000);

            PageInfo<ProductionCapacityViewDto> pageInfo = queryProductionCapacityPage(queryDto);
            exportDataList = pageInfo != null ? pageInfo.getList() : new ArrayList<>();
        } else {
            // 根据idList查询数据
            PageInfo<ProductionCapacityViewDto> pageInfo = queryProductionCapacityPage(ProductionCapacityQueryDto.builder()
                    .idList(idList)
                    .index(1)
                    .size(idList.size())
                    .build());
            exportDataList = pageInfo != null ? pageInfo.getList() : new ArrayList<>();
        }

        if (CollUtil.isEmpty(exportDataList)) {
            throw new CheckedException("当前条件未查询到需要导出的生产产能");
        }

        // 转换为导出对象列表
        List<EasyPoiProductionCapacityViewDto> easyPoiOrderList = ProductionCapacityMapper.INSTANCE.viewList2EasyPoiViewList(exportDataList);

        try {

            String filename = "生产产能" + DateUtil.format(new Date(), DatePattern.PURE_DATETIME_PATTERN);
            ExcelUtil.exportExcel(easyPoiOrderList, filename, EasyPoiProductionCapacityViewDto.class, response);
        } catch (Exception e) {
            log.error("导出失败", e);
            throw new CheckedException("导出失败");
        }
    }

    /**
     * 组装查询生产产能表条件信息
     *
     * @param queryProductionCapacityDto 查询生产产能表dto
     * @return 查询生产产能表条件
     */
    private QueryWrapper<ProductionCapacity> buildQueryWrapper(ProductionCapacityQueryDto queryProductionCapacityDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProductionCapacityDto);
    }
}
