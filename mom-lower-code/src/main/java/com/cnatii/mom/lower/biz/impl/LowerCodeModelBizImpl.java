package com.cnatii.mom.lower.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.lower.dto.add.LowerCodeModelAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeModelModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeModelQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeModelViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.lower.biz.LowerCodeModelBiz;
import com.cnatii.mom.lower.dao.LowerCodeModelDao;
import com.cnatii.mom.lower.entity.CodeModel;
import com.cnatii.mom.lower.mapper.LowerCodeModelMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 页面模块表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Service
public class LowerCodeModelBizImpl extends ServiceImpl<LowerCodeModelDao, CodeModel> implements LowerCodeModelBiz {

    private final LowerCodeModelDao dao;

    @Autowired(required = false)
    public LowerCodeModelBizImpl(LowerCodeModelDao dao) {
        this.dao = dao;
    }


    /**
     * 新增页面模块表信息
     *
     * @param addLowerCodeModelDto 新增页面模块表信息
     * @return 新增页面模块表信息
     */
    @Override
    public Boolean add(LowerCodeModelAddDto addLowerCodeModelDto) {
        CodeModel info = LowerCodeModelMapper.INSTANCE.addDto2Entity(addLowerCodeModelDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        
        

        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增页面模块表信息
     *
     * @param addLowerCodeModelDtoList 批量新增页面模块表信息
     * @return 批量新增页面模块表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LowerCodeModelAddDto> addLowerCodeModelDtoList) {
        List<CodeModel> infoList = LowerCodeModelMapper.INSTANCE.addDtoList2Entity(addLowerCodeModelDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (CodeModel info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            
            

            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新页面模块表信息
     *
     * @param modifyLowerCodeModelDto 更新页面模块表信息
     * @return 更新页面模块表信息
     */
    @Override
    public Boolean update(LowerCodeModelModifyDto modifyLowerCodeModelDto) {
        CodeModel info = LowerCodeModelMapper.INSTANCE.modifyDto2Entity(modifyLowerCodeModelDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<CodeModel> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CodeModel::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除页面模块表信息
     *
     * @param id 页面模块表Id
     * @return 删除页面模块表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CodeModel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodeModel::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询页面模块表 信息
     *
     * @param queryLowerCodeModelDto 查询页面模块表dto
     * @return 页面模块表 信息
     */
    @Override
    public CodeModel queryByModel(LowerCodeModelQueryDto queryLowerCodeModelDto) {
        QueryWrapper<CodeModel> queryWrapper = buildQueryWrapper(queryLowerCodeModelDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据页面模块表ID查询页面模块表信息
     *
     * @param id 页面模块表ID
     * @return 根据页面模块表ID查询页面模块表信息
     */
    @Override
    public CodeModel queryById(String id) {
        QueryWrapper<CodeModel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodeModel::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询页面模块表列表（不分页）
     *
     * @param queryLowerCodeModelDto 查询页面模块表dto
     * @return 页面模块表列表
     */
    @Override
    public List<CodeModel> queryList(LowerCodeModelQueryDto queryLowerCodeModelDto) {

        // 1、查询页面模块表列表信息
        return dao.selectList(buildQueryWrapper(queryLowerCodeModelDto));
    }


    /**
     * 分页查询页面模块表列表
     *
     * @param queryLowerCodeModelDto 查询页面模块表dto
     * @return 页面模块表列表
     */
    @Override
    public PageInfo<LowerCodeModelViewDto> queryLowerCodeModelPage(LowerCodeModelQueryDto queryLowerCodeModelDto) {
        if (queryLowerCodeModelDto.getIndex() != null && queryLowerCodeModelDto.getSize() != null) {
            PageHelper.startPage(queryLowerCodeModelDto.getIndex(), queryLowerCodeModelDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询页面模块表列表信息
        List<CodeModel> infoList = dao.selectList(buildQueryWrapper(queryLowerCodeModelDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CodeModel> srcPageInfo = new PageInfo<>(infoList);

        return LowerCodeModelMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询页面模块表条件信息
     *
     * @param queryLowerCodeModelDto 查询页面模块表dto
     * @return 查询页面模块表条件
     */
    private QueryWrapper<CodeModel> buildQueryWrapper(LowerCodeModelQueryDto queryLowerCodeModelDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLowerCodeModelDto);
    }
}
