package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.LineUsageAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageViewDto;
import com.cnatii.mom.product.biz.LineUsageBiz;
import com.cnatii.mom.product.dao.LineUsageDao;
import com.cnatii.mom.product.entity.LineUsage;
import com.cnatii.mom.product.mapper.LineUsageMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 线用量 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Service
public class LineUsageBizImpl extends ServiceImpl<LineUsageDao, LineUsage> implements LineUsageBiz {

    private final LineUsageDao dao;

    @Autowired(required = false)
    public LineUsageBizImpl(LineUsageDao dao) {
        this.dao = dao;
    }


    /**
     * 新增线用量信息
     *
     * @param addLineUsageDto 新增线用量信息
     * @return 新增线用量信息
     */
    @Override
    public Boolean add(LineUsageAddDto addLineUsageDto) {
        LineUsage info = LineUsageMapper.INSTANCE.addDto2Entity(addLineUsageDto);
        if (addLineUsageDto.getIsAutoFillSpecial() != null && addLineUsageDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setKnitWovenDictionaryDetailName(StringUtils.defaultString(info.getKnitWovenDictionaryDetailName()));
        info.setKnitWovenDictionaryDetailCode(StringUtils.defaultString(info.getKnitWovenDictionaryDetailCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增线用量信息
     *
     * @param addLineUsageDtoList 批量新增线用量信息
     * @return 批量新增线用量信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LineUsageAddDto> addLineUsageDtoList) {
        List<LineUsage> infoList = LineUsageMapper.INSTANCE.addDtoList2Entity(addLineUsageDtoList);
        if (addLineUsageDtoList.get(0).getIsAutoFillSpecial() != null && addLineUsageDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (LineUsage info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setKnitWovenDictionaryDetailName(StringUtils.defaultString(info.getKnitWovenDictionaryDetailName()));
            info.setKnitWovenDictionaryDetailCode(StringUtils.defaultString(info.getKnitWovenDictionaryDetailCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新线用量信息
     *
     * @param modifyLineUsageDto 更新线用量信息
     * @return 更新线用量信息
     */
    @Override
    public Boolean update(LineUsageModifyDto modifyLineUsageDto) {
        LineUsage info = LineUsageMapper.INSTANCE.modifyDto2Entity(modifyLineUsageDto);
        if (modifyLineUsageDto.getIsAutoFillSpecial() != null && modifyLineUsageDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<LineUsage> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(LineUsage::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除线用量信息
     *
     * @param id 线用量Id
     * @return 删除线用量信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<LineUsage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineUsage::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询线用量 信息
     *
     * @param queryLineUsageDto 查询线用量dto
     * @return 线用量 信息
     */
    @Override
    public LineUsage queryByModel(LineUsageQueryDto queryLineUsageDto) {
        QueryWrapper<LineUsage> queryWrapper = buildQueryWrapper(queryLineUsageDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据线用量ID查询线用量信息
     *
     * @param id 线用量ID
     * @return 根据线用量ID查询线用量信息
     */
    @Override
    public LineUsage queryById(String id) {
        QueryWrapper<LineUsage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineUsage::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询线用量列表（不分页）
     *
     * @param queryLineUsageDto 查询线用量dto
     * @return 线用量列表
     */
    @Override
    public List<LineUsage> queryList(LineUsageQueryDto queryLineUsageDto) {

        // 1、查询线用量列表信息
        return dao.selectList(buildQueryWrapper(queryLineUsageDto));
    }


    /**
     * 分页查询线用量列表
     *
     * @param queryLineUsageDto 查询线用量dto
     * @return 线用量列表
     */
    @Override
    public PageInfo<LineUsageViewDto> queryLineUsagePage(LineUsageQueryDto queryLineUsageDto) {
        if (queryLineUsageDto.getIndex() != null && queryLineUsageDto.getSize() != null) {
            PageHelper.startPage(queryLineUsageDto.getIndex(), queryLineUsageDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询线用量列表信息
        List<LineUsage> infoList = dao.selectList(buildQueryWrapper(queryLineUsageDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<LineUsage> srcPageInfo = new PageInfo<>(infoList);

        PageInfo<LineUsageViewDto> res = LineUsageMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
        res.getList().forEach(lineUsage -> {
            lineUsage.setAuditStatusName(ObjectUtil.equal(1, lineUsage.getAuditStatus()) ? "待审核" : "已审核");
            // 设置按钮状态：1-待审核状态显示编辑和审核按钮，0-已审核状态显示详情和反审核按钮
            lineUsage.setBtnStatus(ObjectUtil.equal(1, lineUsage.getAuditStatus()) ? 1 : 0);
        });
        return res;
    }


    /**
     * 组装查询线用量条件信息
     *
     * @param queryLineUsageDto 查询线用量dto
     * @return 查询线用量条件
     */
    private QueryWrapper<LineUsage> buildQueryWrapper(LineUsageQueryDto queryLineUsageDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLineUsageDto);
    }
}
