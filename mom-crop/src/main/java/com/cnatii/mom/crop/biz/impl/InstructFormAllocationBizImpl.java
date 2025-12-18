package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructFormAllocationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormAllocationModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormAllocationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormAllocationViewDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.crop.biz.InstructFormAllocationBiz;
import com.cnatii.mom.crop.dao.InstructFormAllocationDao;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.entity.InstructFormAllocation;
import com.cnatii.mom.crop.mapper.InstructFormAllocationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪任务单分配表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-19
 */
@Service
public class InstructFormAllocationBizImpl extends ServiceImpl<InstructFormAllocationDao, InstructFormAllocation> implements InstructFormAllocationBiz {

    private final InstructFormAllocationDao dao;

    @Autowired(required = false)
    public InstructFormAllocationBizImpl(InstructFormAllocationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪任务单分配表信息
     *
     * @param addInstructFormAllocationDto 新增裁剪任务单分配表信息
     * @return 新增裁剪任务单分配表信息
     */
    @Override
    public Boolean add(InstructFormAllocationAddDto addInstructFormAllocationDto) {
        InstructFormAllocation info = InstructFormAllocationMapper.INSTANCE.addDto2Entity(addInstructFormAllocationDto);
        if (addInstructFormAllocationDto.getIsAutoFillSpecial() != null && addInstructFormAllocationDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addInstructFormAllocationDto.getIsAutoFill() != null && addInstructFormAllocationDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCropInstructFormAllId(StringUtils.defaultString(info.getCropInstructFormAllId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setSpreaderId(StringUtils.defaultString(info.getSpreaderId()));
        info.setSpreaderName(StringUtils.defaultString(info.getSpreaderName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪任务单分配表信息
     *
     * @param addInstructFormAllocationDtoList 批量新增裁剪任务单分配表信息
     * @return 批量新增裁剪任务单分配表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFormAllocationAddDto> addInstructFormAllocationDtoList) {
        List<InstructFormAllocation> infoList = InstructFormAllocationMapper.INSTANCE.addDtoList2Entity(addInstructFormAllocationDtoList);
        if (addInstructFormAllocationDtoList.get(0).getIsAutoFill() != null && addInstructFormAllocationDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addInstructFormAllocationDtoList.get(0).getIsAutoFillSpecial() != null && addInstructFormAllocationDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (InstructFormAllocation info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCropInstructFormAllId(StringUtils.defaultString(info.getCropInstructFormAllId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setSpreaderId(StringUtils.defaultString(info.getSpreaderId()));
            info.setSpreaderName(StringUtils.defaultString(info.getSpreaderName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新裁剪任务单分配表信息
     *
     * @param modifyInstructFormAllocationDto 更新裁剪任务单分配表信息
     * @return 更新裁剪任务单分配表信息
     */
    @Override
    public Boolean update(InstructFormAllocationModifyDto modifyInstructFormAllocationDto) {
        InstructFormAllocation info = InstructFormAllocationMapper.INSTANCE.modifyDto2Entity(modifyInstructFormAllocationDto);
        if (modifyInstructFormAllocationDto.getIsAutoFillSpecial() != null && modifyInstructFormAllocationDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyInstructFormAllocationDto.getIsAutoFill() != null && modifyInstructFormAllocationDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InstructFormAllocation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormAllocation::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪任务单分配表信息
     *
     * @param id 裁剪任务单分配表Id
     * @return 删除裁剪任务单分配表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFormAllocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormAllocation::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪任务单分配表 信息
     *
     * @param queryInstructFormAllocationDto 查询裁剪任务单分配表dto
     * @return 裁剪任务单分配表 信息
     */
    @Override
    public InstructFormAllocation queryByModel(InstructFormAllocationQueryDto queryInstructFormAllocationDto) {
        QueryWrapper<InstructFormAllocation> queryWrapper = buildQueryWrapper(queryInstructFormAllocationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪任务单分配表ID查询裁剪任务单分配表信息
     *
     * @param id 裁剪任务单分配表ID
     * @return 根据裁剪任务单分配表ID查询裁剪任务单分配表信息
     */
    @Override
    public InstructFormAllocation queryById(String id) {
        QueryWrapper<InstructFormAllocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormAllocation::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪任务单分配表列表（不分页）
     *
     * @param queryInstructFormAllocationDto 查询裁剪任务单分配表dto
     * @return 裁剪任务单分配表列表
     */
    @Override
    public List<InstructFormAllocation> queryList(InstructFormAllocationQueryDto queryInstructFormAllocationDto) {

        // 1、查询裁剪任务单分配表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormAllocationDto));
    }


    /**
     * 分页查询裁剪任务单分配表列表
     *
     * @param queryInstructFormAllocationDto 查询裁剪任务单分配表dto
     * @return 裁剪任务单分配表列表
     */
    @Override
    public PageInfo<InstructFormAllocationViewDto> queryInstructFormAllocationPage(InstructFormAllocationQueryDto queryInstructFormAllocationDto) {
        if (queryInstructFormAllocationDto.getIndex() != null && queryInstructFormAllocationDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormAllocationDto.getIndex(), queryInstructFormAllocationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪任务单分配表列表信息
        List<InstructFormAllocation> infoList = dao.selectList(buildQueryWrapper(queryInstructFormAllocationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormAllocation> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormAllocationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }



    /**
     * 分页查询裁剪任务单分配表列表
     *
     * @param queryInstructFormAllocationDto 查询裁剪任务单分配表dto
     * @return 裁剪任务单分配表列表
     */
    @Override
    public PageInfo<InstructFormAllocation> queryEntityPage(InstructFormAllocationQueryDto queryInstructFormAllocationDto) {
        if (queryInstructFormAllocationDto.getIndex() != null && queryInstructFormAllocationDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormAllocationDto.getIndex(), queryInstructFormAllocationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪任务单分配表列表信息
        List<InstructFormAllocation> infoList = dao.selectList(buildQueryWrapper(queryInstructFormAllocationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }

    /**
     * 查询分页
     */
    @Override
    public PageInfo<InstructFormAllocation> querySelectPage(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        if (queryCropCropInstructFormDto.getIndex() != null && queryCropCropInstructFormDto.getSize() != null) {
            PageHelper.startPage(queryCropCropInstructFormDto.getIndex(), queryCropCropInstructFormDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询裁剪任务单列表信息
        List<InstructFormAllocation> infoList = dao.querySelectPage(buildFormQueryWrapper(queryCropCropInstructFormDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        return new PageInfo<>(infoList);
    }

    /**
     * 查询分配任务关联的裁剪任务
     */
    @Override
    public List<InstructFormAllocation> queryListAndForm(CropInstructFormQueryDto cropInstructFormQueryDto) {
        return dao.querySelectPage(buildFormQueryWrapper(cropInstructFormQueryDto));
    }


    /**
     * 组装查询裁剪任务单分配表条件信息
     *
     * @param queryInstructFormAllocationDto 查询裁剪任务单分配表dto
     * @return 查询裁剪任务单分配表条件
     */
    private QueryWrapper<InstructFormAllocation> buildQueryWrapper(InstructFormAllocationQueryDto queryInstructFormAllocationDto) {
        QueryWrapper<InstructFormAllocation> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryInstructFormAllocationDto);

        if (queryInstructFormAllocationDto.getMergeHostAllocationIdNotEmpty() != null) {
            if (queryInstructFormAllocationDto.getMergeHostAllocationIdNotEmpty()){
                //不为空(防止合并裁剪重复)
                queryWrapper.isNotNull("merge_host_allocation_id");
            }else {
                //不为空(防止合并裁剪重复)
                queryWrapper.isNull("merge_host_allocation_id");
            }
        }

        if (queryInstructFormAllocationDto.getSpreaderRealityStartTimeNullStatus() != null){
            if (queryInstructFormAllocationDto.getSpreaderRealityStartTimeNullStatus()){
                queryWrapper.isNull("spreader_reality_start_time");
            }else {
                queryWrapper.isNotNull("spreader_reality_start_time");
            }
        }

        if (queryInstructFormAllocationDto.getLimitNum() != null){
            queryWrapper.last("limit " + queryInstructFormAllocationDto.getLimitNum());
        }


        return queryWrapper;
    }
    /**
     * 组装查询裁剪任务单条件信息
     *
     * @param queryCropInstructFormDto 查询裁剪任务单dto
     * @return 查询裁剪任务单条件
     */
    private QueryWrapper<CropInstructForm> buildFormQueryWrapper(CropInstructFormQueryDto queryCropInstructFormDto) {
        QueryWrapper<CropInstructForm> queryWrapper = new QueryWrapper<>();

        queryWrapper.eq("a.del_flag", Boolean.FALSE);
        queryWrapper.eq("b.del_flag", Boolean.FALSE);

        //货号，布种在合并裁剪中，可能存在T1\T2不一样
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getArticleNo())) {
            queryWrapper.like("a.article_no", queryCropInstructFormDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqArticleNo())) {
            queryWrapper.eq("a.article_no", queryCropInstructFormDto.getEqArticleNo());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getPartCode())) {
            queryWrapper.like("a.part_code", queryCropInstructFormDto.getPartCode());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqPartCode())) {
            queryWrapper.eq("a.part_code", queryCropInstructFormDto.getEqPartCode());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getWorkshopName())) {
            queryWrapper.like("a.workshop_name", queryCropInstructFormDto.getWorkshopName());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqWorkshopName())) {
            queryWrapper.eq("a.workshop_name", queryCropInstructFormDto.getEqWorkshopName());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getSpreaderName())) {
            queryWrapper.like("a.spreader_name", queryCropInstructFormDto.getSpreaderName());
        }
        if (queryCropInstructFormDto.getCropType() != null) {
            queryWrapper.eq("a.crop_type", queryCropInstructFormDto.getCropType());
        }
        if (queryCropInstructFormDto.getSubpackage() != null){
            queryWrapper.eq("a.subpackage", queryCropInstructFormDto.getSubpackage());

        }

        handleModelInfo(queryCropInstructFormDto, queryWrapper);
        handleStatus(queryCropInstructFormDto, queryWrapper);
        handleId(queryCropInstructFormDto, queryWrapper);
        handleTime(queryCropInstructFormDto, queryWrapper);
        handleInstructForm(queryCropInstructFormDto, queryWrapper);


        if (StrUtil.isBlank(queryCropInstructFormDto.getSortColumn())) {
            queryWrapper.orderByDesc("a.id");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryCropInstructFormDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private static void handleStatus(CropInstructFormQueryDto queryCropInstructFormDto, QueryWrapper<CropInstructForm> queryWrapper) {
        if (queryCropInstructFormDto.getCropStatus() != null) {
            queryWrapper.eq("a.crop_status", queryCropInstructFormDto.getCropStatus());
        }
        if (CollUtil.isNotEmpty(queryCropInstructFormDto.getCropStatusList())) {
            queryWrapper.in("a.crop_status", queryCropInstructFormDto.getCropStatusList());
        }
        if (queryCropInstructFormDto.getSpreaderStatus() != null) {
            queryWrapper.eq("a.spreader_status", queryCropInstructFormDto.getSpreaderStatus());
        }
        if (queryCropInstructFormDto.getNeSpreaderStatus() != null) {
            queryWrapper.ne("a.spreader_status", queryCropInstructFormDto.getNeSpreaderStatus());
        }
        if (CollUtil.isNotEmpty(queryCropInstructFormDto.getSpreaderStatusList())) {
            queryWrapper.in("a.spreader_status", queryCropInstructFormDto.getSpreaderStatusList());

        }
        if (queryCropInstructFormDto.getTicketPrintStatus() != null) {
            queryWrapper.eq("a.ticket_print_status", queryCropInstructFormDto.getTicketPrintStatus());
        }
        if (CollUtil.isNotEmpty(queryCropInstructFormDto.getTicketPrintStatusList())){
            queryWrapper.in("a.ticket_print_status", queryCropInstructFormDto.getTicketPrintStatusList());
        }
    }

    private static void handleId(CropInstructFormQueryDto queryCropInstructFormDto, QueryWrapper<CropInstructForm> queryWrapper) {
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getCropInstructFormAllId())) {
            queryWrapper.eq("a.crop_instruct_form_all_id", queryCropInstructFormDto.getCropInstructFormAllId());
        }
        if (CollUtil.isNotEmpty(queryCropInstructFormDto.getCropInstructFormAllIdList())) {
            queryWrapper.in("a.crop_instruct_form_all_id", queryCropInstructFormDto.getCropInstructFormAllIdList());
        }
        if (queryCropInstructFormDto.getFlowingId() != null) {
            queryWrapper.eq("a.flowing_id", queryCropInstructFormDto.getFlowingId());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getCropPlanTimesId())) {
            queryWrapper.eq("a.crop_plan_times_id", queryCropInstructFormDto.getCropPlanTimesId());
        }
        if (CollUtil.isNotEmpty(queryCropInstructFormDto.getCropPlanTimesIdList())) {
            queryWrapper.in("a.crop_plan_times_id", queryCropInstructFormDto.getCropPlanTimesIdList());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqCropPlanTimesId())) {
            queryWrapper.eq("a.crop_plan_times_id", queryCropInstructFormDto.getEqCropPlanTimesId());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getProductCropPlanId())) {
            queryWrapper.eq("a.product_crop_plan_id", queryCropInstructFormDto.getProductCropPlanId());
        }
        if (CollUtil.isNotEmpty(queryCropInstructFormDto.getProductCropPlanIdList())) {
            queryWrapper.in("a.product_crop_plan_id", queryCropInstructFormDto.getProductCropPlanIdList());
        }

        if (StrUtil.isNotBlank(queryCropInstructFormDto.getNeSpreaderId())) {
            queryWrapper.isNotNull("a.spreader_id");
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getSpreaderId())) {
            queryWrapper.eq("a.spreader_id", queryCropInstructFormDto.getSpreaderId());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqSpreaderId())) {
            queryWrapper.eq("a.spreader_id", queryCropInstructFormDto.getEqSpreaderId());
        }
        if (CollUtil.isNotEmpty(queryCropInstructFormDto.getSpreaderIdList())) {
            queryWrapper.in("a.spreader_id", queryCropInstructFormDto.getSpreaderIdList());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getProductCropPlanId())){
            queryWrapper.eq("a.product_crop_plan_id", queryCropInstructFormDto.getProductCropPlanId());
        }
    }

    private static void handleModelInfo(CropInstructFormQueryDto queryCropInstructFormDto, QueryWrapper<CropInstructForm> queryWrapper) {
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqModelId())) {
            queryWrapper.eq("a.model_id", queryCropInstructFormDto.getEqModelId());
        }
        if (CollUtil.isNotEmpty(queryCropInstructFormDto.getModelIdList())){
            queryWrapper.in("a.model_id", queryCropInstructFormDto.getModelIdList());
        }
        if (StrUtil.isNotEmpty(queryCropInstructFormDto.getModelId())){
            queryWrapper.eq("a.model_id", queryCropInstructFormDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getWorkshopId())) {
            queryWrapper.eq("a.workshop_id", queryCropInstructFormDto.getWorkshopId());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqWorkshopId())) {
            queryWrapper.eq("a.workshop_id", queryCropInstructFormDto.getEqWorkshopId());
        }
    }

    private static void handleTime(CropInstructFormQueryDto queryCropInstructFormDto, QueryWrapper<CropInstructForm> queryWrapper) {
        if (queryCropInstructFormDto.getSpreaderStartTime() != null) {
            queryWrapper.ge("a.spreader_start_time", queryCropInstructFormDto.getSpreaderStartTime());
        }
        if (queryCropInstructFormDto.getSpreaderEndTime() != null) {
            queryWrapper.le("a.spreader_end_time", queryCropInstructFormDto.getSpreaderEndTime());
        }
        if (queryCropInstructFormDto.getCropStartTime() != null) {
            queryWrapper.ge("a.crop_start_time", queryCropInstructFormDto.getCropStartTime());
        }
        if (queryCropInstructFormDto.getCropEndTime() != null) {
            queryWrapper.le("a.crop_end_time", queryCropInstructFormDto.getCropEndTime());
        }
        if (queryCropInstructFormDto.getSpreaderRealityStartTime() != null) {
            queryWrapper.ge("a.spreader_reality_start_time", queryCropInstructFormDto.getSpreaderRealityStartTime());
        }
        if (queryCropInstructFormDto.getSpreaderRealityEndTime() != null) {
            queryWrapper.le("a.spreader_reality_end_time", queryCropInstructFormDto.getSpreaderRealityEndTime());
        }
        if (queryCropInstructFormDto.getCropRealityStartTime() != null) {
            queryWrapper.ge("a.crop_reality_start_time", queryCropInstructFormDto.getCropRealityStartTime());
        }
        // 创建时间条件
        if (queryCropInstructFormDto.getStartCreateTime() != null) {
            queryWrapper.ge("a.create_time", queryCropInstructFormDto.getStartCreateTime());
        }
        if (queryCropInstructFormDto.getEndCreateTime() != null) {
            queryWrapper.le("a.create_time", queryCropInstructFormDto.getEndCreateTime());
        }
        if (queryCropInstructFormDto.getCropRealityEndTime() != null) {
            queryWrapper.le("a.crop_reality_end_time", queryCropInstructFormDto.getCropRealityEndTime());
        }
    }

    private static void handleInstructForm(CropInstructFormQueryDto queryCropInstructFormDto, QueryWrapper<CropInstructForm> queryWrapper) {
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getModelCode())) {
            queryWrapper.like("b.model_code", queryCropInstructFormDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqModelCode())) {
            queryWrapper.eq("b.model_code", queryCropInstructFormDto.getEqModelCode());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getCropTaskCode())) {
            queryWrapper.like("b.crop_task_code", queryCropInstructFormDto.getCropTaskCode());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getCropCode())) {
            queryWrapper.like("b.crop_code", queryCropInstructFormDto.getCropCode());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqCropCode())) {
            queryWrapper.eq("b.crop_code", queryCropInstructFormDto.getEqCropCode());
        }
        if(StrUtil.isNotBlank(queryCropInstructFormDto.getColourDetails())){
            queryWrapper.eq("b.colour_details" , queryCropInstructFormDto.getColourDetails());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getTaskNum())) {
            queryWrapper.eq("b.task_num", queryCropInstructFormDto.getTaskNum());
        }
        if (queryCropInstructFormDto.getPickingStatus() != null) {
            queryWrapper.eq("b.picking_status", queryCropInstructFormDto.getPickingStatus());
        }
        if (StrUtil.isNotBlank(queryCropInstructFormDto.getSizeOrderNum())) {
            queryWrapper.like("b.size_order_num", queryCropInstructFormDto.getSizeOrderNum());
        }

        if (StrUtil.isNotBlank(queryCropInstructFormDto.getEqSpreaderName())) {
            queryWrapper.eq("b.spreader_name", queryCropInstructFormDto.getEqSpreaderName());
        }
        if (queryCropInstructFormDto.getIsClassMete() != null) {
            queryWrapper.eq("b.is_class_mete", queryCropInstructFormDto.getIsClassMete());
        }

        if (queryCropInstructFormDto.getStopUseStatus() != null){
            queryWrapper.eq("b.stop_use_status", queryCropInstructFormDto.getStopUseStatus());
        }
    }
}
