package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.ReportRecordFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ReportRecordFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ReportRecordFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ReportRecordFlowViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.ReportRecordFlowBiz;
import com.cnatii.mom.hanger.dao.ReportRecordFlowDao;
import com.cnatii.mom.hanger.entity.ReportRecordFlow;
import com.cnatii.mom.hanger.mapper.ReportRecordFlowMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 线外单件流报工表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Service
public class ReportRecordFlowBizImpl extends ServiceImpl<ReportRecordFlowDao, ReportRecordFlow> implements ReportRecordFlowBiz {

    private final ReportRecordFlowDao dao;

    @Autowired(required = false)
    public ReportRecordFlowBizImpl(ReportRecordFlowDao dao) {
        this.dao = dao;
    }


    /**
     * 新增线外单件流报工表信息
     *
     * @param addReportRecordFlowDto 新增线外单件流报工表信息
     * @return 新增线外单件流报工表信息
     */
    @Override
    public Boolean add(ReportRecordFlowAddDto addReportRecordFlowDto) {
        ReportRecordFlow info = ReportRecordFlowMapper.INSTANCE.addDto2Entity(addReportRecordFlowDto);
        if (addReportRecordFlowDto.getIsAutoFillSpecial() != null && addReportRecordFlowDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addReportRecordFlowDto.getIsAutoFill() != null && addReportRecordFlowDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setReportDeptId(StringUtils.defaultString(info.getReportDeptId()));
        info.setReportDeptName(StringUtils.defaultString(info.getReportDeptName()));
        info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
        info.setReportPersonWorkNo(StringUtils.defaultString(info.getReportPersonWorkNo()));
        info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增线外单件流报工表信息
     *
     * @param addReportRecordFlowDtoList 批量新增线外单件流报工表信息
     * @return 批量新增线外单件流报工表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ReportRecordFlowAddDto> addReportRecordFlowDtoList) {
        List<ReportRecordFlow> infoList = ReportRecordFlowMapper.INSTANCE.addDtoList2Entity(addReportRecordFlowDtoList);
        if (addReportRecordFlowDtoList.get(0).getIsAutoFill() != null && addReportRecordFlowDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addReportRecordFlowDtoList.get(0).getIsAutoFillSpecial() != null && addReportRecordFlowDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ReportRecordFlow info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setReportDeptId(StringUtils.defaultString(info.getReportDeptId()));
            info.setReportDeptName(StringUtils.defaultString(info.getReportDeptName()));
            info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
            info.setReportPersonWorkNo(StringUtils.defaultString(info.getReportPersonWorkNo()));
            info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新线外单件流报工表信息
     *
     * @param modifyReportRecordFlowDto 更新线外单件流报工表信息
     * @return 更新线外单件流报工表信息
     */
    @Override
    public Boolean update(ReportRecordFlowModifyDto modifyReportRecordFlowDto) {
        ReportRecordFlow info = ReportRecordFlowMapper.INSTANCE.modifyDto2Entity(modifyReportRecordFlowDto);
        if (modifyReportRecordFlowDto.getIsAutoFillSpecial() != null && modifyReportRecordFlowDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyReportRecordFlowDto.getIsAutoFill() != null && modifyReportRecordFlowDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ReportRecordFlow> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ReportRecordFlow::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除线外单件流报工表信息
     *
     * @param id 线外单件流报工表Id
     * @return 删除线外单件流报工表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ReportRecordFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecordFlow::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询线外单件流报工表 信息
     *
     * @param queryReportRecordFlowDto 查询线外单件流报工表dto
     * @return 线外单件流报工表 信息
     */
    @Override
    public ReportRecordFlow queryByModel(ReportRecordFlowQueryDto queryReportRecordFlowDto) {
        QueryWrapper<ReportRecordFlow> queryWrapper = buildQueryWrapper(queryReportRecordFlowDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据线外单件流报工表ID查询线外单件流报工表信息
     *
     * @param id 线外单件流报工表ID
     * @return 根据线外单件流报工表ID查询线外单件流报工表信息
     */
    @Override
    public ReportRecordFlow queryById(String id) {
        QueryWrapper<ReportRecordFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecordFlow::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询线外单件流报工表列表（不分页）
     *
     * @param queryReportRecordFlowDto 查询线外单件流报工表dto
     * @return 线外单件流报工表列表
     */
    @Override
    public List<ReportRecordFlow> queryList(ReportRecordFlowQueryDto queryReportRecordFlowDto) {

        // 1、查询线外单件流报工表列表信息
        return dao.selectList(buildQueryWrapper(queryReportRecordFlowDto));
    }


    /**
     * 分页查询线外单件流报工表列表
     *
     * @param queryReportRecordFlowDto 查询线外单件流报工表dto
     * @return 线外单件流报工表列表
     */
    @Override
    public PageInfo<ReportRecordFlowViewDto> queryReportRecordFlowPage(ReportRecordFlowQueryDto queryReportRecordFlowDto) {
        if (queryReportRecordFlowDto.getIndex() != null && queryReportRecordFlowDto.getSize() != null) {
            PageHelper.startPage(queryReportRecordFlowDto.getIndex(), queryReportRecordFlowDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询线外单件流报工表列表信息
        List<ReportRecordFlow> infoList = dao.selectList(buildQueryWrapper(queryReportRecordFlowDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReportRecordFlow> srcPageInfo = new PageInfo<>(infoList);

        return ReportRecordFlowMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询当日报工数量
     *
     * @param queryDto 查询dto
     * @return {@link ReportRecordFlow }
     */
    @Override
    public ReportRecordFlow queryTodayReportNum(ReportRecordFlowQueryDto queryDto) {
        QueryWrapper<ReportRecordFlow> queryWrapper = this.buildQueryWrapper(queryDto);
        queryWrapper.select("sum(report_num) as report_num");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 分组查询线外单件流报工表列表
     *
     * @param reportRecordFlowQueryDto 查询dto
     * @return {@link ReportRecordFlow }
     */
    @Override
    public PageInfo<ReportRecordFlowViewDto> queryRecordFlowPageGroup(ReportRecordFlowQueryDto reportRecordFlowQueryDto) {
        if (reportRecordFlowQueryDto.getIndex() != null && reportRecordFlowQueryDto.getSize() != null) {
            PageHelper.startPage(reportRecordFlowQueryDto.getIndex(), reportRecordFlowQueryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        List<String> bhList = List.of("model_id", "model_code","article_no","color", "report_date");
        QueryWrapper<ReportRecordFlow> queryWrapper = this.getSortQueryWrapper(reportRecordFlowQueryDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_num) as report_num");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        queryWrapper.orderByDesc("report_date");
        List<ReportRecordFlow> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return new PageInfo<>();
        }
        return ReportRecordFlowMapper.INSTANCE.entityPage2ViewPage(new PageInfo<>(infoList));
    }

    /**
     * 查询线外单件流报工表列表
     *
     * @param queryDto 查询dto
     * @return {@link ReportRecordFlow }
     */
    @Override
    public List<ReportRecordFlowViewDto> queryRecordFlowList(ReportRecordFlowQueryDto queryDto) {
        List<String> bhList = List.of("model_id", "model_code",
                "article_no", "color", "measure", "workshop_code",  "workshop_name","process_code", "process_name",
                "report_date");
        QueryWrapper<ReportRecordFlow> queryWrapper = this.getSortQueryWrapper(queryDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_num) as report_num");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        queryWrapper.orderByDesc("report_date");
        List<ReportRecordFlow> infoList = dao.selectList(queryWrapper);
        return ReportRecordFlowMapper.INSTANCE.entityList2ViewDtoList(infoList);
    }


    /**
     * 组装查询线外单件流报工表条件信息
     *
     * @param queryReportRecordFlowDto 查询线外单件流报工表dto
     * @return 查询线外单件流报工表条件
     */
    private QueryWrapper<ReportRecordFlow> buildQueryWrapper(ReportRecordFlowQueryDto queryReportRecordFlowDto) {
        QueryWrapper<ReportRecordFlow> queryWrapper = getSortQueryWrapper(queryReportRecordFlowDto);

        if (StrUtil.isBlank(queryReportRecordFlowDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryReportRecordFlowDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private static QueryWrapper<ReportRecordFlow> getSortQueryWrapper(ReportRecordFlowQueryDto queryReportRecordFlowDto) {
        return QueryWrapperUtil.buildQueryWrapperNoSort(queryReportRecordFlowDto);
    }
}
