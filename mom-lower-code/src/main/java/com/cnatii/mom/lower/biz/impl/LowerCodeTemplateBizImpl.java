package com.cnatii.mom.lower.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.lower.dto.add.LowerCodeTemplateAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeTemplateModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeTemplateQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeTemplateViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.lower.biz.LowerCodeTemplateBiz;
import com.cnatii.mom.lower.dao.LowerCodeTemplateDao;
import com.cnatii.mom.lower.entity.CodeTemplate;
import com.cnatii.mom.lower.mapper.LowerCodeTemplateMapper;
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
 * 导入模板表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@Service
public class LowerCodeTemplateBizImpl extends ServiceImpl<LowerCodeTemplateDao, CodeTemplate> implements LowerCodeTemplateBiz {

    private final LowerCodeTemplateDao dao;

    @Autowired(required = false)
    public LowerCodeTemplateBizImpl(LowerCodeTemplateDao dao) {
        this.dao = dao;
    }


    /**
     * 新增导入模板表信息
     *
     * @param addLowerCodeTemplateDto 新增导入模板表信息
     * @return 新增导入模板表信息
     */
    @Override
    public Boolean add(LowerCodeTemplateAddDto addLowerCodeTemplateDto) {
        CodeTemplate info = LowerCodeTemplateMapper.INSTANCE.addDto2Entity(addLowerCodeTemplateDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setTemplateUrl(StringUtils.defaultString(info.getTemplateUrl()));
        info.setFileName(StringUtils.defaultString(info.getFileName()));
        info.setFileType(StringUtils.defaultString(info.getFileType()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增导入模板表信息
     *
     * @param addLowerCodeTemplateDtoList 批量新增导入模板表信息
     * @return 批量新增导入模板表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LowerCodeTemplateAddDto> addLowerCodeTemplateDtoList) {
        List<CodeTemplate> infoList = LowerCodeTemplateMapper.INSTANCE.addDtoList2Entity(addLowerCodeTemplateDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (CodeTemplate info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setTemplateUrl(StringUtils.defaultString(info.getTemplateUrl()));
            info.setFileName(StringUtils.defaultString(info.getFileName()));
            info.setFileType(StringUtils.defaultString(info.getFileType()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

            info.setCreateTime(now);
            info.setUpdateTime(now);

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新导入模板表信息
     *
     * @param modifyLowerCodeTemplateDto 更新导入模板表信息
     * @return 更新导入模板表信息
     */
    @Override
    public Boolean update(LowerCodeTemplateModifyDto modifyLowerCodeTemplateDto) {
        CodeTemplate info = LowerCodeTemplateMapper.INSTANCE.modifyDto2Entity(modifyLowerCodeTemplateDto);
        LocalDateTime now = LocalDateTime.now();
        info.setUpdateTime(now);

        UpdateWrapper<CodeTemplate> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CodeTemplate::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除导入模板表信息
     *
     * @param id 导入模板表Id
     * @return 删除导入模板表信息
     */
    @Override
    public Boolean delete(Long id) {
        QueryWrapper<CodeTemplate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodeTemplate::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询导入模板表 信息
     *
     * @param queryLowerCodeTemplateDto 查询导入模板表dto
     * @return 导入模板表 信息
     */
    @Override
    public CodeTemplate queryByModel(LowerCodeTemplateQueryDto queryLowerCodeTemplateDto) {
        QueryWrapper<CodeTemplate> queryWrapper = buildQueryWrapper(queryLowerCodeTemplateDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据导入模板表ID查询导入模板表信息
     *
     * @param id 导入模板表ID
     * @return 根据导入模板表ID查询导入模板表信息
     */
    @Override
    public CodeTemplate queryById(Long id) {
        QueryWrapper<CodeTemplate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CodeTemplate::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询导入模板表列表（不分页）
     *
     * @param queryLowerCodeTemplateDto 查询导入模板表dto
     * @return 导入模板表列表
     */
    @Override
    public List<CodeTemplate> queryList(LowerCodeTemplateQueryDto queryLowerCodeTemplateDto) {

        // 1、查询导入模板表列表信息
        return dao.selectList(buildQueryWrapper(queryLowerCodeTemplateDto));
    }


    /**
     * 分页查询导入模板表列表
     *
     * @param queryLowerCodeTemplateDto 查询导入模板表dto
     * @return 导入模板表列表
     */
    @Override
    public PageInfo<LowerCodeTemplateViewDto> queryLowerCodeTemplatePage(LowerCodeTemplateQueryDto queryLowerCodeTemplateDto) {
        if (queryLowerCodeTemplateDto.getIndex() != null && queryLowerCodeTemplateDto.getSize() != null) {
            PageHelper.startPage(queryLowerCodeTemplateDto.getIndex(), queryLowerCodeTemplateDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询导入模板表列表信息
        List<CodeTemplate> infoList = dao.selectList(buildQueryWrapper(queryLowerCodeTemplateDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CodeTemplate> srcPageInfo = new PageInfo<>(infoList);

        return LowerCodeTemplateMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询导入模板表条件信息
     *
     * @param queryLowerCodeTemplateDto 查询导入模板表dto
     * @return 查询导入模板表条件
     */
    private QueryWrapper<CodeTemplate> buildQueryWrapper(LowerCodeTemplateQueryDto queryLowerCodeTemplateDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLowerCodeTemplateDto);
    }
}
