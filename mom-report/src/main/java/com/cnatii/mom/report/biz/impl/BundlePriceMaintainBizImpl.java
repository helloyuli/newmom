package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.BundlePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.BundlePriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.BundlePriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.BundlePriceMaintainViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.BundlePriceMaintainBiz;
import com.cnatii.mom.report.dao.BundlePriceMaintainDao;
import com.cnatii.mom.report.entity.BundlePriceMaintain;
import com.cnatii.mom.report.mapper.BundlePriceMaintainMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 车捆条单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class BundlePriceMaintainBizImpl extends ServiceImpl<BundlePriceMaintainDao, BundlePriceMaintain> implements BundlePriceMaintainBiz {

    private final BundlePriceMaintainDao dao;

    @Autowired(required = false)
    public BundlePriceMaintainBizImpl(BundlePriceMaintainDao dao) {
        this.dao = dao;
    }


    /**
     * 新增车捆条单价维护表信息
     *
     * @param addBundlePriceMaintainDto 新增车捆条单价维护表信息
     * @return 新增车捆条单价维护表信息
     */
    @Override
    public Boolean add(BundlePriceMaintainAddDto addBundlePriceMaintainDto) {
        BundlePriceMaintain info = BundlePriceMaintainMapper.INSTANCE.addDto2Entity(addBundlePriceMaintainDto);
        if (addBundlePriceMaintainDto.getIsAutoFillSpecial() != null && addBundlePriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addBundlePriceMaintainDto.getIsAutoFill() != null && addBundlePriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增车捆条单价维护表信息
     *
     * @param addBundlePriceMaintainDtoList 批量新增车捆条单价维护表信息
     * @return 批量新增车捆条单价维护表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BundlePriceMaintainAddDto> addBundlePriceMaintainDtoList) {
        List<BundlePriceMaintain> infoList = BundlePriceMaintainMapper.INSTANCE.addDtoList2Entity(addBundlePriceMaintainDtoList);
        if (addBundlePriceMaintainDtoList.get(0).getIsAutoFill() != null && addBundlePriceMaintainDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addBundlePriceMaintainDtoList.get(0).getIsAutoFillSpecial() != null && addBundlePriceMaintainDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (BundlePriceMaintain info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新车捆条单价维护表信息
     *
     * @param modifyBundlePriceMaintainDto 更新车捆条单价维护表信息
     * @return 更新车捆条单价维护表信息
     */
    @Override
    public Boolean update(BundlePriceMaintainModifyDto modifyBundlePriceMaintainDto) {
        BundlePriceMaintain info = BundlePriceMaintainMapper.INSTANCE.modifyDto2Entity(modifyBundlePriceMaintainDto);
        if (modifyBundlePriceMaintainDto.getIsAutoFillSpecial() != null && modifyBundlePriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyBundlePriceMaintainDto.getIsAutoFill() != null && modifyBundlePriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<BundlePriceMaintain> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BundlePriceMaintain::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除车捆条单价维护表信息
     *
     * @param id 车捆条单价维护表Id
     * @return 删除车捆条单价维护表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BundlePriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BundlePriceMaintain::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询车捆条单价维护表 信息
     *
     * @param queryBundlePriceMaintainDto 查询车捆条单价维护表dto
     * @return 车捆条单价维护表 信息
     */
    @Override
    public BundlePriceMaintain queryByModel(BundlePriceMaintainQueryDto queryBundlePriceMaintainDto) {
        QueryWrapper<BundlePriceMaintain> queryWrapper = buildQueryWrapper(queryBundlePriceMaintainDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据车捆条单价维护表ID查询车捆条单价维护表信息
     *
     * @param id 车捆条单价维护表ID
     * @return 根据车捆条单价维护表ID查询车捆条单价维护表信息
     */
    @Override
    public BundlePriceMaintain queryById(String id) {
        QueryWrapper<BundlePriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BundlePriceMaintain::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询车捆条单价维护表列表（不分页）
     *
     * @param queryBundlePriceMaintainDto 查询车捆条单价维护表dto
     * @return 车捆条单价维护表列表
     */
    @Override
    public List<BundlePriceMaintain> queryList(BundlePriceMaintainQueryDto queryBundlePriceMaintainDto) {

        // 1、查询车捆条单价维护表列表信息
        return dao.selectList(buildQueryWrapper(queryBundlePriceMaintainDto));
    }


    /**
     * 分页查询车捆条单价维护表列表
     *
     * @param queryBundlePriceMaintainDto 查询车捆条单价维护表dto
     * @return 车捆条单价维护表列表
     */
    @Override
    public PageInfo<BundlePriceMaintainViewDto> queryBundlePriceMaintainPage(BundlePriceMaintainQueryDto queryBundlePriceMaintainDto) {
        if (queryBundlePriceMaintainDto.getIndex() != null && queryBundlePriceMaintainDto.getSize() != null) {
            PageHelper.startPage(queryBundlePriceMaintainDto.getIndex(), queryBundlePriceMaintainDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询车捆条单价维护表列表信息
        List<BundlePriceMaintain> infoList = dao.selectList(buildQueryWrapper(queryBundlePriceMaintainDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BundlePriceMaintain> srcPageInfo = new PageInfo<>(infoList);

        return BundlePriceMaintainMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<BundlePriceMaintain> buildQueryWrapper(BundlePriceMaintainQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
