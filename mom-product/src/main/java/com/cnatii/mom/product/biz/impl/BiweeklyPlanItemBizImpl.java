package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.product.biz.BiweeklyPlanItemBiz;
import com.cnatii.mom.product.dao.BiweeklyPlanItemDao;
import com.cnatii.mom.product.entity.BiweeklyPlanItem;
import com.cnatii.mom.product.mapper.BiweeklyPlanItemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 双周计划明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Service
public class BiweeklyPlanItemBizImpl extends ServiceImpl<BiweeklyPlanItemDao, BiweeklyPlanItem> implements BiweeklyPlanItemBiz {

    private final BiweeklyPlanItemDao dao;

    @Autowired(required = false)
    public BiweeklyPlanItemBizImpl(BiweeklyPlanItemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增双周计划明细表信息
     *
     * @param addBiweeklyPlanItemDto 新增双周计划明细表信息
     * @return 新增双周计划明细表信息
     */
    @Override
    public Boolean add(BiweeklyPlanItemAddDto addBiweeklyPlanItemDto) {
        BiweeklyPlanItem info = BiweeklyPlanItemMapper.INSTANCE.addDto2Entity(addBiweeklyPlanItemDto);
        if (addBiweeklyPlanItemDto.getIsAutoFillSpecial() != null && addBiweeklyPlanItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addBiweeklyPlanItemDto.getIsAutoFill() != null && addBiweeklyPlanItemDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductBiweeklyPlanId(StringUtils.defaultString(info.getProductBiweeklyPlanId()));
        info.setProductInstructFormId(StringUtils.defaultString(info.getProductInstructFormId()));
        info.setInstructFormCropSortId(StringUtils.defaultString(info.getInstructFormCropSortId()));
        info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
        info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
        info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增双周计划明细表信息
     *
     * @param addBiweeklyPlanItemDtoList 批量新增双周计划明细表信息
     * @return 批量新增双周计划明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BiweeklyPlanItemAddDto> addBiweeklyPlanItemDtoList) {
        List<BiweeklyPlanItem> infoList = BiweeklyPlanItemMapper.INSTANCE.addDtoList2Entity(addBiweeklyPlanItemDtoList);
        if (addBiweeklyPlanItemDtoList.get(0).getIsAutoFill() != null && addBiweeklyPlanItemDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addBiweeklyPlanItemDtoList.get(0).getIsAutoFillSpecial() != null && addBiweeklyPlanItemDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (BiweeklyPlanItem info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductBiweeklyPlanId(StringUtils.defaultString(info.getProductBiweeklyPlanId()));
            info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
            info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
            info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新双周计划明细表信息
     *
     * @param modifyBiweeklyPlanItemDto 更新双周计划明细表信息
     * @return 更新双周计划明细表信息
     */
    @Override
    public Boolean update(BiweeklyPlanItemModifyDto modifyBiweeklyPlanItemDto) {
        BiweeklyPlanItem info = BiweeklyPlanItemMapper.INSTANCE.modifyDto2Entity(modifyBiweeklyPlanItemDto);
        if (modifyBiweeklyPlanItemDto.getIsAutoFillSpecial() != null && modifyBiweeklyPlanItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyBiweeklyPlanItemDto.getIsAutoFill() != null && modifyBiweeklyPlanItemDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<BiweeklyPlanItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BiweeklyPlanItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除双周计划明细表信息
     *
     * @param id 双周计划明细表Id
     * @return 删除双周计划明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BiweeklyPlanItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlanItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询双周计划明细表 信息
     *
     * @param queryBiweeklyPlanItemDto 查询双周计划明细表dto
     * @return 双周计划明细表 信息
     */
    @Override
    public BiweeklyPlanItem queryByModel(BiweeklyPlanItemQueryDto queryBiweeklyPlanItemDto) {
        QueryWrapper<BiweeklyPlanItem> queryWrapper = buildQueryWrapper(queryBiweeklyPlanItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据双周计划明细表ID查询双周计划明细表信息
     *
     * @param id 双周计划明细表ID
     * @return 根据双周计划明细表ID查询双周计划明细表信息
     */
    @Override
    public BiweeklyPlanItem queryById(String id) {
        QueryWrapper<BiweeklyPlanItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlanItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询双周计划明细表列表（不分页）
     *
     * @param queryBiweeklyPlanItemDto 查询双周计划明细表dto
     * @return 双周计划明细表列表
     */
    @Override
    public List<BiweeklyPlanItem> queryList(BiweeklyPlanItemQueryDto queryBiweeklyPlanItemDto) {

        // 1、查询双周计划明细表列表信息
        return dao.selectList(buildQueryWrapper(queryBiweeklyPlanItemDto));
    }

    /**
     * 查询统计数量
     *
     * @param queryBiweeklyPlanItemDto
     * @return
     */
    @Override
    public int count(BiweeklyPlanItemQueryDto queryBiweeklyPlanItemDto) {

        QueryWrapper<BiweeklyPlanItem> statisticQueryWrapper = getDeliveryStatisticQueryWrapper(queryBiweeklyPlanItemDto);
        statisticQueryWrapper.select("id");

        return dao.selectCount(statisticQueryWrapper).intValue();
    }


    /**
     * 分页查询双周计划明细表列表
     *
     * @param queryBiweeklyPlanItemDto 查询双周计划明细表dto
     * @return 双周计划明细表列表
     */
    @Override
    public PageInfo<BiweeklyPlanItemViewDto> queryBiweeklyPlanItemPage(BiweeklyPlanItemQueryDto queryBiweeklyPlanItemDto) {
        if (queryBiweeklyPlanItemDto.getIndex() != null && queryBiweeklyPlanItemDto.getSize() != null) {
            PageHelper.startPage(queryBiweeklyPlanItemDto.getIndex(), queryBiweeklyPlanItemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询双周计划明细表列表信息
        List<BiweeklyPlanItem> infoList = dao.selectList(buildQueryWrapper(queryBiweeklyPlanItemDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BiweeklyPlanItem> srcPageInfo = new PageInfo<>(infoList);

        return BiweeklyPlanItemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 配送表查询分页
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<BiweeklyPlanItem> deliveryStatisticPage(BiweeklyPlanItemQueryDto queryDto) {

        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }


        QueryWrapper<BiweeklyPlanItem> queryWrapper = getDeliveryStatisticQueryWrapper(queryDto);

        // 1、查询双周计划明细表列表信息
        List<BiweeklyPlanItem> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }


        return new PageInfo<>(infoList);

    }

    /**
     * 配送表、配套日计划查询分页条件
     *
     * @param queryDto
     * @return
     */
    private QueryWrapper<BiweeklyPlanItem> getDeliveryStatisticQueryWrapper(BiweeklyPlanItemQueryDto queryDto) {
        QueryWrapper<BiweeklyPlanItem> queryWrapper = new QueryWrapper<>();
        //组别
        if (StrUtil.isNotBlank(queryDto.getHangerLineId())) {
            queryWrapper.eq("hanger_line_id", queryDto.getHangerLineId());
        }
        if (CollUtil.isNotEmpty(queryDto.getHangerLineIdList())) {
            queryWrapper.in("hanger_line_id", queryDto.getHangerLineIdList());
        }
        //对应款
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.eq("model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getLikeModelCode())) {
            queryWrapper.like("model_code", queryDto.getLikeModelCode());
        }
        //顺序号
        if (queryDto.getSerialNumber() != null) {
            queryWrapper.eq("serial_number", queryDto.getSerialNumber());
        }
        if (CollUtil.isNotEmpty(queryDto.getSerialNumberList())) {
            queryWrapper.in("serial_number", queryDto.getSerialNumberList());
        }
        if (queryDto.getSerialNumber() != null) {
            queryWrapper.eq("serial_number", queryDto.getSerialNumber());
        }


        if (queryDto.getDeliveryStatus() != null) {
            queryWrapper.eq("delivery_status", queryDto.getDeliveryStatus());
        }
        if (StrUtil.isNotBlank(queryDto.getDeptId())) {
            queryWrapper.eq("dept_id", queryDto.getDeptId());
        }
        if (CollUtil.isNotEmpty(queryDto.getDeptIdList())) {
            queryWrapper.in("dept_id", queryDto.getDeptIdList());
        }
        //车间配送日期
        if (CollUtil.isNotEmpty(queryDto.getRealityDeliveryTimeList())) {
            queryWrapper.ge("reality_delivery_time", queryDto.getRealityDeliveryTimeList().get(0));
            queryWrapper.le("reality_delivery_time", queryDto.getRealityDeliveryTimeList().get(1));

        }
        //查询时间区间
        getPlantTimeQueryInterval(queryDto, queryWrapper);

        //排序按照计划日期、款号
        queryWrapper.orderByAsc("plant_time", "hanger_line_code", "model_code", "serial_number");
        return queryWrapper;
    }

    private static void getPlantTimeQueryInterval(BiweeklyPlanItemQueryDto queryDto, QueryWrapper<BiweeklyPlanItem> queryWrapper) {
        //配送表不按照时间查询
        if (queryDto.getStartPlantTime() != null || queryDto.getEndPlantTime() != null || queryDto.getPlantTime() != null) {
            //时间区间查询需要特殊处理，既要满足筛选时间，又要满足历史未处理数据
            queryWrapper.and(wrapper -> {

                if (queryDto.getStartPlantTime() != null || queryDto.getEndPlantTime() != null) {
                    if (queryDto.getStartPlantTime() != null || queryDto.getEndPlantTime() != null) {
                        //按照时间区间查询
                        wrapper.or(wrapper1 -> {
                            // 计划时间条件
                            if (queryDto.getStartPlantTime() != null) {
                                wrapper1.ge("plant_time", queryDto.getStartPlantTime());
                            }
                            if (queryDto.getEndPlantTime() != null) {
                                wrapper1.le("plant_time", queryDto.getEndPlantTime());
                            }
                        });
                    }


                    //查询默认时间
                    if (queryDto.getStartPlantTime() != null && queryDto.getDefaultPlantTimeStatus() != null && queryDto.getDefaultPlantTimeStatus()) {
                        //按照时间区间查询
                        wrapper.or(wrapper3 -> {
                            wrapper3.le("plant_time", queryDto.getStartPlantTime());
                            if (queryDto.getEndPlantTime() != null) {
                                wrapper3.ge("plant_time", queryDto.getEndPlantTime());
                            }
                            wrapper3.isNull("reality_delivery_time");

                        });
                    }
                }

                //未完成的日期时间
                if (queryDto.getPlantTime() != null) {
                    wrapper.or(wrapper2 -> {
                        // 计划时间条件
                        wrapper2.le("plant_time", queryDto.getPlantTime());
//                    wrapper2.eq("delivery_status",Boolean.FALSE);
                    });
                }
            });
        }
    }


    /**
     * 组装查询双周计划明细表条件信息
     *
     * @param queryBiweeklyPlanItemDto 查询双周计划明细表dto
     * @return 查询双周计划明细表条件
     */
    private QueryWrapper<BiweeklyPlanItem> buildQueryWrapper(BiweeklyPlanItemQueryDto queryBiweeklyPlanItemDto) {
        QueryWrapper<BiweeklyPlanItem> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryBiweeklyPlanItemDto);

        if (CollUtil.isNotEmpty(queryBiweeklyPlanItemDto.getSelectColumns())) {
            queryWrapper.select(queryBiweeklyPlanItemDto.getSelectColumns());
        }
        //车间配送日期
        if (CollUtil.isNotEmpty(queryBiweeklyPlanItemDto.getRealityDeliveryTimeList())) {
            queryWrapper.ge("reality_delivery_time", queryBiweeklyPlanItemDto.getRealityDeliveryTimeList().get(0));
            queryWrapper.le("reality_delivery_time", queryBiweeklyPlanItemDto.getRealityDeliveryTimeList().get(1));
        }
        if (queryBiweeklyPlanItemDto.getRealityDeliveryTimeisNotNull() != null && queryBiweeklyPlanItemDto.getRealityDeliveryTimeisNotNull()) {
            queryWrapper.isNotNull("reality_delivery_time");
        }
        //因为下面分组原因，这边排序就按照状态排序了
        if (queryBiweeklyPlanItemDto.getSortStatus() == null || queryBiweeklyPlanItemDto.getSortStatus()) {
            if (StrUtil.isBlank(queryBiweeklyPlanItemDto.getSortColumn())) {
                queryWrapper.orderByDesc("create_time");
            } else {
                List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryBiweeklyPlanItemDto.getSortColumn());
                if (CollUtil.isNotEmpty(commonSortDtoList)) {
                    for (CommonSortDto sortDto : commonSortDtoList) {
                        queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(queryBiweeklyPlanItemDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryBiweeklyPlanItemDto.getGroupByColumns());
        }


        return queryWrapper;
    }
}
