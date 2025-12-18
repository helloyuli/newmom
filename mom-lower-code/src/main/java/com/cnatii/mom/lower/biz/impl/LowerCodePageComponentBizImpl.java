package com.cnatii.mom.lower.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageComponentAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageComponentModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageComponentQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageComponentViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.lower.biz.LowerCodePageComponentBiz;
import com.cnatii.mom.lower.dao.LowerCodePageComponentDao;
import com.cnatii.mom.lower.entity.CodePageComponent;
import com.cnatii.mom.lower.mapper.LowerCodePageComponentMapper;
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
 * 页面组件表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Service
public class LowerCodePageComponentBizImpl extends ServiceImpl<LowerCodePageComponentDao, CodePageComponent> implements LowerCodePageComponentBiz {

    private final LowerCodePageComponentDao dao;

    @Autowired(required = false)
    public LowerCodePageComponentBizImpl(LowerCodePageComponentDao dao) {
        this.dao = dao;
    }


    /**
     * 新增页面组件表信息
     *
     * @param addLowerCodePageComponentDto 新增页面组件表信息
     * @return 新增页面组件表信息
     */
    @Override
    public Boolean add(LowerCodePageComponentAddDto addLowerCodePageComponentDto) {
        CodePageComponent info = LowerCodePageComponentMapper.INSTANCE.addDto2Entity(addLowerCodePageComponentDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setComponentKey(StringUtils.defaultString(info.getComponentKey()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        
        

        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增页面组件表信息
     *
     * @param addLowerCodePageComponentDtoList 批量新增页面组件表信息
     * @return 批量新增页面组件表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LowerCodePageComponentAddDto> addLowerCodePageComponentDtoList) {
        List<CodePageComponent> infoList = LowerCodePageComponentMapper.INSTANCE.addDtoList2Entity(addLowerCodePageComponentDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (CodePageComponent info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setComponentKey(StringUtils.defaultString(info.getComponentKey()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            
            

            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新页面组件表信息
     *
     * @param modifyLowerCodePageComponentDto 更新页面组件表信息
     * @return 更新页面组件表信息
     */
    @Override
    public Boolean update(LowerCodePageComponentModifyDto modifyLowerCodePageComponentDto) {
        CodePageComponent info = LowerCodePageComponentMapper.INSTANCE.modifyDto2Entity(modifyLowerCodePageComponentDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<CodePageComponent> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CodePageComponent::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除页面组件表信息
     *
     * @param id 页面组件表Id
     * @return 删除页面组件表信息
     */
    @Override
    public Boolean delete(Long id) {
        QueryWrapper<CodePageComponent> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePageComponent::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询页面组件表 信息
     *
     * @param queryLowerCodePageComponentDto 查询页面组件表dto
     * @return 页面组件表 信息
     */
    @Override
    public CodePageComponent queryByModel(LowerCodePageComponentQueryDto queryLowerCodePageComponentDto) {
        QueryWrapper<CodePageComponent> queryWrapper = buildQueryWrapper(queryLowerCodePageComponentDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据页面组件表ID查询页面组件表信息
     *
     * @param id 页面组件表ID
     * @return 根据页面组件表ID查询页面组件表信息
     */
    @Override
    public CodePageComponent queryById(Long id) {
        QueryWrapper<CodePageComponent> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePageComponent::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询页面组件表列表（不分页）
     *
     * @param queryLowerCodePageComponentDto 查询页面组件表dto
     * @return 页面组件表列表
     */
    @Override
    public List<CodePageComponent> queryList(LowerCodePageComponentQueryDto queryLowerCodePageComponentDto) {

        // 1、查询页面组件表列表信息
        return dao.selectList(buildQueryWrapper(queryLowerCodePageComponentDto));
    }


    /**
     * 分页查询页面组件表列表
     *
     * @param queryLowerCodePageComponentDto 查询页面组件表dto
     * @return 页面组件表列表
     */
    @Override
    public PageInfo<LowerCodePageComponentViewDto> queryLowerCodePageComponentPage(LowerCodePageComponentQueryDto queryLowerCodePageComponentDto) {
        if (queryLowerCodePageComponentDto.getIndex() != null && queryLowerCodePageComponentDto.getSize() != null) {
            PageHelper.startPage(queryLowerCodePageComponentDto.getIndex(), queryLowerCodePageComponentDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询页面组件表列表信息
        List<CodePageComponent> infoList = dao.selectList(buildQueryWrapper(queryLowerCodePageComponentDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CodePageComponent> srcPageInfo = new PageInfo<>(infoList);

        return LowerCodePageComponentMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询页面组件表条件信息
     *
     * @param queryLowerCodePageComponentDto 查询页面组件表dto
     * @return 查询页面组件表条件
     */
    private QueryWrapper<CodePageComponent> buildQueryWrapper(LowerCodePageComponentQueryDto queryLowerCodePageComponentDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLowerCodePageComponentDto);
    }
}
