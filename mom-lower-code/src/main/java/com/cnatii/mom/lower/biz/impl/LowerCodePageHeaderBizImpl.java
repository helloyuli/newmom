package com.cnatii.mom.lower.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageHeaderAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageHeaderModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageHeaderQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageHeaderViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.lower.biz.LowerCodePageHeaderBiz;
import com.cnatii.mom.lower.dao.LowerCodePageHeaderDao;
import com.cnatii.mom.lower.entity.CodePageHeader;
import com.cnatii.mom.lower.mapper.LowerCodePageHeaderMapper;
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
 * 页面列表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Service
public class LowerCodePageHeaderBizImpl extends ServiceImpl<LowerCodePageHeaderDao, CodePageHeader> implements LowerCodePageHeaderBiz {

    private final LowerCodePageHeaderDao dao;

    @Autowired(required = false)
    public LowerCodePageHeaderBizImpl(LowerCodePageHeaderDao dao) {
        this.dao = dao;
    }


    /**
     * 新增页面列表信息
     *
     * @param addLowerCodePageHeaderDto 新增页面列表信息
     * @return 新增页面列表信息
     */
    @Override
    public Boolean add(LowerCodePageHeaderAddDto addLowerCodePageHeaderDto) {
        CodePageHeader info = LowerCodePageHeaderMapper.INSTANCE.addDto2Entity(addLowerCodePageHeaderDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setPageId(StringUtils.defaultString(info.getPageId()));
        info.setParentId(StringUtils.defaultString(info.getParentId()));
        info.setValueType(StringUtils.defaultString(info.getValueType()));
        info.setTitle(StringUtils.defaultString(info.getTitle()));
        info.setDataIndex(StringUtils.defaultString(info.getDataIndex()));
        
        

        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增页面列表信息
     *
     * @param addLowerCodePageHeaderDtoList 批量新增页面列表信息
     * @return 批量新增页面列表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LowerCodePageHeaderAddDto> addLowerCodePageHeaderDtoList) {
        List<CodePageHeader> infoList = LowerCodePageHeaderMapper.INSTANCE.addDtoList2Entity(addLowerCodePageHeaderDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (CodePageHeader info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPageId(StringUtils.defaultString(info.getPageId()));
            info.setParentId(StringUtils.defaultString(info.getParentId()));
            info.setValueType(StringUtils.defaultString(info.getValueType()));
            info.setTitle(StringUtils.defaultString(info.getTitle()));
            info.setDataIndex(StringUtils.defaultString(info.getDataIndex()));
            
            

            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新页面列表信息
     *
     * @param modifyLowerCodePageHeaderDto 更新页面列表信息
     * @return 更新页面列表信息
     */
    @Override
    public Boolean update(LowerCodePageHeaderModifyDto modifyLowerCodePageHeaderDto) {
        CodePageHeader info = LowerCodePageHeaderMapper.INSTANCE.modifyDto2Entity(modifyLowerCodePageHeaderDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<CodePageHeader> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CodePageHeader::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除页面列表信息
     *
     * @param id 页面列表Id
     * @return 删除页面列表信息
     */
    @Override
    public Boolean delete(Long id) {
        QueryWrapper<CodePageHeader> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePageHeader::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询页面列表 信息
     *
     * @param queryLowerCodePageHeaderDto 查询页面列表dto
     * @return 页面列表 信息
     */
    @Override
    public CodePageHeader queryByModel(LowerCodePageHeaderQueryDto queryLowerCodePageHeaderDto) {
        QueryWrapper<CodePageHeader> queryWrapper = buildQueryWrapper(queryLowerCodePageHeaderDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据页面列表ID查询页面列表信息
     *
     * @param id 页面列表ID
     * @return 根据页面列表ID查询页面列表信息
     */
    @Override
    public CodePageHeader queryById(Long id) {
        QueryWrapper<CodePageHeader> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePageHeader::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询页面列表列表（不分页）
     *
     * @param queryLowerCodePageHeaderDto 查询页面列表dto
     * @return 页面列表列表
     */
    @Override
    public List<CodePageHeader> queryList(LowerCodePageHeaderQueryDto queryLowerCodePageHeaderDto) {

        // 1、查询页面列表列表信息
        return dao.selectList(buildQueryWrapper(queryLowerCodePageHeaderDto));
    }


    /**
     * 分页查询页面列表列表
     *
     * @param queryLowerCodePageHeaderDto 查询页面列表dto
     * @return 页面列表列表
     */
    @Override
    public PageInfo<LowerCodePageHeaderViewDto> queryLowerCodePageHeaderPage(LowerCodePageHeaderQueryDto queryLowerCodePageHeaderDto) {
        if (queryLowerCodePageHeaderDto.getIndex() != null && queryLowerCodePageHeaderDto.getSize() != null) {
            PageHelper.startPage(queryLowerCodePageHeaderDto.getIndex(), queryLowerCodePageHeaderDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询页面列表列表信息
        List<CodePageHeader> infoList = dao.selectList(buildQueryWrapper(queryLowerCodePageHeaderDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CodePageHeader> srcPageInfo = new PageInfo<>(infoList);

        return LowerCodePageHeaderMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询页面列表条件信息
     *
     * @param queryLowerCodePageHeaderDto 查询页面列表dto
     * @return 查询页面列表条件
     */
    private QueryWrapper<CodePageHeader> buildQueryWrapper(LowerCodePageHeaderQueryDto queryLowerCodePageHeaderDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLowerCodePageHeaderDto);
    }
}
