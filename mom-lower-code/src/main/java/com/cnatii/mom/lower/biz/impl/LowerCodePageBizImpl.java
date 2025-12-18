package com.cnatii.mom.lower.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.lower.biz.LowerCodePageBiz;
import com.cnatii.mom.lower.dao.LowerCodePageDao;
import com.cnatii.mom.lower.entity.CodePage;
import com.cnatii.mom.lower.mapper.LowerCodePageMapper;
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
 * 页面表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Service
public class LowerCodePageBizImpl extends ServiceImpl<LowerCodePageDao, CodePage> implements LowerCodePageBiz {

    private final LowerCodePageDao dao;

    @Autowired(required = false)
    public LowerCodePageBizImpl(LowerCodePageDao dao) {
        this.dao = dao;
    }


    /**
     * 新增页面表信息
     *
     * @param addLowerCodePageDto 新增页面表信息
     * @return 新增页面表信息
     */
    @Override
    public Boolean add(LowerCodePageAddDto addLowerCodePageDto) {
        CodePage info = LowerCodePageMapper.INSTANCE.addDto2Entity(addLowerCodePageDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setShortName(StringUtils.defaultString(info.getShortName()));
        info.setPageType(StringUtils.defaultString(info.getPageType()));
        info.setTableConfig(StringUtils.defaultString(info.getTableConfig()));
        info.setInterfaceId(StringUtils.defaultString(info.getInterfaceId()));
        info.setCommonInterfaceType(StringUtils.defaultString(info.getCommonInterfaceType()));
        info.setComponentId(StringUtils.defaultString(info.getComponentId()));
        
        

        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增页面表信息
     *
     * @param addLowerCodePageDtoList 批量新增页面表信息
     * @return 批量新增页面表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LowerCodePageAddDto> addLowerCodePageDtoList) {
        List<CodePage> infoList = LowerCodePageMapper.INSTANCE.addDtoList2Entity(addLowerCodePageDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (CodePage info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setShortName(StringUtils.defaultString(info.getShortName()));
            info.setPageType(StringUtils.defaultString(info.getPageType()));
            info.setTableConfig(StringUtils.defaultString(info.getTableConfig()));
            info.setInterfaceId(StringUtils.defaultString(info.getInterfaceId()));
            info.setCommonInterfaceType(StringUtils.defaultString(info.getCommonInterfaceType()));
            info.setComponentId(StringUtils.defaultString(info.getComponentId()));
            
            

            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新页面表信息
     *
     * @param modifyLowerCodePageDto 更新页面表信息
     * @return 更新页面表信息
     */
    @Override
    public Boolean update(LowerCodePageModifyDto modifyLowerCodePageDto) {
        CodePage info = LowerCodePageMapper.INSTANCE.modifyDto2Entity(modifyLowerCodePageDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<CodePage> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CodePage::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除页面表信息
     *
     * @param id 页面表Id
     * @return 删除页面表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CodePage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePage::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询页面表 信息
     *
     * @param queryLowerCodePageDto 查询页面表dto
     * @return 页面表 信息
     */
    @Override
    public CodePage queryByModel(LowerCodePageQueryDto queryLowerCodePageDto) {
        QueryWrapper<CodePage> queryWrapper = buildQueryWrapper(queryLowerCodePageDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据页面表ID查询页面表信息
     *
     * @param id 页面表ID
     * @return 根据页面表ID查询页面表信息
     */
    @Override
    public CodePage queryById(String id) {
        QueryWrapper<CodePage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePage::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询页面表列表（不分页）
     *
     * @param queryLowerCodePageDto 查询页面表dto
     * @return 页面表列表
     */
    @Override
    public List<CodePage> queryList(LowerCodePageQueryDto queryLowerCodePageDto) {

        // 1、查询页面表列表信息
        return dao.selectList(buildQueryWrapper(queryLowerCodePageDto));
    }


    /**
     * 分页查询页面表列表
     *
     * @param queryLowerCodePageDto 查询页面表dto
     * @return 页面表列表
     */
    @Override
    public PageInfo<LowerCodePageViewDto> queryLowerCodePagePage(LowerCodePageQueryDto queryLowerCodePageDto) {
        if (queryLowerCodePageDto.getIndex() != null && queryLowerCodePageDto.getSize() != null) {
            PageHelper.startPage(queryLowerCodePageDto.getIndex(), queryLowerCodePageDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询页面表列表信息
        List<CodePage> infoList = dao.selectList(buildQueryWrapper(queryLowerCodePageDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CodePage> srcPageInfo = new PageInfo<>(infoList);

        return LowerCodePageMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询页面表条件信息
     *
     * @param queryLowerCodePageDto 查询页面表dto
     * @return 查询页面表条件
     */
    private QueryWrapper<CodePage> buildQueryWrapper(LowerCodePageQueryDto queryLowerCodePageDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLowerCodePageDto);
    }
}
