package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ReportGroupAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ReportGroupBiz;
import com.cnatii.mom.product.dao.ReportGroupDao;
import com.cnatii.mom.product.entity.ReportGroup;
import com.cnatii.mom.product.mapper.ReportGroupMapper;
import com.cnatii.mom.product.vo.output.ReportYieldGetVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 报工汇总表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Service
public class ReportGroupBizImpl extends ServiceImpl<ReportGroupDao, ReportGroup> implements ReportGroupBiz {

    private final ReportGroupDao dao;

    @Autowired(required = false)
    public ReportGroupBizImpl(ReportGroupDao dao) {
        this.dao = dao;
    }


    /**
     * 新增报工汇总表信息
     *
     * @param addReportGroupDto 新增报工汇总表信息
     * @return 新增报工汇总表信息
     */
    @Override
    public Boolean add(ReportGroupAddDto addReportGroupDto) {
        ReportGroup info = ReportGroupMapper.INSTANCE.addDto2Entity(addReportGroupDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setProductLineId(StringUtils.defaultString(info.getProductLineId()));
        info.setReportDate(StringUtils.defaultString(info.getReportDate()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增报工汇总表信息
     *
     * @param addReportGroupDtoList 批量新增报工汇总表信息
     * @return 批量新增报工汇总表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ReportGroupAddDto> addReportGroupDtoList) {
        List<ReportGroup> infoList = ReportGroupMapper.INSTANCE.addDtoList2Entity(addReportGroupDtoList);
        int size = infoList.size();

        List<ReportGroup> addList = new ArrayList<>(size);

        for (ReportGroup info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setProductLineId(StringUtils.defaultString(info.getProductLineId()));
            info.setReportDate(StringUtils.defaultString(info.getReportDate()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));

            addList.add(info);
        }
        return Db.saveBatch(addList);
    }


    /**
     * 更新报工汇总表信息
     *
     * @param modifyReportGroupDto 更新报工汇总表信息
     * @return 更新报工汇总表信息
     */
    @Override
    public Boolean update(ReportGroupModifyDto modifyReportGroupDto) {
        ReportGroup info = ReportGroupMapper.INSTANCE.modifyDto2Entity(modifyReportGroupDto);

        UpdateWrapper<ReportGroup> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ReportGroup::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除报工汇总表信息
     *
     * @param id 报工汇总表Id
     * @return 删除报工汇总表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ReportGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportGroup::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询报工汇总表 信息
     *
     * @param queryReportGroupDto 查询报工汇总表dto
     * @return 报工汇总表 信息
     */
    @Override
    public ReportGroup queryByModel(ReportGroupQueryDto queryReportGroupDto) {
        QueryWrapper<ReportGroup> queryWrapper = buildQueryWrapper(queryReportGroupDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据报工汇总表ID查询报工汇总表信息
     *
     * @param id 报工汇总表ID
     * @return 根据报工汇总表ID查询报工汇总表信息
     */
    @Override
    public ReportGroup queryById(String id) {
        QueryWrapper<ReportGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportGroup::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询报工汇总表列表（不分页）
     *
     * @param queryReportGroupDto 查询报工汇总表dto
     * @return 报工汇总表列表
     */
    @Override
    public List<ReportGroup> queryList(ReportGroupQueryDto queryReportGroupDto) {

        // 1、查询报工汇总表列表信息
        return dao.selectList(buildQueryWrapper(queryReportGroupDto));
    }


    /**
     * 分页查询报工汇总表列表
     *
     * @param queryReportGroupDto 查询报工汇总表dto
     * @return 报工汇总表列表
     */
    @Override
    public PageInfo<ReportGroupViewDto> queryReportGroupPage(ReportGroupQueryDto queryReportGroupDto) {
        if (queryReportGroupDto.getIndex() != null && queryReportGroupDto.getSize() != null) {
            PageHelper.startPage(queryReportGroupDto.getIndex(), queryReportGroupDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询报工汇总表列表信息
        List<ReportGroup> infoList = dao.selectList(buildQueryWrapper(queryReportGroupDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReportGroup> srcPageInfo = new PageInfo<>(infoList);

        return ReportGroupMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean updateStatus(List<String> classAuditIdList, Byte status) {
        UpdateWrapper<ReportGroup> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().in(ReportGroup::getId, classAuditIdList).set(ReportGroup::getStatus, status)
                .set(ReportGroup::getAuditor, LoginHelper.getUserId()).set(ReportGroup::getAuditName, LoginHelper.getLoginUser().getNickname())
                .set(ReportGroup::getAuditTime, LocalDateTime.now());
        return dao.update(null, updateWrapper) > 0;
    }

    @Override
    public PageInfo<ReportGroupViewDto> queryReportGroupPageByGroup(ReportGroupQueryDto queryReportGroupDto) {
        if (queryReportGroupDto.getIndex() != null && queryReportGroupDto.getSize() != null) {
            PageHelper.startPage(queryReportGroupDto.getIndex(), queryReportGroupDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        QueryWrapper<ReportGroup> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(queryReportGroupDto.getProductLineId())) {
            queryWrapper.eq("product_line_id", queryReportGroupDto.getProductLineId());
        }
        if (StrUtil.isNotBlank(queryReportGroupDto.getReportDate())) {
            queryWrapper.eq("report_date", queryReportGroupDto.getReportDate());
        }
        if (queryReportGroupDto.getStatus() != null) {
            queryWrapper.eq("status", queryReportGroupDto.getStatus());
        }
        if (CollectionUtil.isNotEmpty(queryReportGroupDto.getProcessLibIdList())) {
            queryWrapper.in("process_lib_id", queryReportGroupDto.getProcessLibIdList());
        }
        queryWrapper.groupBy("product_line_id", "report_date");
        queryWrapper.select("product_line_id", "report_date");
        // 1、查询报工汇总表列表信息
        List<ReportGroup> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReportGroup> srcPageInfo = new PageInfo<>(infoList);

        return ReportGroupMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Long queryCount(ReportGroupQueryDto queryReportGroupDto) {
        return dao.selectCount(buildQueryWrapper(queryReportGroupDto));
    }

    @Override
    public PageInfo<ReportGroupViewDto> queryByGroupUser(ReportGroupQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        List<String> bhList = List.of("report_date", "user_id", "user_name", "work_no");
        QueryWrapper<ReportGroup> queryWrapper = this.noSortQueryWrapper(queryDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        List<ReportGroup> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return new PageInfo<>();
        }
        return ReportGroupMapper.INSTANCE.entityPage2ViewPage(new PageInfo<>(infoList));
    }

    @Override
    public List<ReportGroup> groupByModel(ReportGroupQueryDto groupQueryDto) {
        List<String> bhList = List.of("model_id", "model_code", "process_lib_id", "process_lib_code", "process_lib_name", "colour_details");
        QueryWrapper<ReportGroup> queryWrapper = this.noSortQueryWrapper(groupQueryDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        List<ReportGroup> infoList = dao.selectList(queryWrapper);
        return infoList;
    }

    @Override
    public PageInfo<ReportGroupViewDto> queryReportAuditPage(ReportGroupQueryDto queryVo) {
        queryVo.setStartIndex((queryVo.getIndex() - 1) * queryVo.getSize());
        queryVo.setEndIndex(queryVo.getSize());
        Integer count = dao.queryReportAuditCount(queryVo);
        if (count == null || count == 0) {
            return null;
        }
        List<ReportGroupViewDto> list = dao.queryReportAudit(queryVo);
        if (CollUtil.isEmpty(list)) {
            return null;
        }
        PageInfo<ReportGroupViewDto> srcPageInfo = new PageInfo<>(list);
        srcPageInfo.setPageSize(queryVo.getSize());
        srcPageInfo.setTotal(count);
        srcPageInfo.setPages(count % queryVo.getSize() == 0 ? count / queryVo.getSize() : count / queryVo.getSize() + 1);
        srcPageInfo.setPageNum(queryVo.getIndex());
        return srcPageInfo;
    }


    private QueryWrapper<ReportGroup> noSortQueryWrapper(ReportGroupQueryDto queryReportGroupDto) {
        return QueryWrapperUtil.buildQueryWrapperNoSort(queryReportGroupDto);
    }


    /**
     * 组装查询报工汇总表条件信息
     *
     * @param queryReportGroupDto 查询报工汇总表dto
     * @return 查询报工汇总表条件
     */
    private QueryWrapper<ReportGroup> buildQueryWrapper(ReportGroupQueryDto queryReportGroupDto) {

        QueryWrapper<ReportGroup> queryWrapper = this.noSortQueryWrapper(queryReportGroupDto);

        if (StrUtil.isBlank(queryReportGroupDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryReportGroupDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }
}
