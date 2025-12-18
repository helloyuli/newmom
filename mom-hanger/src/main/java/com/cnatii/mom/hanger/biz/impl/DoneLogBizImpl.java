package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.DoneLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DoneLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DoneLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DoneLogViewDto;
import com.cnatii.mom.hanger.biz.DoneLogBiz;
import com.cnatii.mom.hanger.dao.DoneLogDao;
import com.cnatii.mom.hanger.entity.DoneLog;
import com.cnatii.mom.hanger.mapper.DoneLogMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 吊挂完工流水表信息 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
@Slf4j
@Service
public class DoneLogBizImpl extends ServiceImpl<DoneLogDao, DoneLog> implements DoneLogBiz {

    private final DoneLogDao dao;

    @Autowired(required = false)
    public DoneLogBizImpl(DoneLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂完工流水表信息信息
     *
     * @param addDoneLogDto 新增吊挂完工流水表信息信息
     * @return 新增吊挂完工流水表信息信息
     */
    @Override
    public Boolean add(DoneLogAddDto addDoneLogDto) {
        DoneLog info = DoneLogMapper.INSTANCE.addDto2Entity(addDoneLogDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
        info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
        info.setCurrentLineId(StringUtils.defaultString(info.getCurrentLineId()));
        info.setCurrentLineCode(StringUtils.defaultString(info.getCurrentLineCode()));
        info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
        info.setCurrentStationCode(StringUtils.defaultString(info.getCurrentStationCode()));
        info.setPrevStationId(StringUtils.defaultString(info.getPrevStationId()));
        info.setNextStationId(StringUtils.defaultString(info.getNextStationId()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));
        info.setRankStationId(StringUtils.defaultString(info.getRankStationId()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
        info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
        info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setComponentId(StringUtils.defaultString(info.getComponentId()));
        info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));
        info.setBeforeProcessId(StringUtils.defaultString(info.getBeforeProcessId()));
        info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setMinPackageId(StringUtils.defaultString(info.getMinPackageId()));
        info.setMaxPackageId(StringUtils.defaultString(info.getMaxPackageId()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setPiecesCopy(StringUtils.defaultString(info.getPiecesCopy()));
        info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setDoneDate(StringUtils.defaultString(info.getDoneDate()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));
        info.setHangerBrandCode(StringUtils.defaultString(info.getHangerBrandCode()));
        info.setHangerBrandName(StringUtils.defaultString(info.getHangerBrandName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂完工流水表信息信息
     *
     * @param addDoneLogDtoList 批量新增吊挂完工流水表信息信息
     * @return 批量新增吊挂完工流水表信息信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<String> batchAdd(List<DoneLogAddDto> addDoneLogDtoList) {
        List<DoneLog> infoList = DoneLogMapper.INSTANCE.addDtoList2Entity(addDoneLogDtoList);

        int size = infoList.size();
        List<DoneLog> addList = new ArrayList<>(size);
        int count = 0;
        for (DoneLog info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
            info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
            info.setCurrentLineId(StringUtils.defaultString(info.getCurrentLineId()));
            info.setCurrentLineCode(StringUtils.defaultString(info.getCurrentLineCode()));
            info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
            info.setCurrentStationCode(StringUtils.defaultString(info.getCurrentStationCode()));
            info.setPrevStationId(StringUtils.defaultString(info.getPrevStationId()));
            info.setNextStationId(StringUtils.defaultString(info.getNextStationId()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setRankStationId(StringUtils.defaultString(info.getRankStationId()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
            info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setComponentId(StringUtils.defaultString(info.getComponentId()));
            info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));
            info.setBeforeProcessId(StringUtils.defaultString(info.getBeforeProcessId()));
            info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setMinPackageId(StringUtils.defaultString(info.getMinPackageId()));
            info.setMaxPackageId(StringUtils.defaultString(info.getMaxPackageId()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setPiecesCopy(StringUtils.defaultString(info.getPiecesCopy()));
            info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setDoneDate(StringUtils.defaultString(info.getDoneDate()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));
            info.setHangerBrandCode(StringUtils.defaultString(info.getHangerBrandCode()));
            info.setHangerBrandName(StringUtils.defaultString(info.getHangerBrandName()));

            addList.add(info);
        }
        boolean flag = Db.saveBatch(addList);
        List<String> idList = new ArrayList<>(size);
        if (flag) {
            idList = addList.stream().map(DoneLog::getId).toList();
        }
        return idList;
    }


    /**
     * 更新吊挂完工流水表信息信息
     *
     * @param modifyDoneLogDto 更新吊挂完工流水表信息信息
     * @return 更新吊挂完工流水表信息信息
     */
    @Override
    public Boolean update(DoneLogModifyDto modifyDoneLogDto) {
        DoneLog info = DoneLogMapper.INSTANCE.modifyDto2Entity(modifyDoneLogDto);

        UpdateWrapper<DoneLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DoneLog::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂完工流水表信息信息
     *
     * @param id 吊挂完工流水表信息Id
     * @return 删除吊挂完工流水表信息信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DoneLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DoneLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂完工流水表信息 信息
     *
     * @param queryDoneLogDto 查询吊挂完工流水表信息dto
     * @return 吊挂完工流水表信息 信息
     */
    @Override
    public DoneLog queryByModel(DoneLogQueryDto queryDoneLogDto) {
        QueryWrapper<DoneLog> queryWrapper = buildQueryWrapper(queryDoneLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂完工流水表信息ID查询吊挂完工流水表信息信息
     *
     * @param id 吊挂完工流水表信息ID
     * @return 根据吊挂完工流水表信息ID查询吊挂完工流水表信息信息
     */
    @Override
    public DoneLog queryById(String id) {
        QueryWrapper<DoneLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DoneLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂完工流水表信息列表（不分页）
     *
     * @param queryDoneLogDto 查询吊挂完工流水表信息dto
     * @return 吊挂完工流水表信息列表
     */
    @Override
    public List<DoneLog> queryList(DoneLogQueryDto queryDoneLogDto) {

        // 1、查询吊挂完工流水表信息列表信息
        return dao.selectList(buildQueryWrapper(queryDoneLogDto));
    }


    /**
     * 分页查询吊挂完工流水表信息列表
     *
     * @param queryDoneLogDto 查询吊挂完工流水表信息dto
     * @return 吊挂完工流水表信息列表
     */
    @Override
    public PageInfo<DoneLogViewDto> queryDoneLogPage(DoneLogQueryDto queryDoneLogDto) {
        if (queryDoneLogDto.getIndex() != null && queryDoneLogDto.getSize() != null) {
            PageHelper.startPage(queryDoneLogDto.getIndex(), queryDoneLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂完工流水表信息列表信息
        List<DoneLog> infoList = dao.selectList(buildQueryWrapper(queryDoneLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DoneLog> srcPageInfo = new PageInfo<>(infoList);

        return DoneLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<DoneLog> groupByDate(String date) {
        QueryWrapper<DoneLog> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(date)) {
            queryWrapper.eq("done_date", date);
        }
        queryWrapper.groupBy("user_id");
        queryWrapper.select("user_id", "count(1) as done_count");
        return dao.selectList(queryWrapper);

    }


    /**
     * 组装查询吊挂完工流水表信息条件信息
     *
     * @param queryDoneLogDto 查询吊挂完工流水表信息dto
     * @return 查询吊挂完工流水表信息条件
     */
    private QueryWrapper<DoneLog> buildQueryWrapper(DoneLogQueryDto queryDoneLogDto) {
        QueryWrapper<DoneLog> queryWrapper = new QueryWrapper<>();

        //查询指定字段
        extracted(queryDoneLogDto, queryWrapper);


        extracted1(queryDoneLogDto, queryWrapper);


        extracted2(queryDoneLogDto, queryWrapper);


        extracted3(queryDoneLogDto, queryWrapper);


        extracted4(queryDoneLogDto, queryWrapper);


        extracted5(queryDoneLogDto, queryWrapper);


        extracted6(queryDoneLogDto, queryWrapper);

        if (StrUtil.isNotBlank(queryDoneLogDto.getPiecesCopy())) {
            queryWrapper.like("pieces_copy", queryDoneLogDto.getPiecesCopy());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqPiecesCopy())) {
            queryWrapper.eq("pieces_copy", queryDoneLogDto.getEqPiecesCopy());
        }

        extracted7(queryDoneLogDto, queryWrapper);

        if (StrUtil.isNotBlank(queryDoneLogDto.getHangerBrandName())) {
            queryWrapper.like("hanger_brand_name", queryDoneLogDto.getHangerBrandName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqHangerBrandName())) {
            queryWrapper.eq("hanger_brand_name", queryDoneLogDto.getEqHangerBrandName());
        }

        extracted8(queryDoneLogDto, queryWrapper);

        if (StrUtil.isBlank(queryDoneLogDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDoneLogDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        //分组
        if (CollUtil.isNotEmpty(queryDoneLogDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryDoneLogDto.getGroupByColumns());
        }

        return queryWrapper;
    }

    private void extracted8(DoneLogQueryDto queryDoneLogDto, QueryWrapper<DoneLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryDoneLogDto.getCreator())) {
            queryWrapper.like("creator", queryDoneLogDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqCreator())) {
            queryWrapper.eq("creator", queryDoneLogDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getCreateName())) {
            queryWrapper.like("create_name", queryDoneLogDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryDoneLogDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getUpdater())) {
            queryWrapper.like("updater", queryDoneLogDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryDoneLogDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getUpdateName())) {
            queryWrapper.like("update_name", queryDoneLogDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryDoneLogDto.getEqUpdateName());
        }


        if (queryDoneLogDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryDoneLogDto.getUpdateTime());
        }


        if (queryDoneLogDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryDoneLogDto.getDelFlag());
        }

        // 创建时间条件
        if (queryDoneLogDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDoneLogDto.getStartCreateTime());
        }
        if (queryDoneLogDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDoneLogDto.getEndCreateTime());
        }

        if (StrUtil.isNotBlank(queryDoneLogDto.getSingleFlowId())) {
            queryWrapper.eq("single_flow_id", queryDoneLogDto.getSingleFlowId());
        }
    }

    private void extracted7(DoneLogQueryDto queryDoneLogDto, QueryWrapper<DoneLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryDoneLogDto.getPgNumber())) {
            queryWrapper.like("pg_number", queryDoneLogDto.getPgNumber());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqPgNumber())) {
            queryWrapper.eq("pg_number", queryDoneLogDto.getEqPgNumber());
        }


        if (queryDoneLogDto.getNumber() != null) {
            queryWrapper.eq("number", queryDoneLogDto.getNumber());
        }


        if (queryDoneLogDto.getSort() != null) {
            queryWrapper.eq("sort", queryDoneLogDto.getSort());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getCode())) {
            queryWrapper.like("code", queryDoneLogDto.getCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqCode())) {
            queryWrapper.eq("code", queryDoneLogDto.getEqCode());
        }


        if (queryDoneLogDto.getDoneCount() != null) {
            queryWrapper.eq("done_count", queryDoneLogDto.getDoneCount());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getDoneDate())) {
            queryWrapper.like("done_date", queryDoneLogDto.getDoneDate());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqDoneDate())) {
            queryWrapper.eq("done_date", queryDoneLogDto.getEqDoneDate());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getRemarks())) {
            queryWrapper.like("remarks", queryDoneLogDto.getRemarks());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqRemarks())) {
            queryWrapper.eq("remarks", queryDoneLogDto.getEqRemarks());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getHangerBrandCode())) {
            queryWrapper.like("hanger_brand_code", queryDoneLogDto.getHangerBrandCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqHangerBrandCode())) {
            queryWrapper.eq("hanger_brand_code", queryDoneLogDto.getEqHangerBrandCode());
        }
    }

    private void extracted6(DoneLogQueryDto queryDoneLogDto, QueryWrapper<DoneLog> queryWrapper) {
        if (queryDoneLogDto.getCropTimes() != null) {
            queryWrapper.eq("crop_times", queryDoneLogDto.getCropTimes());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getPartCode())) {
            queryWrapper.like("part_code", queryDoneLogDto.getPartCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqPartCode())) {
            queryWrapper.eq("part_code", queryDoneLogDto.getEqPartCode());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getMaterialCode())) {
            queryWrapper.like("material_code", queryDoneLogDto.getMaterialCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqMaterialCode())) {
            queryWrapper.eq("material_code", queryDoneLogDto.getEqMaterialCode());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getMaterialName())) {
            queryWrapper.like("material_name", queryDoneLogDto.getMaterialName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqMaterialName())) {
            queryWrapper.eq("material_name", queryDoneLogDto.getEqMaterialName());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getStyleClassifyId())) {
            queryWrapper.like("style_classify_id", queryDoneLogDto.getStyleClassifyId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqStyleClassifyId())) {
            queryWrapper.eq("style_classify_id", queryDoneLogDto.getEqStyleClassifyId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getStyleClassifyName())) {
            queryWrapper.like("style_classify_name", queryDoneLogDto.getStyleClassifyName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqStyleClassifyName())) {
            queryWrapper.eq("style_classify_name", queryDoneLogDto.getEqStyleClassifyName());
        }


        if (queryDoneLogDto.getBedNumber() != null) {
            queryWrapper.eq("bed_number", queryDoneLogDto.getBedNumber());
        }


        if (queryDoneLogDto.getNextId() != null) {
            queryWrapper.eq("next_id", queryDoneLogDto.getNextId());
        }


        if (queryDoneLogDto.getPackageNumber() != null) {
            queryWrapper.eq("package_number", queryDoneLogDto.getPackageNumber());
        }
    }

    private void extracted5(DoneLogQueryDto queryDoneLogDto, QueryWrapper<DoneLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryDoneLogDto.getColor())) {
            queryWrapper.like("color", queryDoneLogDto.getColor());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqColor())) {
            queryWrapper.eq("color", queryDoneLogDto.getEqColor());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getModelPartId())) {
            queryWrapper.like("model_part_id", queryDoneLogDto.getModelPartId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqModelPartId())) {
            queryWrapper.eq("model_part_id", queryDoneLogDto.getEqModelPartId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getModelPartCode())) {
            queryWrapper.like("model_part_code", queryDoneLogDto.getModelPartCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqModelPartCode())) {
            queryWrapper.eq("model_part_code", queryDoneLogDto.getEqModelPartCode());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getModelPartName())) {
            queryWrapper.like("model_part_name", queryDoneLogDto.getModelPartName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqModelPartName())) {
            queryWrapper.eq("model_part_name", queryDoneLogDto.getEqModelPartName());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getMinPackageId())) {
            queryWrapper.like("min_package_id", queryDoneLogDto.getMinPackageId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqMinPackageId())) {
            queryWrapper.eq("min_package_id", queryDoneLogDto.getEqMinPackageId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getMaxPackageId())) {
            queryWrapper.like("max_package_id", queryDoneLogDto.getMaxPackageId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqMaxPackageId())) {
            queryWrapper.eq("max_package_id", queryDoneLogDto.getEqMaxPackageId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getMeasures())) {
            queryWrapper.like("measures", queryDoneLogDto.getMeasures());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqMeasures())) {
            queryWrapper.eq("measures", queryDoneLogDto.getEqMeasures());
        }
    }

    private void extracted4(DoneLogQueryDto queryDoneLogDto, QueryWrapper<DoneLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryDoneLogDto.getComponentCode())) {
            queryWrapper.like("component_code", queryDoneLogDto.getComponentCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqComponentCode())) {
            queryWrapper.eq("component_code", queryDoneLogDto.getEqComponentCode());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getComponentName())) {
            queryWrapper.like("component_name", queryDoneLogDto.getComponentName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqComponentName())) {
            queryWrapper.eq("component_name", queryDoneLogDto.getEqComponentName());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getBeforeProcessId())) {
            queryWrapper.like("before_process_id", queryDoneLogDto.getBeforeProcessId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqBeforeProcessId())) {
            queryWrapper.eq("before_process_id", queryDoneLogDto.getEqBeforeProcessId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getNextProcessId())) {
            queryWrapper.like("next_process_id", queryDoneLogDto.getNextProcessId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqNextProcessId())) {
            queryWrapper.eq("next_process_id", queryDoneLogDto.getEqNextProcessId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getModelId())) {
            queryWrapper.like("model_id", queryDoneLogDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqModelId())) {
            queryWrapper.eq("model_id", queryDoneLogDto.getEqModelId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getModelCode())) {
            queryWrapper.like("model_code", queryDoneLogDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryDoneLogDto.getEqModelCode());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getArticleNo())) {
            queryWrapper.like("article_no", queryDoneLogDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryDoneLogDto.getEqArticleNo());
        }
    }

    /**
     * 查询构造函数
     *
     * @param queryDoneLogDto
     * @param queryWrapper
     */
    private void extracted3(DoneLogQueryDto queryDoneLogDto, QueryWrapper<DoneLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryDoneLogDto.getProcessLibName())) {
            queryWrapper.like("process_lib_name", queryDoneLogDto.getProcessLibName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqProcessLibName())) {
            queryWrapper.eq("process_lib_name", queryDoneLogDto.getEqProcessLibName());
        }
        if (CollUtil.isNotEmpty(queryDoneLogDto.getProcessLibNameList())) {
            queryWrapper.in("process_lib_name", queryDoneLogDto.getProcessLibNameList());
        }


        if (queryDoneLogDto.getProcessStandTime() != null) {
            queryWrapper.eq("process_stand_time", queryDoneLogDto.getProcessStandTime());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getWorkshopId())) {
            queryWrapper.like("workshop_id", queryDoneLogDto.getWorkshopId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqWorkshopId())) {
            queryWrapper.eq("workshop_id", queryDoneLogDto.getEqWorkshopId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getWorkshopCode())) {
            queryWrapper.like("workshop_code", queryDoneLogDto.getWorkshopCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqWorkshopCode())) {
            queryWrapper.eq("workshop_code", queryDoneLogDto.getEqWorkshopCode());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getWorkshopName())) {
            queryWrapper.like("workshop_name", queryDoneLogDto.getWorkshopName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqWorkshopName())) {
            queryWrapper.eq("workshop_name", queryDoneLogDto.getEqWorkshopName());
        }


        if (queryDoneLogDto.getSortNum() != null) {
            queryWrapper.eq("sort_num", queryDoneLogDto.getSortNum());
        }
        if (CollUtil.isNotEmpty(queryDoneLogDto.getSortNumList())) {
            queryWrapper.in("sort_num", queryDoneLogDto.getSortNumList());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getComponentId())) {
            queryWrapper.like("component_id", queryDoneLogDto.getComponentId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqComponentId())) {
            queryWrapper.eq("component_id", queryDoneLogDto.getEqComponentId());
        }
    }

    /**
     * 查询构造函数
     *
     * @param queryDoneLogDto
     * @param queryWrapper
     */
    private void extracted2(DoneLogQueryDto queryDoneLogDto, QueryWrapper<DoneLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryDoneLogDto.getDeptName())) {
            queryWrapper.like("dept_name", queryDoneLogDto.getDeptName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqDeptName())) {
            queryWrapper.eq("dept_name", queryDoneLogDto.getEqDeptName());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getUserId())) {
            queryWrapper.like("user_id", queryDoneLogDto.getUserId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqUserId())) {
            queryWrapper.eq("user_id", queryDoneLogDto.getEqUserId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getWorkNo())) {
            queryWrapper.like("work_no", queryDoneLogDto.getWorkNo());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqWorkNo())) {
            queryWrapper.eq("work_no", queryDoneLogDto.getEqWorkNo());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getUserName())) {
            queryWrapper.like("user_name", queryDoneLogDto.getUserName());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqUserName())) {
            queryWrapper.eq("user_name", queryDoneLogDto.getEqUserName());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getProcessLibId())) {
            queryWrapper.like("process_lib_id", queryDoneLogDto.getProcessLibId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqProcessLibId())) {
            queryWrapper.eq("process_lib_id", queryDoneLogDto.getEqProcessLibId());
        }
        if (CollUtil.isNotEmpty(queryDoneLogDto.getProcessLibIdList())) {
            queryWrapper.in("process_lib_id", queryDoneLogDto.getProcessLibIdList());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getProcessLibCode())) {
            queryWrapper.like("process_lib_code", queryDoneLogDto.getProcessLibCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryDoneLogDto.getEqProcessLibCode());
        }
        if (CollUtil.isNotEmpty(queryDoneLogDto.getProcessLibCodeList())) {
            queryWrapper.in("process_lib_code", queryDoneLogDto.getProcessLibCodeList());
        }
    }

    /**
     * 查询构造函数
     *
     * @param queryDoneLogDto
     * @param queryWrapper
     */
    private void extracted1(DoneLogQueryDto queryDoneLogDto, QueryWrapper<DoneLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryDoneLogDto.getCurrentStationId())) {
            queryWrapper.like("current_station_id", queryDoneLogDto.getCurrentStationId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqCurrentStationId())) {
            queryWrapper.eq("current_station_id", queryDoneLogDto.getEqCurrentStationId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getCurrentStationCode())) {
            queryWrapper.like("current_station_code", queryDoneLogDto.getCurrentStationCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqCurrentStationCode())) {
            queryWrapper.eq("current_station_code", queryDoneLogDto.getEqCurrentStationCode());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getPrevStationId())) {
            queryWrapper.like("prev_station_id", queryDoneLogDto.getPrevStationId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqPrevStationId())) {
            queryWrapper.eq("prev_station_id", queryDoneLogDto.getEqPrevStationId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getNextStationId())) {
            queryWrapper.like("next_station_id", queryDoneLogDto.getNextStationId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqNextStationId())) {
            queryWrapper.eq("next_station_id", queryDoneLogDto.getEqNextStationId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getRankId())) {
            queryWrapper.like("rank_id", queryDoneLogDto.getRankId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqRankId())) {
            queryWrapper.eq("rank_id", queryDoneLogDto.getEqRankId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getRankStationId())) {
            queryWrapper.like("rank_station_id", queryDoneLogDto.getRankStationId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqRankStationId())) {
            queryWrapper.eq("rank_station_id", queryDoneLogDto.getEqRankStationId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getDeptId())) {
            queryWrapper.like("dept_id", queryDoneLogDto.getDeptId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqDeptId())) {
            queryWrapper.eq("dept_id", queryDoneLogDto.getEqDeptId());
        }
    }

    /**
     * 查询构造函数
     *
     * @param queryDoneLogDto
     * @param queryWrapper
     */
    private void extracted(DoneLogQueryDto queryDoneLogDto, QueryWrapper<DoneLog> queryWrapper) {
        if (CollUtil.isNotEmpty(queryDoneLogDto.getSelectColumns())) {
            queryWrapper.select(queryDoneLogDto.getSelectColumns());
        }

        if (StrUtil.isNotBlank(queryDoneLogDto.getId())) {
            queryWrapper.eq("id", queryDoneLogDto.getId());
        }

        if (CollUtil.isNotEmpty(queryDoneLogDto.getIdList())) {
            queryWrapper.in("id", queryDoneLogDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryDoneLogDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryDoneLogDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getCarrierId())) {
            queryWrapper.eq("carrier_id", queryDoneLogDto.getCarrierId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqCarrierId())) {
            queryWrapper.eq("carrier_id", queryDoneLogDto.getEqCarrierId());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getCarrierCode())) {
            queryWrapper.like("carrier_code", queryDoneLogDto.getCarrierCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqCarrierCode())) {
            queryWrapper.eq("carrier_code", queryDoneLogDto.getEqCarrierCode());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getCurrentLineId())) {
            queryWrapper.like("current_line_id", queryDoneLogDto.getCurrentLineId());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqCurrentLineId())) {
            queryWrapper.eq("current_line_id", queryDoneLogDto.getEqCurrentLineId());
        }


        if (queryDoneLogDto.getLineType() != null) {
            queryWrapper.eq("line_type", queryDoneLogDto.getLineType());
        }


        if (StrUtil.isNotBlank(queryDoneLogDto.getCurrentLineCode())) {
            queryWrapper.like("current_line_code", queryDoneLogDto.getCurrentLineCode());
        }
        if (StrUtil.isNotBlank(queryDoneLogDto.getEqCurrentLineCode())) {
            queryWrapper.eq("current_line_code", queryDoneLogDto.getEqCurrentLineCode());
        }
    }
}
