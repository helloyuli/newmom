package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailViewDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.InstructSpreaderDetailBiz;
import com.cnatii.mom.crop.dao.InstructSpreaderDetailDao;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.entity.InstructSpreaderDetail;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 拉布记录详情 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Service
public class InstructSpreaderDetailBizImpl extends ServiceImpl<InstructSpreaderDetailDao, InstructSpreaderDetail> implements InstructSpreaderDetailBiz {

    private final InstructSpreaderDetailDao dao;

    @Autowired(required = false)
    public InstructSpreaderDetailBizImpl(InstructSpreaderDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增拉布记录详情信息
     *
     * @param addInstructSpreaderDetailDto 新增拉布记录详情信息
     * @return 新增拉布记录详情信息
     */
    @Override
    public Boolean add(InstructSpreaderDetailAddDto addInstructSpreaderDetailDto) {
        InstructSpreaderDetail info = InstructSpreaderDetailMapper.INSTANCE.addDto2Entity(addInstructSpreaderDetailDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setCropCode(StringUtils.defaultString(info.getCropCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        if (info.getReportStatus() == null) {
            info.setReportStatus(Boolean.FALSE);
        }
        boolean b = dao.insert(info) > 0;
        if (b) {
            addInstructSpreaderDetailDto.setId(info.getId());
        }
        return b;
    }


    /**
     * 批量新增拉布记录详情信息
     *
     * @param addInstructSpreaderDetailDtoList 批量新增拉布记录详情信息
     * @return 批量新增拉布记录详情信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructSpreaderDetailAddDto> addInstructSpreaderDetailDtoList) {
        List<InstructSpreaderDetail> infoList = InstructSpreaderDetailMapper.INSTANCE.addDtoList2Entity(addInstructSpreaderDetailDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructSpreaderDetail info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));
            if (info.getReportStatus() == null) {
                info.setReportStatus(Boolean.FALSE);
            }

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新拉布记录详情信息
     *
     * @param modifyInstructSpreaderDetailDto 更新拉布记录详情信息
     * @return 更新拉布记录详情信息
     */
    @Override
    public Boolean update(InstructSpreaderDetailModifyDto modifyInstructSpreaderDetailDto) {
        InstructSpreaderDetail info = InstructSpreaderDetailMapper.INSTANCE.modifyDto2Entity(modifyInstructSpreaderDetailDto);

        UpdateWrapper<InstructSpreaderDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructSpreaderDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除拉布记录详情信息
     *
     * @param id 拉布记录详情Id
     * @return 删除拉布记录详情信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructSpreaderDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSpreaderDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询拉布记录详情 信息
     *
     * @param queryInstructSpreaderDetailDto 查询拉布记录详情dto
     * @return 拉布记录详情 信息
     */
    @Override
    public InstructSpreaderDetail queryByModel(InstructSpreaderDetailQueryDto queryInstructSpreaderDetailDto) {
        QueryWrapper<InstructSpreaderDetail> queryWrapper = buildQueryWrapper(queryInstructSpreaderDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据拉布记录详情ID查询拉布记录详情信息
     *
     * @param id 拉布记录详情ID
     * @return 根据拉布记录详情ID查询拉布记录详情信息
     */
    @Override
    public InstructSpreaderDetail queryById(String id) {
        QueryWrapper<InstructSpreaderDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSpreaderDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询拉布记录详情列表（不分页）
     *
     * @param queryInstructSpreaderDetailDto 查询拉布记录详情dto
     * @return 拉布记录详情列表
     */
    @Override
    public List<InstructSpreaderDetail> queryList(InstructSpreaderDetailQueryDto queryInstructSpreaderDetailDto) {

        // 1、查询拉布记录详情列表信息
        return dao.selectList(buildQueryWrapper(queryInstructSpreaderDetailDto));
    }


    /**
     * 分页查询拉布记录详情列表
     *
     * @param queryInstructSpreaderDetailDto 查询拉布记录详情dto
     * @return 拉布记录详情列表
     */
    @Override
    public PageInfo<InstructSpreaderDetailViewDto> queryInstructSpreaderDetailPage(InstructSpreaderDetailQueryDto queryInstructSpreaderDetailDto) {
        if (queryInstructSpreaderDetailDto.getIndex() != null && queryInstructSpreaderDetailDto.getSize() != null) {
            PageHelper.startPage(queryInstructSpreaderDetailDto.getIndex(), queryInstructSpreaderDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询拉布记录详情列表信息
        List<InstructSpreaderDetail> infoList = dao.selectList(buildQueryWrapper(queryInstructSpreaderDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructSpreaderDetail> srcPageInfo = new PageInfo<>(infoList);

        return InstructSpreaderDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<InstructSpreaderDetail> buildQueryWrapper(InstructSpreaderDetailQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
