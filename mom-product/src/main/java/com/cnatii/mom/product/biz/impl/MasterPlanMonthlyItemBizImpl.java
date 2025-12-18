package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.MasterPlanMonthlyBiz;
import com.cnatii.mom.product.biz.MasterPlanMonthlyItemBiz;
import com.cnatii.mom.product.biz.MasterPlanMonthlyItemSizeBiz;
import com.cnatii.mom.product.dao.MasterPlanMonthlyItemDao;
import com.cnatii.mom.product.dto.add.MasterPlanMonthlyItemAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanMonthlyItemModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyItemQueryDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyItemSizeQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemListViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemViewDto;
import com.cnatii.mom.product.entity.MasterPlanMonthly;
import com.cnatii.mom.product.entity.MasterPlanMonthlyItem;
import com.cnatii.mom.product.entity.MasterPlanMonthlyItemSize;
import com.cnatii.mom.product.mapper.MasterPlanMonthlyItemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * <p>
 * 主计划-月度计划明细 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Service
public class MasterPlanMonthlyItemBizImpl extends ServiceImpl<MasterPlanMonthlyItemDao, MasterPlanMonthlyItem> implements MasterPlanMonthlyItemBiz {

    @Resource
    private MasterPlanMonthlyItemDao dao;

    @Resource
    private MasterPlanMonthlyBiz masterPlanMonthlyBiz;

    @Resource
    private MasterPlanMonthlyItemSizeBiz masterPlanMonthlyItemSizeBiz;


