package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanDateQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanDateViewDto;
import com.cnatii.mom.product.biz.BiweeklyPlanDateBiz;
import com.cnatii.mom.product.dao.BiweeklyPlanDateDao;
import com.cnatii.mom.product.entity.BiweeklyPlanDate;
import com.cnatii.mom.product.mapper.BiweeklyPlanDateMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 双周计划日期关联表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-17
 */
@Service
public class BiweeklyPlanDateBizImpl extends ServiceImpl<BiweeklyPlanDateDao, BiweeklyPlanDate> implements BiweeklyPlanDateBiz {

    private final BiweeklyPlanDateDao dao;

    @Autowired(required = false)
    public BiweeklyPlanDateBizImpl(BiweeklyPlanDateDao dao) {
        this.dao = dao;
    }


    /**
     * 新增双周计划日期关联表信息
     *
     * @param addBiweeklyPlanDateDto 新增双周计划日期关联表信息
     * @return 新增双周计划日期关联表信息
     */
    @Override
    public String add(BiweeklyPlanDateAddDto addBiweeklyPlanDateDto) {
        BiweeklyPlanDate info = BiweeklyPlanDateMapper.INSTANCE.addDto2Entity(addBiweeklyPlanDateDto);
        if (addBiweeklyPlanDateDto.getIsAutoFillSpecial() != null && addBiweeklyPlanDateDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addBiweeklyPlanDateDto.getIsAutoFill() != null && addBiweeklyPlanDateDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductBiweeklyPlanId(StringUtils.defaultString(info.getProductBiweeklyPlanId()));

        return dao.insert(info) > 0 ? info.getId() : null;
    }


    /**
     * 批量新增双周计划日期关联表信息
     *
     * @param addBiweeklyPlanDateDtoList 批量新增双周计划日期关联表信息
     * @return 批量新增双周计划日期关联表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BiweeklyPlanDateAddDto> addBiweeklyPlanDateDtoList) {
        List<BiweeklyPlanDate> infoList = BiweeklyPlanDateMapper.INSTANCE.addDtoList2Entity(addBiweeklyPlanDateDtoList);
        if (addBiweeklyPlanDateDtoList.get(0).getIsAutoFill() != null && addBiweeklyPlanDateDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addBiweeklyPlanDateDtoList.get(0).getIsAutoFillSpecial() != null && addBiweeklyPlanDateDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (BiweeklyPlanDate info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductBiweeklyPlanId(StringUtils.defaultString(info.getProductBiweeklyPlanId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新双周计划日期关联表信息
     *
     * @param modifyBiweeklyPlanDateDto 更新双周计划日期关联表信息
     * @return 更新双周计划日期关联表信息
     */
    @Override
    public Boolean update(BiweeklyPlanDateModifyDto modifyBiweeklyPlanDateDto) {
        BiweeklyPlanDate info = BiweeklyPlanDateMapper.INSTANCE.modifyDto2Entity(modifyBiweeklyPlanDateDto);
        if (modifyBiweeklyPlanDateDto.getIsAutoFillSpecial() != null && modifyBiweeklyPlanDateDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyBiweeklyPlanDateDto.getIsAutoFill() != null && modifyBiweeklyPlanDateDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<BiweeklyPlanDate> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BiweeklyPlanDate::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除双周计划日期关联表信息
     *
     * @param id 双周计划日期关联表Id
     * @return 删除双周计划日期关联表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BiweeklyPlanDate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlanDate::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询双周计划日期关联表 信息
     *
     * @param queryBiweeklyPlanDateDto 查询双周计划日期关联表dto
     * @return 双周计划日期关联表 信息
     */
    @Override
    public BiweeklyPlanDate queryByModel(BiweeklyPlanDateQueryDto queryBiweeklyPlanDateDto) {
        QueryWrapper<BiweeklyPlanDate> queryWrapper = buildQueryWrapper(queryBiweeklyPlanDateDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据双周计划日期关联表ID查询双周计划日期关联表信息
     *
     * @param id 双周计划日期关联表ID
     * @return 根据双周计划日期关联表ID查询双周计划日期关联表信息
     */
    @Override
    public BiweeklyPlanDate queryById(String id) {
        QueryWrapper<BiweeklyPlanDate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlanDate::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询双周计划日期关联表列表（不分页）
     *
     * @param queryBiweeklyPlanDateDto 查询双周计划日期关联表dto
     * @return 双周计划日期关联表列表
     */
    @Override
    public List<BiweeklyPlanDate> queryList(BiweeklyPlanDateQueryDto queryBiweeklyPlanDateDto) {

        // 1、查询双周计划日期关联表列表信息
        return dao.selectList(buildQueryWrapper(queryBiweeklyPlanDateDto));
    }


    /**
     * 分页查询双周计划日期关联表列表
     *
     * @param queryBiweeklyPlanDateDto 查询双周计划日期关联表dto
     * @return 双周计划日期关联表列表
     */
    @Override
    public PageInfo<BiweeklyPlanDateViewDto> queryBiweeklyPlanDatePage(BiweeklyPlanDateQueryDto queryBiweeklyPlanDateDto) {
        if (queryBiweeklyPlanDateDto.getIndex() != null && queryBiweeklyPlanDateDto.getSize() != null) {
            PageHelper.startPage(queryBiweeklyPlanDateDto.getIndex(), queryBiweeklyPlanDateDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询双周计划日期关联表列表信息
        List<BiweeklyPlanDate> infoList = dao.selectList(buildQueryWrapper(queryBiweeklyPlanDateDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BiweeklyPlanDate> srcPageInfo = new PageInfo<>(infoList);

        return BiweeklyPlanDateMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询双周计划日期关联表条件信息
     *
     * @param queryBiweeklyPlanDateDto 查询双周计划日期关联表dto
     * @return 查询双周计划日期关联表条件
     */
    private QueryWrapper<BiweeklyPlanDate> buildQueryWrapper(BiweeklyPlanDateQueryDto queryBiweeklyPlanDateDto) {
        QueryWrapper<BiweeklyPlanDate> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryBiweeklyPlanDateDto);
        if (!Objects.isNull(queryBiweeklyPlanDateDto.getIsNullDeptId())) {
            queryWrapper.isNull("dept_id");
        }
        return queryWrapper;
    }
}
