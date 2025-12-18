package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.RankAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.hanger.biz.RankBiz;
import com.cnatii.mom.hanger.dao.RankDao;
import com.cnatii.mom.hanger.entity.Rank;
import com.cnatii.mom.hanger.mapper.RankMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 人机排位主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Service
public class RankBizImpl extends ServiceImpl<RankDao, Rank> implements RankBiz {

    private final RankDao dao;

    @Autowired(required = false)
    public RankBizImpl(RankDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人机排位主表信息
     *
     * @param addRankDto 新增人机排位主表信息
     * @return 新增人机排位主表信息
     */
    @Override
    public Boolean add(RankAddDto addRankDto) {
        Rank info = RankMapper.INSTANCE.addDto2Entity(addRankDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人机排位主表信息
     *
     * @param addRankDtoList 批量新增人机排位主表信息
     * @return 批量新增人机排位主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<Rank> batchAdd(List<RankAddDto> addRankDtoList) {
        List<Rank> infoList = RankMapper.INSTANCE.addDtoList2Entity(addRankDtoList);

        int size = infoList.size();
        int count = 0;
        for (Rank info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));

            count += dao.insert(info);
        }
        if (size == count) {
            return infoList;
        }
        return null;
    }


    /**
     * 更新人机排位主表信息
     *
     * @param modifyRankDto 更新人机排位主表信息
     * @return 更新人机排位主表信息
     */
    @Override
    public Boolean update(RankModifyDto modifyRankDto) {
        Rank info = RankMapper.INSTANCE.modifyDto2Entity(modifyRankDto);

        UpdateWrapper<Rank> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Rank::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位主表信息
     *
     * @param id 人机排位主表Id
     * @return 删除人机排位主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Rank> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Rank::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位主表 信息
     *
     * @param queryRankDto 查询人机排位主表dto
     * @return 人机排位主表 信息
     */
    @Override
    public Rank queryByModel(RankQueryDto queryRankDto) {
        QueryWrapper<Rank> queryWrapper = buildQueryWrapper(queryRankDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位主表ID查询人机排位主表信息
     *
     * @param id 人机排位主表ID
     * @return 根据人机排位主表ID查询人机排位主表信息
     */
    @Override
    public Rank queryById(String id) {
        QueryWrapper<Rank> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Rank::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位主表列表（不分页）
     *
     * @param queryRankDto 查询人机排位主表dto
     * @return 人机排位主表列表
     */
    @Override
    public List<Rank> queryList(RankQueryDto queryRankDto) {

        // 1、查询人机排位主表列表信息
        return dao.selectList(buildQueryWrapper(queryRankDto));
    }


    /**
     * 分页查询人机排位主表列表
     *
     * @param queryRankDto 查询人机排位主表dto
     * @return 人机排位主表列表
     */
    @Override
    public PageInfo<RankViewDto> queryRankPage(RankQueryDto queryRankDto) {
        if (queryRankDto.getIndex() != null && queryRankDto.getSize() != null) {
            PageHelper.startPage(queryRankDto.getIndex(), queryRankDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人机排位主表列表信息
        List<Rank> infoList = dao.selectList(buildQueryWrapper(queryRankDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Rank> srcPageInfo = new PageInfo<>(infoList);

        return RankMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询人机排位主表条件信息
     *
     * @param queryRankDto 查询人机排位主表dto
     * @return 查询人机排位主表条件
     */
    private QueryWrapper<Rank> buildQueryWrapper(RankQueryDto queryRankDto) {
        QueryWrapper<Rank> queryWrapper = new QueryWrapper<>();

        extracted(queryRankDto, queryWrapper);

        if (StrUtil.isNotBlank(queryRankDto.getModelId())) {
            queryWrapper.eq("model_id", queryRankDto.getModelId());
        }

        extracted1(queryRankDto, queryWrapper);

        if (StrUtil.isNotBlank(queryRankDto.getColor())) {
            queryWrapper.like("color", queryRankDto.getColor());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqColor())) {
            queryWrapper.eq("color", queryRankDto.getEqColor());
        }

        extracted2(queryRankDto, queryWrapper);

        extracted3(queryRankDto, queryWrapper);

        if (StrUtil.isBlank(queryRankDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryRankDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted3(RankQueryDto queryRankDto, QueryWrapper<Rank> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankDto.getUpdateName())) {
            queryWrapper.like("update_name", queryRankDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryRankDto.getEqUpdateName());
        }


        if (queryRankDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryRankDto.getUpdateTime());
        }
        if (queryRankDto.getStartProductDate() != null) {
            queryWrapper.gt("product_date", queryRankDto.getStartProductDate());
        }
        if (queryRankDto.getEndProductDate() != null) {
            queryWrapper.lt("product_date", queryRankDto.getEndProductDate());
        }
        if (queryRankDto.getProductDate() != null) {
            queryWrapper.eq("product_date", queryRankDto.getProductDate());
        }
        if (queryRankDto.getNullProductDateFlag() != null) {
            queryWrapper.isNull("product_date");
        }
        if (queryRankDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryRankDto.getDelFlag());
        }

        // 创建时间条件
        if (queryRankDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryRankDto.getStartCreateTime());
        }
        if (queryRankDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryRankDto.getEndCreateTime());
        }
    }

    private void extracted2(RankQueryDto queryRankDto, QueryWrapper<Rank> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankDto.getArticleNo())) {
            queryWrapper.eq("article_no", queryRankDto.getArticleNo());
        }
        if (CollUtil.isNotEmpty(queryRankDto.getArticleNoList())) {
            queryWrapper.in("article_no", queryRankDto.getArticleNoList());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryRankDto.getEqArticleNo());
        }
        if (StrUtil.isNotBlank(queryRankDto.getLikeArticleNo())) {
            queryWrapper.like("article_no", queryRankDto.getLikeArticleNo());
        }

        if (queryRankDto.getStatus() != null) {
            queryWrapper.eq("status", queryRankDto.getStatus());
        }
        if (queryRankDto.getNeStatus() != null) {
            queryWrapper.ne("status", queryRankDto.getNeStatus());
        }

        if (CollUtil.isNotEmpty(queryRankDto.getStatusList())) {
            queryWrapper.in("status", queryRankDto.getStatusList());
        }


        if (StrUtil.isNotBlank(queryRankDto.getCreator())) {
            queryWrapper.like("creator", queryRankDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqCreator())) {
            queryWrapper.eq("creator", queryRankDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryRankDto.getCreateName())) {
            queryWrapper.like("create_name", queryRankDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryRankDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryRankDto.getUpdater())) {
            queryWrapper.like("updater", queryRankDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryRankDto.getEqUpdater());
        }
    }

    private void extracted1(RankQueryDto queryRankDto, QueryWrapper<Rank> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankDto.getEqModelId())) {
            queryWrapper.eq("model_id", queryRankDto.getEqModelId());
        }
        if (StrUtil.isNotBlank(queryRankDto.getNeModelId())) {
            queryWrapper.ne("model_id", queryRankDto.getNeModelId());
        }

        if (CollUtil.isNotEmpty(queryRankDto.getModelIdList())) {
            queryWrapper.in("model_id", queryRankDto.getModelIdList());
        }

        if (StrUtil.isNotBlank(queryRankDto.getModelCode())) {
            queryWrapper.like("model_code", queryRankDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryRankDto.getEqModelCode());
        }
        if (CollUtil.isNotEmpty(queryRankDto.getModelCodeList())) {
            queryWrapper.in("model_code", queryRankDto.getModelCodeList());
        }

        if (StrUtil.isNotBlank(queryRankDto.getStyleClassifyId())) {
            queryWrapper.like("style_classify_id", queryRankDto.getStyleClassifyId());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqStyleClassifyId())) {
            queryWrapper.eq("style_classify_id", queryRankDto.getEqStyleClassifyId());
        }


        if (StrUtil.isNotBlank(queryRankDto.getStyleClassifyName())) {
            queryWrapper.like("style_classify_name", queryRankDto.getStyleClassifyName());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqStyleClassifyName())) {
            queryWrapper.eq("style_classify_name", queryRankDto.getEqStyleClassifyName());
        }
        if (StrUtil.isNotBlank(queryRankDto.getStageCode())) {
            queryWrapper.eq("stage_code", queryRankDto.getStageCode());
        }
        if (StrUtil.isNotBlank(queryRankDto.getQuarterCode())) {
            queryWrapper.eq("quarter_code", queryRankDto.getQuarterCode());
        }
        if (queryRankDto.getBlankQuarterFlag() != null) {
            queryWrapper.isNull("quarter_code");
        }
        if (queryRankDto.getBlankStageFlag() != null) {
            queryWrapper.isNull("stage_code");
        }
    }

    private void extracted(RankQueryDto queryRankDto, QueryWrapper<Rank> queryWrapper) {
        if (StrUtil.isNotBlank(queryRankDto.getId())) {
            queryWrapper.eq("id", queryRankDto.getId());
        }

        if (CollUtil.isNotEmpty(queryRankDto.getIdList())) {
            queryWrapper.in("id", queryRankDto.getIdList());
        }
        if (StrUtil.isNotBlank(queryRankDto.getNeId())) {
            queryWrapper.ne("id", queryRankDto.getNeId());
        }

        if (StrUtil.isNotBlank(queryRankDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryRankDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryRankDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryRankDto.getLineId())) {
            queryWrapper.eq("line_id", queryRankDto.getLineId());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqLineId())) {
            queryWrapper.eq("line_id", queryRankDto.getEqLineId());
        }
        if (CollUtil.isNotEmpty(queryRankDto.getLineIdList())) {
            queryWrapper.in("line_id", queryRankDto.getLineIdList());
        }


        if (StrUtil.isNotBlank(queryRankDto.getLineName())) {
            queryWrapper.like("line_name", queryRankDto.getLineName());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqLineName())) {
            queryWrapper.eq("line_name", queryRankDto.getEqLineName());
        }

        if (StrUtil.isNotBlank(queryRankDto.getDeptId())) {
            queryWrapper.eq("dept_id", queryRankDto.getDeptId());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqDeptId())) {
            queryWrapper.eq("dept_id", queryRankDto.getEqDeptId());
        }


        if (StrUtil.isNotBlank(queryRankDto.getDeptName())) {
            queryWrapper.like("dept_name", queryRankDto.getDeptName());
        }
        if (StrUtil.isNotBlank(queryRankDto.getEqDeptName())) {
            queryWrapper.eq("dept_name", queryRankDto.getEqDeptName());
        }
    }
}