    /**
     * 新增主计划-月度计划明细信息
     *
     * @param addMasterPlanMonthlyItemDto 新增主计划-月度计划明细信息
     * @return 新增主计划-月度计划明细信息
     */
    @Override
    public Boolean add(MasterPlanMonthlyItemAddDto addMasterPlanMonthlyItemDto) {
        MasterPlanMonthlyItem info = MasterPlanMonthlyItemMapper.INSTANCE.addDto2Entity(addMasterPlanMonthlyItemDto);
        if (addMasterPlanMonthlyItemDto.getIsAutoFillSpecial() != null && addMasterPlanMonthlyItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setMasterPlanMonthlyId(StringUtils.defaultString(info.getMasterPlanMonthlyId()));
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
        info.setTeamId(StringUtils.defaultString(info.getTeamId()));
        info.setTeamName(StringUtils.defaultString(info.getTeamName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划-月度计划明细信息
     *
     * @param addMasterPlanMonthlyItemDtoList 批量新增主计划-月度计划明细信息
     * @return 批量新增主计划-月度计划明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanMonthlyItemAddDto> addMasterPlanMonthlyItemDtoList) {
        List<MasterPlanMonthlyItem> infoList = MasterPlanMonthlyItemMapper.INSTANCE.addDtoList2Entity(addMasterPlanMonthlyItemDtoList);
        if (addMasterPlanMonthlyItemDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanMonthlyItemDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MasterPlanMonthlyItem info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setMasterPlanMonthlyId(StringUtils.defaultString(info.getMasterPlanMonthlyId()));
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
            info.setTeamId(StringUtils.defaultString(info.getTeamId()));
            info.setTeamName(StringUtils.defaultString(info.getTeamName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划-月度计划明细信息
     *
     * @param modifyMasterPlanMonthlyItemDto 更新主计划-月度计划明细信息
     * @return 更新主计划-月度计划明细信息
     */
    @Override
    public Boolean update(MasterPlanMonthlyItemModifyDto modifyMasterPlanMonthlyItemDto) {
        MasterPlanMonthlyItem info = MasterPlanMonthlyItemMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanMonthlyItemDto);
        if (modifyMasterPlanMonthlyItemDto.getIsAutoFillSpecial() != null && modifyMasterPlanMonthlyItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanMonthlyItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanMonthlyItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划-月度计划明细信息
     *
     * @param id 主计划-月度计划明细Id
     * @return 删除主计划-月度计划明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanMonthlyItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanMonthlyItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划-月度计划明细 信息
     *
     * @param queryMasterPlanMonthlyItemDto 查询主计划-月度计划明细dto
     * @return 主计划-月度计划明细 信息
     */
    @Override
    public MasterPlanMonthlyItem queryByModel(MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto) {
        QueryWrapper<MasterPlanMonthlyItem> queryWrapper = buildQueryWrapper(queryMasterPlanMonthlyItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划-月度计划明细ID查询主计划-月度计划明细信息
     *
     * @param id 主计划-月度计划明细ID
     * @return 根据主计划-月度计划明细ID查询主计划-月度计划明细信息
     */
    @Override
    public MasterPlanMonthlyItem queryById(String id) {
        QueryWrapper<MasterPlanMonthlyItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanMonthlyItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划-月度计划明细列表（不分页）
     *
     * @param queryMasterPlanMonthlyItemDto 查询主计划-月度计划明细dto
     * @return 主计划-月度计划明细列表
     */
    @Override
    public List<MasterPlanMonthlyItem> queryList(MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto) {

        // 1、查询主计划-月度计划明细列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanMonthlyItemDto));
    }


    /**
     * 分页查询主计划-月度计划明细列表
     *
     * @param queryMasterPlanMonthlyItemDto 查询主计划-月度计划明细dto
     * @return 主计划-月度计划明细列表
     */
    @Override
    public PageInfo<MasterPlanMonthlyItemViewDto> queryMasterPlanMonthlyItemPage(MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto) {
        if (queryMasterPlanMonthlyItemDto.getIndex() != null && queryMasterPlanMonthlyItemDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanMonthlyItemDto.getIndex(), queryMasterPlanMonthlyItemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划-月度计划明细列表信息
        List<MasterPlanMonthlyItem> infoList = dao.queryMasterPlanMonthlyItemPage(queryMasterPlanMonthlyItemDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlanMonthlyItem> srcPageInfo = new PageInfo<>(infoList);

        return MasterPlanMonthlyItemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public PageInfo<MasterPlanMonthlyItemListViewDto> queryMasterPlanMonthlyItemListPage(MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto) {
        PageInfo<MasterPlanMonthlyItemViewDto> pageList = queryMasterPlanMonthlyItemPage(queryMasterPlanMonthlyItemDto);
        if (pageList == null || CollUtil.isEmpty(pageList.getList())) {
            return null;
        }

        List<MasterPlanMonthlyItemViewDto> monthlyItemViewList = pageList.getList();
        List<String> monthlyIdList = monthlyItemViewList.stream().map(MasterPlanMonthlyItemViewDto::getMasterPlanMonthlyId).distinct().toList();

        List<MasterPlanMonthly> monthlyList = masterPlanMonthlyBiz.listByIds(monthlyIdList);
        Map<String, MasterPlanMonthly> monthlyMap = Optional.ofNullable(monthlyList).orElseGet(List::of).stream()
                .collect(Collectors.toMap(MasterPlanMonthly::getId, v -> v));


        List<MasterPlanMonthlyItemListViewDto> resList = this.masterPlanMonthlyItemPageHandle(monthlyMap, monthlyItemViewList);

        PageInfo<MasterPlanMonthlyItemListViewDto> resPageInfo = MasterPlanMonthlyItemMapper.INSTANCE.viewDtoPage2ViewPage(pageList);
        resPageInfo.setList(resList);
        return resPageInfo;
    }

    private List<MasterPlanMonthlyItemListViewDto> masterPlanMonthlyItemPageHandle(Map<String, MasterPlanMonthly> monthlyMap, List<MasterPlanMonthlyItemViewDto> monthlyItemViewList) {
        if (CollUtil.isEmpty(monthlyItemViewList)) {
            return List.of();
        }

        List<String> monthlyItemIdList = monthlyItemViewList.stream().map(MasterPlanMonthlyItemViewDto::getId).toList();
        List<MasterPlanMonthlyItemSize> monthlyItemSizeList = masterPlanMonthlyItemSizeBiz.queryList(MasterPlanMonthlyItemSizeQueryDto.builder()
                .masterPlanMonthlyItemIdList(monthlyItemIdList)
                .build());
        Map<String, List<MasterPlanMonthlyItemSize>> monthlyItemSizeMap = Optional.ofNullable(monthlyItemSizeList).orElseGet(List::of)
                .stream().collect(Collectors.groupingBy(MasterPlanMonthlyItemSize::getMasterPlanMonthlyItemId));

        List<MasterPlanMonthlyItemListViewDto> resList = monthlyItemViewList.stream().map(viewDto -> {
            MasterPlanMonthly monthly = monthlyMap.get(viewDto.getMasterPlanMonthlyId());
            List<MasterPlanMonthlyItemSize> itemSizeList = monthlyItemSizeMap.getOrDefault(viewDto.getId(), List.of());
            return MasterPlanMonthlyItemListViewDto.builder()
                    .id(viewDto.getId())
                    .masterPlanMonthlyId(viewDto.getMasterPlanMonthlyId())
                    .teamName(viewDto.getTeamName())
                    .modelCode(viewDto.getModelCode())
                    .styleClassifyName(viewDto.getStyleClassifyName())
                    .planTotalOutput(monthly.getPlanTotalOutput())
                    .articleNo(viewDto.getArticleNo())
                    .countryCode(viewDto.getCountryCode())
                    .countryName(viewDto.getCountryName())
                    .deliveryTime(viewDto.getDeliveryTime())
                    .measuresDetail(StrUtil.join(",", itemSizeList.stream().map(a -> a.getMeasures() + "-" + a.getQuantity()).toList()))
                    .measuresQuantity(itemSizeList.stream().mapToInt(MasterPlanMonthlyItemSize::getQuantity).sum())
                    .totalQuantity(itemSizeList.stream().mapToInt(MasterPlanMonthlyItemSize::getQuantity).sum())
                    .planLaunchDate(viewDto.getPlanLaunchDate())
                    .planOfflineDate(viewDto.getPlanOfflineDate())
                    .build();
        }).toList();

        // 按生产订单号分组
        Map<String, List<MasterPlanMonthlyItemListViewDto>> groupMap = resList.stream().collect(Collectors.groupingBy(MasterPlanMonthlyItemListViewDto::getTeamName));

        for (Map.Entry<String, List<MasterPlanMonthlyItemListViewDto>> entry : groupMap.entrySet()) {
            List<MasterPlanMonthlyItemListViewDto> groupList = entry.getValue();
            int size = groupList.size();

            int totalMeasuresQuantity = groupList.stream().mapToInt(MasterPlanMonthlyItemListViewDto::getMeasuresQuantity).sum();
            // 为每组的第一条记录设置合并单元格配置和合计值
            if (!groupList.isEmpty()) {
                MasterPlanMonthlyItemListViewDto first = groupList.get(0);
                first.setTeamName_cellConfig(getCellConfig(size));
                first.setModelCode_cellConfig(getCellConfig(size));
                first.setStyleClassifyName_cellConfig(getCellConfig(size));
                first.setPlanTotalOutput_cellConfig(getCellConfig(size));
                first.setTotalQuantity(totalMeasuresQuantity);
                first.setTotalQuantity_cellConfig(getCellConfig(size));
            }

            // 为组内其他记录设置rowSpan为0和清空totalQuantity
            for (int i = 1; i < groupList.size(); i++) {
                MasterPlanMonthlyItemListViewDto current = groupList.get(i);
                current.setTeamName_cellConfig(getCellConfig(0));
                current.setModelCode_cellConfig(getCellConfig(0));
                current.setStyleClassifyName_cellConfig(getCellConfig(0));
                current.setPlanTotalOutput_cellConfig(getCellConfig(0));
                current.setTotalQuantity(0);
                current.setTotalQuantity_cellConfig(getCellConfig(0));
            }
        }
        return resList;
    }

    private Object getCellConfig(int rowSpan) {
        Map<String, Integer> config = new HashMap<>();
        config.put("rowSpan", rowSpan);
        return config;
    }


    /**
     * 组装查询主计划-月度计划明细条件信息
     *
     * @param queryMasterPlanMonthlyItemDto 查询主计划-月度计划明细dto
     * @return 查询主计划-月度计划明细条件
     */
    private QueryWrapper<MasterPlanMonthlyItem> buildQueryWrapper(MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanMonthlyItemDto);
    }
}