package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.PriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.PriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.PriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.PriceMaintainViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.PriceMaintainBiz;
import com.cnatii.mom.report.dao.PriceMaintainDao;
import com.cnatii.mom.report.entity.PriceMaintain;
import com.cnatii.mom.report.mapper.PriceMaintainMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 验片单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class PriceMaintainBizImpl extends ServiceImpl<PriceMaintainDao, PriceMaintain> implements PriceMaintainBiz {

    private final PriceMaintainDao dao;

    @Autowired(required = false)
    public PriceMaintainBizImpl(PriceMaintainDao dao) {
        this.dao = dao;
    }


    /**
     * 新增验片单价维护表信息
     *
     * @param addPriceMaintainDto 新增验片单价维护表信息
     * @return 新增验片单价维护表信息
     */
    @Override
    public Boolean add(PriceMaintainAddDto addPriceMaintainDto) {
        PriceMaintain info = PriceMaintainMapper.INSTANCE.addDto2Entity(addPriceMaintainDto);
        if (addPriceMaintainDto.getIsAutoFillSpecial() != null && addPriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPriceMaintainDto.getIsAutoFill() != null && addPriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setType(StringUtils.defaultString(info.getType()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增验片单价维护表信息
     *
     * @param addPriceMaintainDtoList 批量新增验片单价维护表信息
     * @return 批量新增验片单价维护表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PriceMaintainAddDto> addPriceMaintainDtoList) {
        List<PriceMaintain> infoList = PriceMaintainMapper.INSTANCE.addDtoList2Entity(addPriceMaintainDtoList);
        if (addPriceMaintainDtoList.get(0).getIsAutoFill() != null && addPriceMaintainDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPriceMaintainDtoList.get(0).getIsAutoFillSpecial() != null && addPriceMaintainDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PriceMaintain info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setType(StringUtils.defaultString(info.getType()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新验片单价维护表信息
     *
     * @param modifyPriceMaintainDto 更新验片单价维护表信息
     * @return 更新验片单价维护表信息
     */
    @Override
    public Boolean update(PriceMaintainModifyDto modifyPriceMaintainDto) {
        PriceMaintain info = PriceMaintainMapper.INSTANCE.modifyDto2Entity(modifyPriceMaintainDto);
        if (modifyPriceMaintainDto.getIsAutoFillSpecial() != null && modifyPriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPriceMaintainDto.getIsAutoFill() != null && modifyPriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PriceMaintain> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PriceMaintain::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除验片单价维护表信息
     *
     * @param id 验片单价维护表Id
     * @return 删除验片单价维护表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PriceMaintain::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询验片单价维护表 信息
     *
     * @param queryPriceMaintainDto 查询验片单价维护表dto
     * @return 验片单价维护表 信息
     */
    @Override
    public PriceMaintain queryByModel(PriceMaintainQueryDto queryPriceMaintainDto) {
        QueryWrapper<PriceMaintain> queryWrapper = buildQueryWrapper(queryPriceMaintainDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据验片单价维护表ID查询验片单价维护表信息
     *
     * @param id 验片单价维护表ID
     * @return 根据验片单价维护表ID查询验片单价维护表信息
     */
    @Override
    public PriceMaintain queryById(String id) {
        QueryWrapper<PriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PriceMaintain::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询验片单价维护表列表（不分页）
     *
     * @param queryPriceMaintainDto 查询验片单价维护表dto
     * @return 验片单价维护表列表
     */
    @Override
    public List<PriceMaintain> queryList(PriceMaintainQueryDto queryPriceMaintainDto) {

        // 1、查询验片单价维护表列表信息
        return dao.selectList(buildQueryWrapper(queryPriceMaintainDto));
    }


    /**
     * 分页查询验片单价维护表列表
     *
     * @param queryPriceMaintainDto 查询验片单价维护表dto
     * @return 验片单价维护表列表
     */
    @Override
    public PageInfo<PriceMaintainViewDto> queryPriceMaintainPage(PriceMaintainQueryDto queryPriceMaintainDto) {
        if (queryPriceMaintainDto.getIndex() != null && queryPriceMaintainDto.getSize() != null) {
            PageHelper.startPage(queryPriceMaintainDto.getIndex(), queryPriceMaintainDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询验片单价维护表列表信息
        List<PriceMaintain> infoList = dao.selectList(buildQueryWrapper(queryPriceMaintainDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PriceMaintain> srcPageInfo = new PageInfo<>(infoList);

        return PriceMaintainMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<PriceMaintain> buildQueryWrapper(PriceMaintainQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
