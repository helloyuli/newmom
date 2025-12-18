package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ReportGroupPrintAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupPrintModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupPrintQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupPrintViewDto;
import com.cnatii.mom.product.biz.ReportGroupPrintBiz;
import com.cnatii.mom.product.dao.ReportGroupPrintDao;
import com.cnatii.mom.product.entity.ReportGroupPrint;
import com.cnatii.mom.product.mapper.ReportGroupPrintMapper;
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
 * 报工汇总查询表 服务实现类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
@Service
public class ReportGroupPrintBizImpl extends ServiceImpl<ReportGroupPrintDao, ReportGroupPrint> implements ReportGroupPrintBiz {

    private final ReportGroupPrintDao dao;

    @Autowired(required = false)
    public ReportGroupPrintBizImpl(ReportGroupPrintDao dao) {
        this.dao = dao;
    }


    /**
     * 新增报工汇总查询表信息
     *
     * @param addReportGroupPrintDto 新增报工汇总查询表信息
     * @return 新增报工汇总查询表信息
     */
    @Override
    public Boolean add(ReportGroupPrintAddDto addReportGroupPrintDto) {
        ReportGroupPrint info = ReportGroupPrintMapper.INSTANCE.addDto2Entity(addReportGroupPrintDto);
        if (addReportGroupPrintDto.getIsAutoFillSpecial() != null && addReportGroupPrintDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addReportGroupPrintDto.getIsAutoFill() != null && addReportGroupPrintDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
        info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
        info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setProductLineId(StringUtils.defaultString(info.getProductLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setReportDate(StringUtils.defaultString(info.getReportDate()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增报工汇总查询表信息
     *
     * @param addReportGroupPrintDtoList 批量新增报工汇总查询表信息
     * @return 批量新增报工汇总查询表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ReportGroupPrintAddDto> addReportGroupPrintDtoList) {
        List<ReportGroupPrint> infoList = ReportGroupPrintMapper.INSTANCE.addDtoList2Entity(addReportGroupPrintDtoList);
        if (addReportGroupPrintDtoList.get(0).getIsAutoFill() != null && addReportGroupPrintDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addReportGroupPrintDtoList.get(0).getIsAutoFillSpecial() != null && addReportGroupPrintDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ReportGroupPrint info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
            info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setProductLineId(StringUtils.defaultString(info.getProductLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setReportDate(StringUtils.defaultString(info.getReportDate()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新报工汇总查询表信息
     *
     * @param modifyReportGroupPrintDto 更新报工汇总查询表信息
     * @return 更新报工汇总查询表信息
     */
    @Override
    public Boolean update(ReportGroupPrintModifyDto modifyReportGroupPrintDto) {
        ReportGroupPrint info = ReportGroupPrintMapper.INSTANCE.modifyDto2Entity(modifyReportGroupPrintDto);
        if (modifyReportGroupPrintDto.getIsAutoFillSpecial() != null && modifyReportGroupPrintDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyReportGroupPrintDto.getIsAutoFill() != null && modifyReportGroupPrintDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ReportGroupPrint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ReportGroupPrint::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除报工汇总查询表信息
     *
     * @param id 报工汇总查询表Id
     * @return 删除报工汇总查询表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ReportGroupPrint> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportGroupPrint::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询报工汇总查询表 信息
     *
     * @param queryReportGroupPrintDto 查询报工汇总查询表dto
     * @return 报工汇总查询表 信息
     */
    @Override
    public ReportGroupPrint queryByModel(ReportGroupPrintQueryDto queryReportGroupPrintDto) {
        QueryWrapper<ReportGroupPrint> queryWrapper = buildQueryWrapper(queryReportGroupPrintDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据报工汇总查询表ID查询报工汇总查询表信息
     *
     * @param id 报工汇总查询表ID
     * @return 根据报工汇总查询表ID查询报工汇总查询表信息
     */
    @Override
    public ReportGroupPrint queryById(String id) {
        QueryWrapper<ReportGroupPrint> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportGroupPrint::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询报工汇总查询表列表（不分页）
     *
     * @param queryReportGroupPrintDto 查询报工汇总查询表dto
     * @return 报工汇总查询表列表
     */
    @Override
    public List<ReportGroupPrint> queryList(ReportGroupPrintQueryDto queryReportGroupPrintDto) {

        // 1、查询报工汇总查询表列表信息
        return dao.selectList(buildQueryWrapper(queryReportGroupPrintDto));
    }


    /**
     * 分页查询报工汇总查询表列表
     *
     * @param queryReportGroupPrintDto 查询报工汇总查询表dto
     * @return 报工汇总查询表列表
     */
    @Override
    public PageInfo<ReportGroupPrintViewDto> queryReportGroupPrintPage(ReportGroupPrintQueryDto queryReportGroupPrintDto) {
        if (queryReportGroupPrintDto.getIndex() != null && queryReportGroupPrintDto.getSize() != null) {
            PageHelper.startPage(queryReportGroupPrintDto.getIndex(), queryReportGroupPrintDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询报工汇总查询表列表信息
        List<ReportGroupPrint> infoList = dao.selectList(buildQueryWrapper(queryReportGroupPrintDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReportGroupPrint> srcPageInfo = new PageInfo<>(infoList);

        return ReportGroupPrintMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public PageInfo<ReportGroupPrintViewDto> queryPageGroupOne(ReportGroupPrintQueryDto printQueryDto) {
        if (printQueryDto.getIndex() != null && printQueryDto.getSize() != null) {
            PageHelper.startPage(printQueryDto.getIndex(), printQueryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        List<String> bhList = List.of("model_id", "model_code", "user_id", "article_no");
        QueryWrapper<ReportGroupPrint> queryWrapper = this.noSortQueryWrapper(printQueryDto);
        List<String> list = new ArrayList<>(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
//        queryWrapper.orderByDesc("report_date");
        List<ReportGroupPrint> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return new PageInfo<>();
        }
        return ReportGroupPrintMapper.INSTANCE.entityPage2ViewPage(new PageInfo<>(infoList));
    }

    private QueryWrapper<ReportGroupPrint> noSortQueryWrapper(ReportGroupPrintQueryDto queryReportGroupPrintDto) {

        return QueryWrapperUtil.buildQueryWrapperNoSort(queryReportGroupPrintDto);
    }


    /**
     * 组装查询报工汇总查询表条件信息
     *
     * @param queryReportGroupPrintDto 查询报工汇总查询表dto
     * @return 查询报工汇总查询表条件
     */
    private QueryWrapper<ReportGroupPrint> buildQueryWrapper(ReportGroupPrintQueryDto queryReportGroupPrintDto) {

        QueryWrapper<ReportGroupPrint> queryWrapper = this.noSortQueryWrapper(queryReportGroupPrintDto);

        if (StrUtil.isBlank(queryReportGroupPrintDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryReportGroupPrintDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
        return queryWrapper;
    }
}
