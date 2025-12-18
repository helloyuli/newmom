package com.cnatii.mom.lower.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageSearchAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageSearchModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageSearchQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageSearchViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.lower.biz.LowerCodePageSearchBiz;
import com.cnatii.mom.lower.dao.LowerCodePageSearchDao;
import com.cnatii.mom.lower.entity.CodePageSearch;
import com.cnatii.mom.lower.mapper.LowerCodePageSearchMapper;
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
 * 页面选项表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Service
public class LowerCodePageSearchBizImpl extends ServiceImpl<LowerCodePageSearchDao, CodePageSearch> implements LowerCodePageSearchBiz {

    private final LowerCodePageSearchDao dao;

    @Autowired(required = false)
    public LowerCodePageSearchBizImpl(LowerCodePageSearchDao dao) {
        this.dao = dao;
    }


    /**
     * 新增页面选项表信息
     *
     * @param addLowerCodePageSearchDto 新增页面选项表信息
     * @return 新增页面选项表信息
     */
    @Override
    public Boolean add(LowerCodePageSearchAddDto addLowerCodePageSearchDto) {
        CodePageSearch info = LowerCodePageSearchMapper.INSTANCE.addDto2Entity(addLowerCodePageSearchDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setPageId(StringUtils.defaultString(info.getPageId()));
        info.setDataIndex(StringUtils.defaultString(info.getDataIndex()));
        info.setTitle(StringUtils.defaultString(info.getTitle()));
        info.setValueType(StringUtils.defaultString(info.getValueType()));
        info.setInitValue(StringUtils.defaultString(info.getInitValue()));
        
        

        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增页面选项表信息
     *
     * @param addLowerCodePageSearchDtoList 批量新增页面选项表信息
     * @return 批量新增页面选项表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LowerCodePageSearchAddDto> addLowerCodePageSearchDtoList) {
        List<CodePageSearch> infoList = LowerCodePageSearchMapper.INSTANCE.addDtoList2Entity(addLowerCodePageSearchDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (CodePageSearch info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPageId(StringUtils.defaultString(info.getPageId()));
            info.setDataIndex(StringUtils.defaultString(info.getDataIndex()));
            info.setTitle(StringUtils.defaultString(info.getTitle()));
            info.setValueType(StringUtils.defaultString(info.getValueType()));
            info.setInitValue(StringUtils.defaultString(info.getInitValue()));
            
            

            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新页面选项表信息
     *
     * @param modifyLowerCodePageSearchDto 更新页面选项表信息
     * @return 更新页面选项表信息
     */
    @Override
    public Boolean update(LowerCodePageSearchModifyDto modifyLowerCodePageSearchDto) {
        CodePageSearch info = LowerCodePageSearchMapper.INSTANCE.modifyDto2Entity(modifyLowerCodePageSearchDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<CodePageSearch> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CodePageSearch::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除页面选项表信息
     *
     * @param id 页面选项表Id
     * @return 删除页面选项表信息
     */
    @Override
    public Boolean delete(Long id) {
        QueryWrapper<CodePageSearch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePageSearch::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询页面选项表 信息
     *
     * @param queryLowerCodePageSearchDto 查询页面选项表dto
     * @return 页面选项表 信息
     */
    @Override
    public CodePageSearch queryByModel(LowerCodePageSearchQueryDto queryLowerCodePageSearchDto) {
        QueryWrapper<CodePageSearch> queryWrapper = buildQueryWrapper(queryLowerCodePageSearchDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据页面选项表ID查询页面选项表信息
     *
     * @param id 页面选项表ID
     * @return 根据页面选项表ID查询页面选项表信息
     */
    @Override
    public CodePageSearch queryById(Long id) {
        QueryWrapper<CodePageSearch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePageSearch::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询页面选项表列表（不分页）
     *
     * @param queryLowerCodePageSearchDto 查询页面选项表dto
     * @return 页面选项表列表
     */
    @Override
    public List<CodePageSearch> queryList(LowerCodePageSearchQueryDto queryLowerCodePageSearchDto) {

        // 1、查询页面选项表列表信息
        return dao.selectList(buildQueryWrapper(queryLowerCodePageSearchDto));
    }


    /**
     * 分页查询页面选项表列表
     *
     * @param queryLowerCodePageSearchDto 查询页面选项表dto
     * @return 页面选项表列表
     */
    @Override
    public PageInfo<LowerCodePageSearchViewDto> queryLowerCodePageSearchPage(LowerCodePageSearchQueryDto queryLowerCodePageSearchDto) {
        if (queryLowerCodePageSearchDto.getIndex() != null && queryLowerCodePageSearchDto.getSize() != null) {
            PageHelper.startPage(queryLowerCodePageSearchDto.getIndex(), queryLowerCodePageSearchDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询页面选项表列表信息
        List<CodePageSearch> infoList = dao.selectList(buildQueryWrapper(queryLowerCodePageSearchDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CodePageSearch> srcPageInfo = new PageInfo<>(infoList);

        return LowerCodePageSearchMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询页面选项表条件信息
     *
     * @param queryLowerCodePageSearchDto 查询页面选项表dto
     * @return 查询页面选项表条件
     */
    private QueryWrapper<CodePageSearch> buildQueryWrapper(LowerCodePageSearchQueryDto queryLowerCodePageSearchDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLowerCodePageSearchDto);
    }
}
