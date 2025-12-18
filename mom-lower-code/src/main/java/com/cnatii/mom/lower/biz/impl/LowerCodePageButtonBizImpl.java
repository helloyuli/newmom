package com.cnatii.mom.lower.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageButtonAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageButtonModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageButtonQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageButtonViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.lower.biz.LowerCodePageButtonBiz;
import com.cnatii.mom.lower.dao.LowerCodePageButtonDao;
import com.cnatii.mom.lower.entity.CodePageButton;
import com.cnatii.mom.lower.mapper.LowerCodePageButtonMapper;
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
 * 页面按钮表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Service
public class LowerCodePageButtonBizImpl extends ServiceImpl<LowerCodePageButtonDao, CodePageButton> implements LowerCodePageButtonBiz {

    private final LowerCodePageButtonDao dao;

    @Autowired(required = false)
    public LowerCodePageButtonBizImpl(LowerCodePageButtonDao dao) {
        this.dao = dao;
    }


    /**
     * 新增页面按钮表信息
     *
     * @param addLowerCodePageButtonDto 新增页面按钮表信息
     * @return 新增页面按钮表信息
     */
    @Override
    public Boolean add(LowerCodePageButtonAddDto addLowerCodePageButtonDto) {
        CodePageButton info = LowerCodePageButtonMapper.INSTANCE.addDto2Entity(addLowerCodePageButtonDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setPageId(StringUtils.defaultString(info.getPageId()));
        info.setFunType(StringUtils.defaultString(info.getFunType()));
        info.setTitle(StringUtils.defaultString(info.getTitle()));
        info.setInterfaceId(StringUtils.defaultString(info.getInterfaceId()));
        

        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增页面按钮表信息
     *
     * @param addLowerCodePageButtonDtoList 批量新增页面按钮表信息
     * @return 批量新增页面按钮表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LowerCodePageButtonAddDto> addLowerCodePageButtonDtoList) {
        List<CodePageButton> infoList = LowerCodePageButtonMapper.INSTANCE.addDtoList2Entity(addLowerCodePageButtonDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (CodePageButton info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPageId(StringUtils.defaultString(info.getPageId()));
            info.setFunType(StringUtils.defaultString(info.getFunType()));
            info.setTitle(StringUtils.defaultString(info.getTitle()));
            info.setInterfaceId(StringUtils.defaultString(info.getInterfaceId()));
            
            

            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新页面按钮表信息
     *
     * @param modifyLowerCodePageButtonDto 更新页面按钮表信息
     * @return 更新页面按钮表信息
     */
    @Override
    public Boolean update(LowerCodePageButtonModifyDto modifyLowerCodePageButtonDto) {
        CodePageButton info = LowerCodePageButtonMapper.INSTANCE.modifyDto2Entity(modifyLowerCodePageButtonDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<CodePageButton> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CodePageButton::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除页面按钮表信息
     *
     * @param id 页面按钮表Id
     * @return 删除页面按钮表信息
     */
    @Override
    public Boolean delete(Long id) {
        QueryWrapper<CodePageButton> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePageButton::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询页面按钮表 信息
     *
     * @param queryLowerCodePageButtonDto 查询页面按钮表dto
     * @return 页面按钮表 信息
     */
    @Override
    public CodePageButton queryByModel(LowerCodePageButtonQueryDto queryLowerCodePageButtonDto) {
        QueryWrapper<CodePageButton> queryWrapper = buildQueryWrapper(queryLowerCodePageButtonDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据页面按钮表ID查询页面按钮表信息
     *
     * @param id 页面按钮表ID
     * @return 根据页面按钮表ID查询页面按钮表信息
     */
    @Override
    public CodePageButton queryById(Long id) {
        QueryWrapper<CodePageButton> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodePageButton::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询页面按钮表列表（不分页）
     *
     * @param queryLowerCodePageButtonDto 查询页面按钮表dto
     * @return 页面按钮表列表
     */
    @Override
    public List<CodePageButton> queryList(LowerCodePageButtonQueryDto queryLowerCodePageButtonDto) {

        // 1、查询页面按钮表列表信息
        return dao.selectList(buildQueryWrapper(queryLowerCodePageButtonDto));
    }


    /**
     * 分页查询页面按钮表列表
     *
     * @param queryLowerCodePageButtonDto 查询页面按钮表dto
     * @return 页面按钮表列表
     */
    @Override
    public PageInfo<LowerCodePageButtonViewDto> queryLowerCodePageButtonPage(LowerCodePageButtonQueryDto queryLowerCodePageButtonDto) {
        if (queryLowerCodePageButtonDto.getIndex() != null && queryLowerCodePageButtonDto.getSize() != null) {
            PageHelper.startPage(queryLowerCodePageButtonDto.getIndex(), queryLowerCodePageButtonDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询页面按钮表列表信息
        List<CodePageButton> infoList = dao.selectList(buildQueryWrapper(queryLowerCodePageButtonDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CodePageButton> srcPageInfo = new PageInfo<>(infoList);

        return LowerCodePageButtonMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询页面按钮表条件信息
     *
     * @param queryLowerCodePageButtonDto 查询页面按钮表dto
     * @return 查询页面按钮表条件
     */
    private QueryWrapper<CodePageButton> buildQueryWrapper(LowerCodePageButtonQueryDto queryLowerCodePageButtonDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLowerCodePageButtonDto);
    }
}
