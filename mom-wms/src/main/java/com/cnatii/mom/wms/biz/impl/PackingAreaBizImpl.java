package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.enums.product.StandardCodeEnum;
import com.cnatii.mom.common.enums.wms.StockStatusEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.PackingAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.PackingAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.PackingAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.PackingAreaViewDto;
import com.cnatii.mom.wms.biz.PackingAreaBiz;
import com.cnatii.mom.wms.dao.PackingAreaDao;
import com.cnatii.mom.wms.entity.PackingArea;
import com.cnatii.mom.wms.mapper.PackingAreaMapper;
import com.cnatii.mom.wms.vo.output.PackingAreaReportGetVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 成品仓装箱区表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Service
public class PackingAreaBizImpl extends ServiceImpl<PackingAreaDao, PackingArea> implements PackingAreaBiz {

    private final PackingAreaDao dao;

    @Autowired(required = false)
    public PackingAreaBizImpl(PackingAreaDao dao) {
        this.dao = dao;
    }


    /**
     * 新增成品仓装箱区表信息
     *
     * @param addPackingAreaDto 新增成品仓装箱区表信息
     * @return 新增成品仓装箱区表信息
     */
    @Override
    public Boolean add(PackingAreaAddDto addPackingAreaDto) {
        PackingArea info = PackingAreaMapper.INSTANCE.addDto2Entity(addPackingAreaDto);
        if (addPackingAreaDto.getIsAutoFillSpecial() != null && addPackingAreaDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setCaseCodeStatus(StringUtils.defaultString(info.getCaseCodeStatus()));
        info.setPackingType(StringUtils.defaultString(info.getPackingType()));
        info.setCaseCode(StringUtils.defaultString(info.getCaseCode()));
        info.setPoNum(StringUtils.defaultString(info.getPoNum()));
        info.setRowNo(StringUtils.defaultString(info.getRowNo()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setBoxGauge(StringUtils.defaultString(info.getBoxGauge()));
        info.setClothingBarcode(StringUtils.defaultString(info.getClothingBarcode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增成品仓装箱区表信息
     *
     * @param addPackingAreaDtoList 批量新增成品仓装箱区表信息
     * @return 批量新增成品仓装箱区表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PackingAreaAddDto> addPackingAreaDtoList) {
        List<PackingArea> infoList = PackingAreaMapper.INSTANCE.addDtoList2Entity(addPackingAreaDtoList);
        if (addPackingAreaDtoList.get(0).getIsAutoFillSpecial() != null && addPackingAreaDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (PackingArea info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setCaseCodeStatus(StringUtils.defaultString(info.getCaseCodeStatus()));
            info.setPackingType(StringUtils.defaultString(info.getPackingType()));
            info.setCaseCode(StringUtils.defaultString(info.getCaseCode()));
            info.setPoNum(StringUtils.defaultString(info.getPoNum()));
            info.setRowNo(StringUtils.defaultString(info.getRowNo()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setBoxGauge(StringUtils.defaultString(info.getBoxGauge()));
            info.setClothingBarcode(StringUtils.defaultString(info.getClothingBarcode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新成品仓装箱区表信息
     *
     * @param modifyPackingAreaDto 更新成品仓装箱区表信息
     * @return 更新成品仓装箱区表信息
     */
    @Override
    public Boolean update(PackingAreaModifyDto modifyPackingAreaDto) {
        PackingArea info = PackingAreaMapper.INSTANCE.modifyDto2Entity(modifyPackingAreaDto);
        if (modifyPackingAreaDto.getIsAutoFillSpecial() != null && modifyPackingAreaDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PackingArea> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PackingArea::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除成品仓装箱区表信息
     *
     * @param id 成品仓装箱区表Id
     * @return 删除成品仓装箱区表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PackingArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PackingArea::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询成品仓装箱区表 信息
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表dto
     * @return 成品仓装箱区表 信息
     */
    @Override
    public PackingArea queryByModel(PackingAreaQueryDto queryPackingAreaDto) {
        QueryWrapper<PackingArea> queryWrapper = buildQueryWrapper(queryPackingAreaDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据成品仓装箱区表ID查询成品仓装箱区表信息
     *
     * @param id 成品仓装箱区表ID
     * @return 根据成品仓装箱区表ID查询成品仓装箱区表信息
     */
    @Override
    public PackingArea queryById(String id) {
        QueryWrapper<PackingArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PackingArea::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询成品仓装箱区表列表（不分页）
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表dto
     * @return 成品仓装箱区表列表
     */
    @Override
    public List<PackingArea> queryList(PackingAreaQueryDto queryPackingAreaDto) {

        // 1、查询成品仓装箱区表列表信息
        return dao.selectList(buildQueryWrapper(queryPackingAreaDto));
    }


    /**
     * 分页查询成品仓装箱区表列表
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表dto
     * @return 成品仓装箱区表列表
     */
    @Override
    public PageInfo<PackingAreaViewDto> queryPackingAreaPage(PackingAreaQueryDto queryPackingAreaDto) {
        if (queryPackingAreaDto.getIndex() != null && queryPackingAreaDto.getSize() != null) {
            PageHelper.startPage(queryPackingAreaDto.getIndex(), queryPackingAreaDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询成品仓装箱区表列表信息
        List<PackingArea> infoList = dao.selectList(buildQueryWrapper(queryPackingAreaDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PackingArea> srcPageInfo = new PageInfo<>(infoList);

        return PackingAreaMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     *  报表查询
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link PackingAreaViewDto }>
     */
    @Override
    public List<PackingArea> queryPackingAreaReportList(PackingAreaQueryDto queryDto) {
        List<String> columnList = List.of("model_id", "model_code", "article_no", "po_num", "row_no");
        QueryWrapper<PackingArea> queryWrapper = this.buildAreaQueryWrapper(queryDto);
        List<String> list = new ArrayList<>(columnList);
        list.add("sum(packing_quantity) as packing_quantity");
        list.add("count(*) as total_packing_quantity");
        queryWrapper.select(list);
        queryWrapper.groupBy(columnList);
        List<PackingArea> packingAreaList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(packingAreaList)) {
            return new ArrayList<>();
        }
        return packingAreaList;
    }

    /**
     *  报表查询
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link PackingAreaViewDto }>
     */
    @Override
    public PageInfo<PackingAreaViewDto> queryFinishReportPage(PackingAreaQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        QueryWrapper<PackingArea> areaQueryWrapper = buildAreaQueryWrapper(queryDto);

        List<PackingAreaViewDto> areaViewDtoList = dao.queryFinishReportPage(areaQueryWrapper);
        if (CollUtil.isEmpty(areaViewDtoList)) {
            return null;
        }

        return new PageInfo<>(areaViewDtoList);
    }


    /**
     * 组装查询成品仓装箱区表条件信息
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表dto
     * @return 查询成品仓装箱区表条件
     */
    private QueryWrapper<PackingArea> buildAreaQueryWrapper(PackingAreaQueryDto queryPackingAreaDto) {
        QueryWrapper<PackingArea> queryWrapper = new QueryWrapper<>();
        initDate(queryWrapper, queryPackingAreaDto);

        if (queryPackingAreaDto.getReceiptDate() != null) {
            queryWrapper.eq("receipt_date", queryPackingAreaDto.getReceiptDate());
        }
        if (queryPackingAreaDto.getShippingDate() != null) {
            queryWrapper.eq("shipping_date", queryPackingAreaDto.getShippingDate());
        }

        if (StrUtil.isNotBlank(queryPackingAreaDto.getLikeModelCode())) {
            queryWrapper.like("model_code", queryPackingAreaDto.getLikeModelCode());
        }

        if (StrUtil.isNotBlank(queryPackingAreaDto.getLikeArticleNo())) {
            queryWrapper.like("article_no", queryPackingAreaDto.getLikeArticleNo());
        }

        if (queryPackingAreaDto.getStockStatus() != null) {
            queryWrapper.eq("stock_status", queryPackingAreaDto.getStockStatus());
        }

        if (queryPackingAreaDto.getShippingStatus() != null) {
            queryWrapper.eq("shipping_status", queryPackingAreaDto.getShippingStatus());
        }
        return queryWrapper;
    }

    /**
     *  初始化时间
     *
     * @param queryWrapper 查询条件
     * @param queryPackingAreaDt 查询参数
     */
    private void initDate( QueryWrapper<PackingArea> queryWrapper, PackingAreaQueryDto queryPackingAreaDt) {
        List<String> receiptDateList = queryPackingAreaDt.getReceiptDateList();
        if (CollUtil.isNotEmpty(queryPackingAreaDt.getReceiptDateList()) && queryPackingAreaDt.getReceiptDateList().size() > 1) {
            queryWrapper.ge("receipt_date", receiptDateList.get(0));
            queryWrapper.le("receipt_date", receiptDateList.get(1));
        }
        List<String> shippingDateList = queryPackingAreaDt.getShippingDateList();
        if (CollUtil.isNotEmpty(queryPackingAreaDt.getShippingDateList()) && queryPackingAreaDt.getShippingDateList().size() > 1) {
            queryWrapper.ge("shipping_date", shippingDateList.get(0));
            queryWrapper.le("shipping_date", shippingDateList.get(1));
        }
    }


    /**
     * 组装查询成品仓装箱区表条件信息
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表dto
     * @return 查询成品仓装箱区表条件
     */
    private QueryWrapper<PackingArea> buildQueryWrapper(PackingAreaQueryDto queryPackingAreaDto) {
        QueryWrapper<PackingArea> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryPackingAreaDto);
        initDate(queryWrapper, queryPackingAreaDto);
        if (CollUtil.isNotEmpty(queryPackingAreaDto.getPackingDateList()) && queryPackingAreaDto.getPackingDateList().size() > 1) {
            queryWrapper.ge("packing_date", queryPackingAreaDto.getPackingDateList().get(0));
            queryWrapper.le("packing_date", queryPackingAreaDto.getPackingDateList().get(1));
        }
        return queryWrapper;
    }
}
