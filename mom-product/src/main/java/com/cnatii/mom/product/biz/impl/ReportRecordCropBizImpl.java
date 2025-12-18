package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropViewDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ReportRecordCropBiz;
import com.cnatii.mom.product.dao.ReportRecordCropDao;
import com.cnatii.mom.product.entity.ReportRecordCrop;
import com.cnatii.mom.product.mapper.ReportRecordCropMapper;
import com.cnatii.mom.product.vo.output.ReportYieldGetVo;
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
 * 配套线外报工记录表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@Service
public class ReportRecordCropBizImpl extends ServiceImpl<ReportRecordCropDao, ReportRecordCrop> implements ReportRecordCropBiz {

    private final ReportRecordCropDao dao;
    @Resource
    private ModelBiz modelBiz;
    @Resource
    private DataProcessLibClient processLibClient;

    @Autowired(required = false)
    public ReportRecordCropBizImpl(ReportRecordCropDao dao) {
        this.dao = dao;
    }


    /**
     * 新增配套线外报工记录表信息
     *
     * @param addReportRecordCropDto 新增配套线外报工记录表信息
     * @return 新增配套线外报工记录表信息
     */
    @Override
    public Boolean add(ReportRecordCropAddDto addReportRecordCropDto) {
        ReportRecordCrop info = ReportRecordCropMapper.INSTANCE.addDto2Entity(addReportRecordCropDto);
        if (addReportRecordCropDto.getIsAutoFillSpecial() != null && addReportRecordCropDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addReportRecordCropDto.getIsAutoFill() != null && addReportRecordCropDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
        info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
        info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setProductLineId(StringUtils.defaultString(info.getProductLineId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setPrintId(StringUtils.defaultString(info.getPrintId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setPrintPartCode(StringUtils.defaultString(info.getPrintPartCode()));
        info.setPrintPackageNumber(StringUtils.defaultString(info.getPrintPackageNumber()));
        info.setPrintPiecesCopy(StringUtils.defaultString(info.getPrintPiecesCopy()));
        info.setPrintPgNumber(StringUtils.defaultString(info.getPrintPgNumber()));
        info.setPrintFlowDirection(StringUtils.defaultString(info.getPrintFlowDirection()));
        info.setPrintCode(StringUtils.defaultString(info.getPrintCode()));
        info.setBagUnique(StringUtils.defaultString(info.getBagUnique()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setReportDate(StringUtils.defaultString(info.getReportDate()));
        info.setCropCode(StringUtils.defaultString(info.getCropCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增配套线外报工记录表信息
     *
     * @param addReportRecordCropDtoList 批量新增配套线外报工记录表信息
     * @return 批量新增配套线外报工记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ReportRecordCropAddDto> addReportRecordCropDtoList) {
        List<ReportRecordCrop> infoList = ReportRecordCropMapper.INSTANCE.addDtoList2Entity(addReportRecordCropDtoList);
        if (addReportRecordCropDtoList.get(0).getIsAutoFill() != null && addReportRecordCropDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addReportRecordCropDtoList.get(0).getIsAutoFillSpecial() != null && addReportRecordCropDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ReportRecordCrop info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
            info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setProductLineId(StringUtils.defaultString(info.getProductLineId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setPrintId(StringUtils.defaultString(info.getPrintId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setPrintPartCode(StringUtils.defaultString(info.getPrintPartCode()));
            info.setPrintPackageNumber(StringUtils.defaultString(info.getPrintPackageNumber()));
            info.setPrintPiecesCopy(StringUtils.defaultString(info.getPrintPiecesCopy()));
            info.setPrintPgNumber(StringUtils.defaultString(info.getPrintPgNumber()));
            info.setPrintFlowDirection(StringUtils.defaultString(info.getPrintFlowDirection()));
            info.setPrintCode(StringUtils.defaultString(info.getPrintCode()));
            info.setBagUnique(StringUtils.defaultString(info.getBagUnique()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setReportDate(StringUtils.defaultString(info.getReportDate()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新配套线外报工记录表信息
     *
     * @param modifyReportRecordCropDto 更新配套线外报工记录表信息
     * @return 更新配套线外报工记录表信息
     */
    @Override
    public Boolean update(ReportRecordCropModifyDto modifyReportRecordCropDto) {
        ReportRecordCrop info = ReportRecordCropMapper.INSTANCE.modifyDto2Entity(modifyReportRecordCropDto);
        if (modifyReportRecordCropDto.getIsAutoFillSpecial() != null && modifyReportRecordCropDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyReportRecordCropDto.getIsAutoFill() != null && modifyReportRecordCropDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ReportRecordCrop> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ReportRecordCrop::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除配套线外报工记录表信息
     *
     * @param id 配套线外报工记录表Id
     * @return 删除配套线外报工记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ReportRecordCrop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecordCrop::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询配套线外报工记录表 信息
     *
     * @param queryReportRecordCropDto 查询配套线外报工记录表dto
     * @return 配套线外报工记录表 信息
     */
    @Override
    public ReportRecordCrop queryByModel(ReportRecordCropQueryDto queryReportRecordCropDto) {
        QueryWrapper<ReportRecordCrop> queryWrapper = buildQueryWrapper(queryReportRecordCropDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据配套线外报工记录表ID查询配套线外报工记录表信息
     *
     * @param id 配套线外报工记录表ID
     * @return 根据配套线外报工记录表ID查询配套线外报工记录表信息
     */
    @Override
    public ReportRecordCrop queryById(String id) {
        QueryWrapper<ReportRecordCrop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecordCrop::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询配套线外报工记录表列表（不分页）
     *
     * @param queryReportRecordCropDto 查询配套线外报工记录表dto
     * @return 配套线外报工记录表列表
     */
    @Override
    public List<ReportRecordCrop> queryList(ReportRecordCropQueryDto queryReportRecordCropDto) {

        // 1、查询配套线外报工记录表列表信息
        return dao.selectList(buildQueryWrapper(queryReportRecordCropDto));
    }


    /**
     * 分页查询配套线外报工记录表列表
     *
     * @param queryReportRecordCropDto 查询配套线外报工记录表dto
     * @return 配套线外报工记录表列表
     */
    @Override
    public PageInfo<ReportRecordCropViewDto> queryReportRecordCropPage(ReportRecordCropQueryDto queryReportRecordCropDto) {
        if (queryReportRecordCropDto.getIndex() != null && queryReportRecordCropDto.getSize() != null) {
            PageHelper.startPage(queryReportRecordCropDto.getIndex(), queryReportRecordCropDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询配套线外报工记录表列表信息
        List<ReportRecordCrop> infoList = dao.selectList(buildQueryWrapper(queryReportRecordCropDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReportRecordCrop> srcPageInfo = new PageInfo<>(infoList);

        return ReportRecordCropMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public PageInfo<ReportRecordCropViewDto> queryPageGroupOne(ReportRecordCropQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        List<String> bhList = List.of("model_id", "model_code", "article_no", "report_type");
        QueryWrapper<ReportRecordCrop> queryWrapper = this.noSortQueryWrapper(queryDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        // 添加对process_lib_name的模糊查询支持
        if (StrUtil.isNotBlank(queryDto.getLikeProcessLibName())) {
            queryWrapper.like("process_lib_name", queryDto.getLikeProcessLibName());
        }
        List<ReportRecordCrop> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return new PageInfo<>();
        }
        return ReportRecordCropMapper.INSTANCE.entityPage2ViewPage(new PageInfo<>(infoList));
    }

    @Override
    public PageInfo<ReportRecordCropViewDto> queryPageGroupTwo(ReportRecordCropQueryDto cropQueryDto) {
        if (cropQueryDto.getIndex() != null && cropQueryDto.getSize() != null) {
            PageHelper.startPage(cropQueryDto.getIndex(), cropQueryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        List<String> bhList = List.of("model_id", "model_code", "process_lib_code", "process_lib_name", "print_next_id", "measures",
                "report_date", "user_id", "report_type", "item_colour", "audit_status", "report_count");
        QueryWrapper<ReportRecordCrop> queryWrapper = this.noSortQueryWrapper(cropQueryDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        queryWrapper.select(list);
        queryWrapper.orderByDesc("report_date");
        List<ReportRecordCrop> infoList = dao.selectList(queryWrapper);
        return ReportRecordCropMapper.INSTANCE.entityPage2ViewPage(new PageInfo<>(infoList));
    }


    /**
     *  查询产量报工记录
     *
     * @param cropQueryDto 查询参数
     * @return {@link PageInfo }<{@link ReportYieldGetVo }>
     */
    @Override
    public PageInfo<ReportYieldGetVo> queryYieldOutPutPage(ReportRecordCropQueryDto cropQueryDto) {
        if (cropQueryDto.getIndex() != null && cropQueryDto.getSize() != null) {
            PageHelper.startPage(cropQueryDto.getIndex(), cropQueryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        List<ReportYieldGetVo> infoList = dao.queryYieldOutPutPage(buildYieldQueryWrapper(cropQueryDto));

        return new PageInfo<>(infoList);


    }

    /**
     *  查询产量报工记录
     *
     * @param cropQueryDto 查询参数
     * @return {@link Wrapper }<{@link ReportRecordCrop }>
     */
    private Wrapper<ReportRecordCrop> buildYieldQueryWrapper(ReportRecordCropQueryDto cropQueryDto) {
         QueryWrapper<ReportRecordCrop> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(cropQueryDto.getModelId())) {
            queryWrapper.eq("model_id", cropQueryDto.getModelId());
        }
        if (StrUtil.isNotBlank(cropQueryDto.getModelCode())) {
            queryWrapper.like("model_code", cropQueryDto.getModelCode());
        }

        if (StrUtil.isNotBlank(cropQueryDto.getWorkshopCode())) {
            queryWrapper.eq("workshop_code", cropQueryDto.getWorkshopCode());
        }
        return queryWrapper;
    }


    @Override
    public List<ReportRecordCrop> queryCountByProcessAndNextId(ReportRecordCropQueryDto queryDto) {
        QueryWrapper<ReportRecordCrop> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("article_no, colour_details, process_lib_code, process_lib_name, print_next_id, report_date, sum(report_count) as report_count");
        if (CollUtil.isNotEmpty(queryDto.getArticleNoList())) {
            queryWrapper.in("article_no", queryDto.getArticleNoList());
        }
        if (queryDto.getPrintNextId() != null) {
            queryWrapper.eq("print_next_id", queryDto.getPrintNextId());
        }
        if (StrUtil.isNotBlank(queryDto.getProcessLibName())) {
            queryWrapper.like("process_lib_name", queryDto.getProcessLibName());
        }
        if (StrUtil.isNotBlank(queryDto.getStartReportDate())) {
            queryWrapper.ge("report_date", queryDto.getStartReportDate());
        }
        if (StrUtil.isNotBlank(queryDto.getEndReportDate())) {
            queryWrapper.le("report_date", queryDto.getEndReportDate());
        }
        if (queryDto.getReportType() != null) {
            queryWrapper.eq("report_type", queryDto.getReportType());
        }
        if (StrUtil.isNotBlank(queryDto.getUserId())) {
            queryWrapper.eq("user_id", queryDto.getUserId());
        }
        queryWrapper.groupBy("article_no, colour_details, process_lib_code, process_lib_name, print_next_id, report_date");
        return dao.selectList(queryWrapper);
    }

    @Override
    public List<ReportRecordCrop> groupByData(String date) {
        QueryWrapper<ReportRecordCrop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReportRecordCrop::getReportType, InspectTypeEnum.CROP_LINE_OUT.getCode());
        if (StringUtils.isNotEmpty(date)) {
            queryWrapper.eq("report_date", date);
        }
        List<String> goupList = List.of("tenant_id", "model_id",
                "model_colour_group_id", "process_lib_id", "process_lib_code", "process_lib_name",
                "workshop_id", "workshop_code", "workshop_name", "dept_id",
                "user_id", "report_date");
        List<String> list = new ArrayList<>();
        list.addAll(goupList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(goupList);
        return dao.selectList(queryWrapper);
    }

    @Override
    public List<ReportRecordCrop> queryGroup(ReportRecordCropQueryDto recordQueryDto) {
        List<String> bhList = List.of("print_next_id");
        QueryWrapper<ReportRecordCrop> queryWrapper = this.noSortQueryWrapper(recordQueryDto);
        List<String> list = new ArrayList<>();
        list.addAll(bhList);
        list.add("sum(report_count) as report_count");
        queryWrapper.select(list);
        queryWrapper.groupBy(bhList);
        List<ReportRecordCrop> infoList = dao.selectList(queryWrapper);
        return infoList;
    }

    /**
     * 按模型id和下一个id查询总和计数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @Override
    public List<ReportRecordCropViewDto> querySumCountByModelIdAndNextId(ReportRecordCropQueryDto queryDto) {
        QueryWrapper<ReportRecordCrop> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("model_id", "print_next_id", "workshop_code", "min(report_count) as report_count");
        if (queryDto.getReportType() != null) {
            queryWrapper.eq("report_type", queryDto.getReportType());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getStartReportDate())) {
            queryWrapper.ge("report_date", queryDto.getStartReportDate());
        }
        if (StrUtil.isNotBlank(queryDto.getEndReportDate())) {
            queryWrapper.le("report_date", queryDto.getEndReportDate());
        }
        queryWrapper.groupBy("model_id", "print_next_id", "workshop_code");
        List<ReportRecordCrop> reportRecordCrops = dao.selectList(queryWrapper);
        return ReportRecordCropMapper.INSTANCE.entityList2ViewDtoList(reportRecordCrops);
    }

    /**
     * 按天查询指定工段的报工记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCrop }>
     */
    @Override
    public List<ReportRecordCrop> querySumCountByDay(ReportRecordCropQueryDto queryDto) {
        QueryWrapper<ReportRecordCrop> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("report_date, sum(report_count) as report_count");
        if (queryDto.getReportType() != null) {
            queryWrapper.eq("report_type", queryDto.getReportType());
        }
        if (StrUtil.isNotBlank(queryDto.getReportDate())) {
            queryWrapper.eq("report_date", queryDto.getReportDate());
        }
        if (StrUtil.isNotBlank(queryDto.getStartReportDate())) {
            queryWrapper.ge("report_date", queryDto.getStartReportDate());
        }
        if (StrUtil.isNotBlank(queryDto.getEndReportDate())) {
            queryWrapper.le("report_date", queryDto.getEndReportDate());
        }
        if (StrUtil.isNotBlank(queryDto.getWorkshopCode())) {
            queryWrapper.eq("workshop_code", queryDto.getWorkshopCode());
        }
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("model_id", queryDto.getModelId());
        }
        queryWrapper.groupBy("report_date");
        return dao.selectList(queryWrapper);
    }

    /**
     * 通过组别，款号，
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCrop }>
     */
    @Override
    public List<ReportRecordCrop> querySumCountByDayAndModelCode(ReportRecordCropQueryDto queryDto) {
        QueryWrapper<ReportRecordCrop> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("model_code, print_next_id, sum(report_count) as report_count");
        if (queryDto.getReportType() != null) {
            queryWrapper.eq("report_type", queryDto.getReportType());
        }
        if (StrUtil.isNotBlank(queryDto.getReportDate())) {
            queryWrapper.eq("report_date", queryDto.getReportDate());
        }
        if (StrUtil.isNotBlank(queryDto.getWorkshopCode())) {
            queryWrapper.eq("workshop_code", queryDto.getWorkshopCode());
        }
        queryWrapper.groupBy("model_code, print_next_id");
        return dao.selectList(queryWrapper);
    }

    private QueryWrapper<ReportRecordCrop> noSortQueryWrapper(ReportRecordCropQueryDto queryReportRecordCropDto) {
        QueryWrapper<ReportRecordCrop> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryReportRecordCropDto);

        if (CollUtil.isNotEmpty(queryReportRecordCropDto.getSelectColumns())) {
            queryWrapper.select(queryReportRecordCropDto.getSelectColumns());
        }
        if (CollUtil.isNotEmpty(queryReportRecordCropDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryReportRecordCropDto.getGroupByColumns());
        }

        return queryWrapper;
    }

    /**
     * 组装查询配套线外报工记录表条件信息
     *
     * @param queryReportRecordCropDto 查询配套线外报工记录表dto
     * @return 查询配套线外报工记录表条件
     */
    private QueryWrapper<ReportRecordCrop> buildQueryWrapper(ReportRecordCropQueryDto queryReportRecordCropDto) {
        if (StringUtils.isNotBlank(queryReportRecordCropDto.getModelCode())) {
            List<String> modelIdList = modelBiz.queryIdList(ModelQueryDto.builder()
                    .likeModelCode(queryReportRecordCropDto.getModelCode())
                    .build());
            if (CollUtil.isEmpty(modelIdList)) {
                throw new ServiceException("查询的款号不存在");
            }
            queryReportRecordCropDto.setModelIdList(modelIdList);
        }
        if (StringUtils.isNotBlank(queryReportRecordCropDto.getProcessLibName())
                || StringUtils.isNotBlank(queryReportRecordCropDto.getLikeProcessLibName())
                || StringUtils.isNotBlank(queryReportRecordCropDto.getProcessLibCode())
                || StringUtils.isNotBlank(queryReportRecordCropDto.getEqProcessLibCode())) {
            List<String> processLibIdList = processLibClient.queryIdList(DataProcessLibQueryDto.builder()
                    .processCode(queryReportRecordCropDto.getProcessLibCode())
                    .eqProcessCode(queryReportRecordCropDto.getEqProcessLibCode())
                    .processName(StringUtils.isNotBlank(queryReportRecordCropDto.getProcessLibName())
                            ? queryReportRecordCropDto.getProcessLibName() : queryReportRecordCropDto.getLikeProcessLibName())
                    .build());
            if (CollUtil.isEmpty(processLibIdList)) {
                throw new ServiceException("查询的工序不存在");
            }
            queryReportRecordCropDto.setProcessLibIdList(processLibIdList);
        }


        QueryWrapper<ReportRecordCrop> queryWrapper = this.noSortQueryWrapper(queryReportRecordCropDto);
        if (StrUtil.isNotBlank(queryReportRecordCropDto.getLikeProcessLibName())) {
            queryWrapper.like("process_lib_name", queryReportRecordCropDto.getLikeProcessLibName());
        }

        if (queryReportRecordCropDto.getSortStatus() == null || queryReportRecordCropDto.getSortStatus()) {
            if (StrUtil.isBlank(queryReportRecordCropDto.getSortColumn())) {
                queryWrapper.orderByDesc("create_time");
            } else {
                List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryReportRecordCropDto.getSortColumn());
                if (CollUtil.isNotEmpty(commonSortDtoList)) {
                    for (CommonSortDto sortDto : commonSortDtoList) {
                        queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                    }
                }
            }
        }


        return queryWrapper;
    }
//    @Override
//    public int queryTotalReportCountByProcessLibIdAndPrintIdList(String processId, List<String> printIdList, Byte code) {
//        // 创建查询Wrapper
//        QueryWrapper<ReportRecordCrop> queryWrapper = new QueryWrapper<>();
//
//        // 添加process_lib_id等于processId的条件
//        queryWrapper.eq("process_lib_id", processId);
//
//        // 添加print_id在printIdList中的条件
//        queryWrapper.in("print_id", printIdList);
//
//        // 如果code不为空，添加report_type等于code的条件
//        if (code != null) {
//            queryWrapper.eq("report_type", code);
//        }
//
//        // 选择sum(report_count)作为总报工数量
//        queryWrapper.select("sum(report_count) as report_count");
//
//        // 执行查询并获取结果
//        ReportRecordCrop result = dao.selectOne(queryWrapper);
//
//        // 获取total_report_count的值，如果result为null则返回0
//        return result != null && result.getReportCount() != null ? result.getReportCount() : 0;
//
//    }
}
