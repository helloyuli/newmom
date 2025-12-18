package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ReportRecordBiz;
import com.cnatii.mom.product.dao.ReportRecordDao;
import com.cnatii.mom.product.entity.ReportRecord;
import com.cnatii.mom.product.mapper.ReportRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 报工记录表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Service
public class ReportRecordBizImpl extends ServiceImpl<ReportRecordDao, ReportRecord> implements ReportRecordBiz {

    private final ReportRecordDao dao;
    @Resource
    private ModelBiz modelBiz;
    @Resource
    private DataProcessLibClient processLibClient;

    @Autowired(required = false)
    public ReportRecordBizImpl(ReportRecordDao dao) {
        this.dao = dao;
    }


    /**
     * 新增报工记录表信息
     *
     * @param addReportRecordDto 新增报工记录表信息
     * @return 新增报工记录表信息
     */
    @Override
    public Boolean add(ReportRecordAddDto addReportRecordDto) {
        ReportRecord info = ReportRecordMapper.INSTANCE.addDto2Entity(addReportRecordDto);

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
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增报工记录表信息
     *
     * @param addReportRecordDtoList 批量新增报工记录表信息
     * @return 批量新增报工记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ReportRecordAddDto> addReportRecordDtoList) {
        List<ReportRecord> infoList = ReportRecordMapper.INSTANCE.addDtoList2Entity(addReportRecordDtoList);
        int size = infoList.size();
        List<ReportRecord> addList = new ArrayList<>(size);
        int count = 0;
        for (ReportRecord info : infoList) {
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
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));
            addList.add(info);
            //count += dao.insert(info);
        }
        return Db.saveBatch(addList);
    }


    /**
     * 更新报工记录表信息
     *
     * @param modifyReportRecordDto 更新报工记录表信息
     * @return 更新报工记录表信息
     */
    @Override
    public Boolean update(ReportRecordModifyDto modifyReportRecordDto) {
        ReportRecord info = ReportRecordMapper.INSTANCE.modifyDto2Entity(modifyReportRecordDto);

        UpdateWrapper<ReportRecord> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ReportRecord::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除报工记录表信息
     *
     * @param id 报工记录表Id
     * @return 删除报工记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ReportRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecord::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询报工记录表 信息
     *
     * @param queryReportRecordDto 查询报工记录表dto
     * @return 报工记录表 信息
     */
    @Override
    public ReportRecord queryByModel(ReportRecordQueryDto queryReportRecordDto) {
        QueryWrapper<ReportRecord> queryWrapper = buildQueryWrapper(queryReportRecordDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据报工记录表ID查询报工记录表信息
     *
     * @param id 报工记录表ID
     * @return 根据报工记录表ID查询报工记录表信息
     */
    @Override
    public ReportRecord queryById(String id) {
        QueryWrapper<ReportRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecord::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询报工记录表列表（不分页）
     *
     * @param queryReportRecordDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    @Override
    public List<ReportRecord> queryList(ReportRecordQueryDto queryReportRecordDto) {

        // 1、查询报工记录表列表信息
        return dao.selectList(buildQueryWrapper(queryReportRecordDto));
    }

    @Override
    public List<ReportRecord> querySomeColumnList(ReportRecordQueryDto queryDto) {
        QueryWrapper<ReportRecord> queryWrapper = buildQueryWrapper(queryDto);
        queryWrapper.select("user_name, create_time, report_count");
        return dao.selectList(queryWrapper);
    }

    /**
     * 根据条件查询报工数量并按照工序代码分组
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecord }>
     */
    @Override
    public List<ReportRecord> queryCountByProcessCode(ReportRecordQueryDto queryDto) {
        QueryWrapper<ReportRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("process_lib_code", "sum(report_count) as report_count");
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("model_id", queryDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.eq("article_no", queryDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryDto.getEqMeasures())) {
            queryWrapper.eq("measures", queryDto.getEqMeasures());
        }
        if (queryDto.getReportType() != null) {
            queryWrapper.eq("report_type", queryDto.getReportType());
        }
        if (queryDto.getPrintNextId() != null) {
            queryWrapper.eq("print_next_id", queryDto.getPrintNextId());
        }
        if (StrUtil.isNotBlank(queryDto.getPrintId())) {
            queryWrapper.eq("print_id", queryDto.getPrintId());
        }
        queryWrapper.groupBy("process_lib_code");
        return dao.selectList(queryWrapper);
    }


    /**
     * 分页查询报工记录表列表
     *
     * @param queryReportRecordDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    @Override
    public PageInfo<ReportRecordViewDto> queryReportRecordPage(ReportRecordQueryDto queryReportRecordDto) {
        if (queryReportRecordDto.getIndex() != null && queryReportRecordDto.getSize() != null) {
            PageHelper.startPage(queryReportRecordDto.getIndex(), queryReportRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询报工记录表列表信息
        List<ReportRecord> infoList = dao.selectList(buildQueryWrapper(queryReportRecordDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReportRecord> srcPageInfo = new PageInfo<>(infoList);

        return ReportRecordMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<ReportRecord> groupByData(String date, boolean flag) {
        QueryWrapper<ReportRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecord::getReportType, InspectTypeEnum.HANGER_LINE_OUT.getCode());
        if (StringUtils.isNotEmpty(date)) {
            queryWrapper.eq("report_date", date);
        }

        List<String> goupList = new ArrayList<>(List.of("tenant_id", "model_id",
                "model_colour_group_id", "article_no", "process_lib_id", "process_lib_code", "process_lib_name",
                "workshop_id", "workshop_code", "workshop_name", "product_line_id", "product_dept_id",
                "user_id", "report_date"));
        if (flag) {
            goupList.add("print_next_id");
            goupList.add("measures");
        }
        List<String> list = new ArrayList<>(goupList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(goupList);
        return dao.selectList(queryWrapper);
    }

    @Override
    public List<ReportRecordViewDto> queryReportRecordPageGroupBH(ReportRecordQueryDto queryReportRecordDto) {
        List<String> bhList = List.of("model_id", "model_code",
                "model_colour_group_id", "colour_details", "article_no", "print_next_id", "measures", "model_part_code", "model_part_name",
                "report_date", "user_id", "report_type", "item_colour");
        QueryWrapper<ReportRecord> queryWrapper = this.noSortQueryWrapper(queryReportRecordDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        queryWrapper.orderByDesc("report_date");
        List<ReportRecord> infoList = dao.selectList(queryWrapper);
        return ReportRecordMapper.INSTANCE.entityList2ViewDtoList(infoList);
    }

    @Override
    public PageInfo<ReportRecordViewDto> queryRecordPageGroupBHOne(ReportRecordQueryDto queryReportRecordDto) {
        if (queryReportRecordDto.getIndex() != null && queryReportRecordDto.getSize() != null) {
            PageHelper.startPage(queryReportRecordDto.getIndex(), queryReportRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        List<String> bhList = List.of("model_id", "model_code",
                "report_date", "user_id", "report_type");
        QueryWrapper<ReportRecord> queryWrapper = this.noSortQueryWrapper(queryReportRecordDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        queryWrapper.orderByDesc("report_date");
        List<ReportRecord> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return new PageInfo<>();
        }
        return ReportRecordMapper.INSTANCE.entityPage2ViewPage(new PageInfo<>(infoList));
    }

    @Override
    public List<ReportRecord> queryGroup(ReportRecordQueryDto recordQueryDto) {
        List<String> bhList = List.of("print_next_id");
        QueryWrapper<ReportRecord> queryWrapper = this.noSortQueryWrapper(recordQueryDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        List<ReportRecord> infoList = dao.selectList(queryWrapper);
        return infoList;
    }

    @Override
    public PageInfo<ReportRecordViewDto> queryPageGroupOne(ReportRecordQueryDto queryReportRecordDto) {
        if (queryReportRecordDto.getIndex() != null && queryReportRecordDto.getSize() != null) {
            PageHelper.startPage(queryReportRecordDto.getIndex(), queryReportRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        List<String> bhList = List.of("model_id", "model_code", "report_date", "user_id", "report_type");
        QueryWrapper<ReportRecord> queryWrapper = this.noSortQueryWrapper(queryReportRecordDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        queryWrapper.orderByDesc("report_date");
        List<ReportRecord> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return new PageInfo<>();
        }
        return ReportRecordMapper.INSTANCE.entityPage2ViewPage(new PageInfo<>(infoList));
    }

    @Override
    public List<ReportRecord> queryPageGroupTwo(ReportRecordQueryDto cropQueryDto) {
        List<String> bhList = List.of("model_id", "model_code", "process_lib_code", "process_lib_name", "print_next_id", "measures",
                "report_date", "user_id", "report_type", "item_colour");
        QueryWrapper<ReportRecord> queryWrapper = this.noSortQueryWrapper(cropQueryDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        queryWrapper.orderByDesc("report_date");
        List<ReportRecord> infoList = dao.selectList(queryWrapper);
        return infoList;
    }

    @Override
    public PageInfo<ReportRecordViewDto> queryReportRecordGroupByPart(ReportRecordQueryDto queryReportRecordDto) {
        if (queryReportRecordDto.getIndex() != null && queryReportRecordDto.getSize() != null) {
            PageHelper.startPage(queryReportRecordDto.getIndex(), queryReportRecordDto.getSize());
        }
        List<String> bhList = List.of("model_code", "article_no", "colour_details", "measures", "print_next_id", "bed_number", "print_flow_direction", "model_part_name");
        QueryWrapper<ReportRecord> queryWrapper = this.noSortQueryWrapper(queryReportRecordDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("max(user_name) user_name");
        list.add("sum(print_number) print_number");
        list.add("sum(report_count) report_count");
        list.add("max(report_date) report_date");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        queryWrapper.orderByAsc("model_code").orderByAsc("print_next_id").orderByAsc("bed_number");
        List<ReportRecord> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return new PageInfo<>();
        }
        return ReportRecordMapper.INSTANCE.entityPage2ViewPage(new PageInfo<>(infoList));
    }

    @Override
    public List<ReportRecordViewDto> queryReportRecordListGroupByPart(ReportRecordQueryDto queryReportRecordDto) {
        List<String> bhList = List.of("model_code", "article_no", "colour_details", "measures", "print_next_id", "bed_number", "print_flow_direction", "model_part_name");
        QueryWrapper<ReportRecord> queryWrapper = this.noSortQueryWrapper(queryReportRecordDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("max(user_name) user_name");
        list.add("sum(print_number) print_number");
        list.add("sum(report_count) report_count");
        list.add("max(report_date) report_date");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        queryWrapper.orderByAsc("print_next_id").orderByAsc("bed_number");
        List<ReportRecord> infoList = dao.selectList(queryWrapper);
        return ReportRecordMapper.INSTANCE.entityList2ViewDtoList(infoList);
    }

    /**
     * 按款查询报工总计
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordViewDto }>
     */
    @Override
    public List<ReportRecordViewDto> querySumCountByModelId(ReportRecordQueryDto queryDto) {
        QueryWrapper<ReportRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("model_id", "print_next_id", "print_part_code", "sum(report_count) as report_count");
        if (StrUtil.isNotBlank(queryDto.getStartReportDate())) {
            queryWrapper.ge("report_date", queryDto.getStartReportDate());
        }
        if (StrUtil.isNotBlank(queryDto.getEndReportDate())) {
            queryWrapper.le("report_date", queryDto.getEndReportDate());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("model_code", queryDto.getModelCode());
        }
        if (queryDto.getReportType() != null) {
            queryWrapper.eq("report_type", queryDto.getReportType());
        }
        queryWrapper.groupBy("model_id", "print_next_id", "print_part_code");
        List<ReportRecord> reportRecords = dao.selectList(queryWrapper);
        return ReportRecordMapper.INSTANCE.entityList2ViewDtoList(reportRecords);
    }

    /**
     * 查询指定工序报工总计
     *
     * @param queryDto 查询dto
     * @return {@link ReportRecordViewDto }
     */
    @Override
    public ReportRecordViewDto querySumCountByProcess(ReportRecordQueryDto queryDto) {
        QueryWrapper<ReportRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("sum(report_count) as report_count");
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("model_id", queryDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.eq("article_no", queryDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryDto.getProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryDto.getProcessLibCode());
        }
        if (queryDto.getNextId() != null) {
            queryWrapper.eq("print_next_id", queryDto.getNextId());
        }
        if (queryDto.getReportType() != null) {
            queryWrapper.eq("report_type", queryDto.getReportType());
        }
        ReportRecord reportRecords = dao.selectOne(queryWrapper);
        return ReportRecordMapper.INSTANCE.entity2ViewDto(reportRecords);
    }


    /**
     * 组装查询报工记录表条件信息
     *
     * @param queryReportRecordDto 查询报工记录表dto
     * @return 查询报工记录表条件
     */
    private QueryWrapper<ReportRecord> buildQueryWrapper(ReportRecordQueryDto queryReportRecordDto) {

        QueryWrapper<ReportRecord> queryWrapper = this.noSortQueryWrapper(queryReportRecordDto);

        if (queryReportRecordDto.getSortStatus() == null || queryReportRecordDto.getSortStatus()) {
            if (StrUtil.isBlank(queryReportRecordDto.getSortColumn())) {
                queryWrapper.orderByDesc("create_time");
                queryWrapper.orderByDesc("id");
            } else {
                List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryReportRecordDto.getSortColumn());
                if (CollUtil.isNotEmpty(commonSortDtoList)) {
                    for (CommonSortDto sortDto : commonSortDtoList) {
                        queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                    }
                }
            }
        }


//        if (StringUtils.isNotEmpty(queryReportRecordDto.getOrderBy())) {
//            queryWrapper.orderByDesc(queryReportRecordDto.getOrderBy());
//        } else {
//            queryWrapper.orderByDesc("create_time");
//            queryWrapper.orderByDesc("id");
//        }

        return queryWrapper;
    }

    private QueryWrapper<ReportRecord> noSortQueryWrapper(ReportRecordQueryDto queryReportRecordDto) {
        if (StringUtils.isNotBlank(queryReportRecordDto.getModelCode())) {
            List<String> modelIdList = modelBiz.queryIdList(ModelQueryDto.builder()
                    .likeModelCode(queryReportRecordDto.getModelCode())
                    .build());
            if (CollUtil.isEmpty(modelIdList)) {
                throw new ServiceException("查询的款号不存在");
            }
            queryReportRecordDto.setModelIdList(modelIdList);
        }
        if (StringUtils.isNotBlank(queryReportRecordDto.getProcessLibName())
                || StringUtils.isNotBlank(queryReportRecordDto.getProcessLibCode())
                || StringUtils.isNotBlank(queryReportRecordDto.getEqProcessLibCode())) {
            List<String> processLibIdList = processLibClient.queryIdList(DataProcessLibQueryDto.builder()
                    .processCode(queryReportRecordDto.getProcessLibCode())
                    .eqProcessCode(queryReportRecordDto.getEqProcessLibCode())
                    .processName(queryReportRecordDto.getProcessLibName())
                    .build());
            if (CollUtil.isEmpty(processLibIdList)) {
                throw new ServiceException("查询的工序不存在");
            }
            queryReportRecordDto.setProcessLibIdList(processLibIdList);
        }
        QueryWrapper<ReportRecord> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryReportRecordDto);
        // 裁片名称
        if (StrUtil.isNotBlank(queryReportRecordDto.getModelPartName())) {
            queryWrapper.like("model_part_name", queryReportRecordDto.getModelPartName());
        }

        if (CollUtil.isNotEmpty(queryReportRecordDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryReportRecordDto.getGroupByColumns());
        }

        return queryWrapper;
    }

}
