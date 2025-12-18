package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.PatrolCheckAddDto;
import com.cnatii.mom.common.hanger.dto.modify.PatrolCheckModifyDto;
import com.cnatii.mom.common.hanger.dto.query.PatrolCheckQueryDto;
import com.cnatii.mom.common.hanger.dto.view.PatrolCheckViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.PatrolCheckBiz;
import com.cnatii.mom.hanger.dao.PatrolCheckDao;
import com.cnatii.mom.hanger.entity.PatrolCheck;
import com.cnatii.mom.hanger.mapper.PatrolCheckMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@Service
public class PatrolCheckBizImpl extends ServiceImpl<PatrolCheckDao, PatrolCheck> implements PatrolCheckBiz {

    private final PatrolCheckDao dao;

    @Autowired(required = false)
    public PatrolCheckBizImpl(PatrolCheckDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addPatrolCheckDto 新增信息
     * @return 新增信息
     */
    @Override
    public PatrolCheck add(PatrolCheckAddDto addPatrolCheckDto) {
        PatrolCheck info = PatrolCheckMapper.INSTANCE.addDto2Entity(addPatrolCheckDto);
        if (addPatrolCheckDto.getIsAutoFillSpecial() != null && addPatrolCheckDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPatrolCheckDto.getIsAutoFill() != null && addPatrolCheckDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setBillNo(StringUtils.defaultString(info.getBillNo()));
        info.setWorkShopId(StringUtils.defaultString(info.getWorkShopId()));
        info.setWorkShopName(StringUtils.defaultString(info.getWorkShopName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));
        info.setProcessVerification(StringUtils.defaultString(info.getProcessVerification()));

        dao.insert(info);
        return info;
    }


    /**
     * 批量新增信息
     *
     * @param addPatrolCheckDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PatrolCheckAddDto> addPatrolCheckDtoList) {
        List<PatrolCheck> infoList = PatrolCheckMapper.INSTANCE.addDtoList2Entity(addPatrolCheckDtoList);
        if (addPatrolCheckDtoList.get(0).getIsAutoFill() != null && addPatrolCheckDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPatrolCheckDtoList.get(0).getIsAutoFillSpecial() != null && addPatrolCheckDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PatrolCheck info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBillNo(StringUtils.defaultString(info.getBillNo()));
            info.setWorkShopId(StringUtils.defaultString(info.getWorkShopId()));
            info.setWorkShopName(StringUtils.defaultString(info.getWorkShopName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));
            info.setProcessVerification(StringUtils.defaultString(info.getProcessVerification()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新信息
     *
     * @param modifyPatrolCheckDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(PatrolCheckModifyDto modifyPatrolCheckDto) {
        PatrolCheck info = PatrolCheckMapper.INSTANCE.modifyDto2Entity(modifyPatrolCheckDto);
        if (modifyPatrolCheckDto.getIsAutoFillSpecial() != null && modifyPatrolCheckDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPatrolCheckDto.getIsAutoFill() != null && modifyPatrolCheckDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PatrolCheck> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PatrolCheck::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PatrolCheck> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PatrolCheck::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryPatrolCheckDto 查询dto
     * @return 信息
     */
    @Override
    public PatrolCheck queryByModel(PatrolCheckQueryDto queryPatrolCheckDto) {
        QueryWrapper<PatrolCheck> queryWrapper = buildQueryWrapper(queryPatrolCheckDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public PatrolCheck queryById(String id) {
        QueryWrapper<PatrolCheck> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PatrolCheck::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryPatrolCheckDto 查询dto
     * @return 列表
     */
    @Override
    public List<PatrolCheck> queryList(PatrolCheckQueryDto queryPatrolCheckDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryPatrolCheckDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryPatrolCheckDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<PatrolCheckViewDto> queryPatrolCheckPage(PatrolCheckQueryDto queryPatrolCheckDto) {
        if (queryPatrolCheckDto.getIndex() != null && queryPatrolCheckDto.getSize() != null) {
            PageHelper.startPage(queryPatrolCheckDto.getIndex(), queryPatrolCheckDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<PatrolCheck> infoList = dao.selectList(buildQueryWrapper(queryPatrolCheckDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PatrolCheck> srcPageInfo = new PageInfo<>(infoList);

        return PatrolCheckMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryPatrolCheckDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<PatrolCheck> buildQueryWrapper(PatrolCheckQueryDto queryPatrolCheckDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPatrolCheckDto);
    }
}
