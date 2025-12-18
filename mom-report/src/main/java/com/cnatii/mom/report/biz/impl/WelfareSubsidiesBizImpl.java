package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.WelfareSubsidiesAddDto;
import com.cnatii.mom.common.report.dto.modify.WelfareSubsidiesModifyDto;
import com.cnatii.mom.common.report.dto.query.WelfareSubsidiesQueryDto;
import com.cnatii.mom.common.report.dto.view.WelfareSubsidiesViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.WelfareSubsidiesBiz;
import com.cnatii.mom.report.dao.WelfareSubsidiesDao;
import com.cnatii.mom.report.entity.WelfareSubsidies;
import com.cnatii.mom.report.mapper.WelfareSubsidiesMapper;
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
 * 固定薪及非福利性补贴 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@Service
public class WelfareSubsidiesBizImpl extends ServiceImpl<WelfareSubsidiesDao, WelfareSubsidies> implements WelfareSubsidiesBiz {

    private final WelfareSubsidiesDao dao;

    @Autowired(required = false)
    public WelfareSubsidiesBizImpl(WelfareSubsidiesDao dao) {
        this.dao = dao;
    }


    /**
     * 新增固定薪及非福利性补贴信息
     *
     * @param addWelfareSubsidiesDto 新增固定薪及非福利性补贴信息
     * @return 新增固定薪及非福利性补贴信息
     */
    @Override
    public Boolean add(WelfareSubsidiesAddDto addWelfareSubsidiesDto) {
        WelfareSubsidies info = WelfareSubsidiesMapper.INSTANCE.addDto2Entity(addWelfareSubsidiesDto);
        if (addWelfareSubsidiesDto.getIsAutoFillSpecial() != null && addWelfareSubsidiesDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWelfareSubsidiesDto.getIsAutoFill() != null && addWelfareSubsidiesDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setProject(StringUtils.defaultString(info.getProject()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增固定薪及非福利性补贴信息
     *
     * @param addWelfareSubsidiesDtoList 批量新增固定薪及非福利性补贴信息
     * @return 批量新增固定薪及非福利性补贴信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WelfareSubsidiesAddDto> addWelfareSubsidiesDtoList) {
        List<WelfareSubsidies> infoList = WelfareSubsidiesMapper.INSTANCE.addDtoList2Entity(addWelfareSubsidiesDtoList);
        if (addWelfareSubsidiesDtoList.get(0).getIsAutoFill() != null && addWelfareSubsidiesDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWelfareSubsidiesDtoList.get(0).getIsAutoFillSpecial() != null && addWelfareSubsidiesDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WelfareSubsidies info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setProject(StringUtils.defaultString(info.getProject()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新固定薪及非福利性补贴信息
     *
     * @param modifyWelfareSubsidiesDto 更新固定薪及非福利性补贴信息
     * @return 更新固定薪及非福利性补贴信息
     */
    @Override
    public Boolean update(WelfareSubsidiesModifyDto modifyWelfareSubsidiesDto) {
        WelfareSubsidies info = WelfareSubsidiesMapper.INSTANCE.modifyDto2Entity(modifyWelfareSubsidiesDto);
        if (modifyWelfareSubsidiesDto.getIsAutoFillSpecial() != null && modifyWelfareSubsidiesDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWelfareSubsidiesDto.getIsAutoFill() != null && modifyWelfareSubsidiesDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WelfareSubsidies> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WelfareSubsidies::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除固定薪及非福利性补贴信息
     *
     * @param id 固定薪及非福利性补贴Id
     * @return 删除固定薪及非福利性补贴信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WelfareSubsidies> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WelfareSubsidies::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询固定薪及非福利性补贴 信息
     *
     * @param queryWelfareSubsidiesDto 查询固定薪及非福利性补贴dto
     * @return 固定薪及非福利性补贴 信息
     */
    @Override
    public WelfareSubsidies queryByModel(WelfareSubsidiesQueryDto queryWelfareSubsidiesDto) {
        QueryWrapper<WelfareSubsidies> queryWrapper = buildQueryWrapper(queryWelfareSubsidiesDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据固定薪及非福利性补贴ID查询固定薪及非福利性补贴信息
     *
     * @param id 固定薪及非福利性补贴ID
     * @return 根据固定薪及非福利性补贴ID查询固定薪及非福利性补贴信息
     */
    @Override
    public WelfareSubsidies queryById(String id) {
        QueryWrapper<WelfareSubsidies> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WelfareSubsidies::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询固定薪及非福利性补贴列表（不分页）
     *
     * @param queryWelfareSubsidiesDto 查询固定薪及非福利性补贴dto
     * @return 固定薪及非福利性补贴列表
     */
    @Override
    public List<WelfareSubsidies> queryList(WelfareSubsidiesQueryDto queryWelfareSubsidiesDto) {

        // 1、查询固定薪及非福利性补贴列表信息
        return dao.selectList(buildQueryWrapper(queryWelfareSubsidiesDto));
    }


    /**
     * 分页查询固定薪及非福利性补贴列表
     *
     * @param queryWelfareSubsidiesDto 查询固定薪及非福利性补贴dto
     * @return 固定薪及非福利性补贴列表
     */
    @Override
    public PageInfo<WelfareSubsidiesViewDto> queryWelfareSubsidiesPage(WelfareSubsidiesQueryDto queryWelfareSubsidiesDto) {
        if (queryWelfareSubsidiesDto.getIndex() != null && queryWelfareSubsidiesDto.getSize() != null) {
            PageHelper.startPage(queryWelfareSubsidiesDto.getIndex(), queryWelfareSubsidiesDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询固定薪及非福利性补贴列表信息
        List<WelfareSubsidies> infoList = dao.selectList(buildQueryWrapper(queryWelfareSubsidiesDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WelfareSubsidies> srcPageInfo = new PageInfo<>(infoList);

        return WelfareSubsidiesMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<WelfareSubsidies> buildQueryWrapper(WelfareSubsidiesQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
