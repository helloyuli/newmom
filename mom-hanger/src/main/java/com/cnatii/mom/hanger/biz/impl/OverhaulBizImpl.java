package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.hanger.OverhaulFinishStatus;
import com.cnatii.mom.common.hanger.dto.add.OverhaulAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.hanger.biz.OverhaulBiz;
import com.cnatii.mom.hanger.dao.OverhaulDao;
import com.cnatii.mom.hanger.entity.Overhaul;
import com.cnatii.mom.hanger.mapper.OverhaulMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂检修表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Service
public class OverhaulBizImpl extends ServiceImpl<OverhaulDao, Overhaul> implements OverhaulBiz {

    private final OverhaulDao dao;

    @Autowired(required = false)
    public OverhaulBizImpl(OverhaulDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂检修表信息
     *
     * @param addOverhaulDto 新增吊挂检修表信息
     * @return 新增吊挂检修表信息
     */
    @Override
    public String add(OverhaulAddDto addOverhaulDto) {
        Overhaul info = OverhaulMapper.INSTANCE.addDto2Entity(addOverhaulDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setTenantId(addOverhaulDto.getTenantId());
        info.setSingleFlowId(StringUtils.defaultString(info.getSingleFlowId()));
        info.setSingleFlowCode(StringUtils.defaultString(info.getSingleFlowCode()));
        info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setStationName(StringUtils.defaultString(info.getStationName()));

        // 保存对应数据
        dao.insert(info);
        return info.getId();
    }


    /**
     * 批量新增吊挂检修表信息
     *
     * @param addOverhaulDtoList 批量新增吊挂检修表信息
     * @return 批量新增吊挂检修表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OverhaulAddDto> addOverhaulDtoList) {
        List<Overhaul> infoList = OverhaulMapper.INSTANCE.addDtoList2Entity(addOverhaulDtoList);

        int size = infoList.size();
        int count = 0;
        for (Overhaul info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSingleFlowId(StringUtils.defaultString(info.getSingleFlowId()));
            info.setSingleFlowCode(StringUtils.defaultString(info.getSingleFlowCode()));
            info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setStationName(StringUtils.defaultString(info.getStationName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新吊挂检修表信息
     *
     * @param modifyOverhaulDto 更新吊挂检修表信息
     * @return 更新吊挂检修表信息
     */
    @Override
    public Boolean update(OverhaulModifyDto modifyOverhaulDto) {
        Overhaul info = OverhaulMapper.INSTANCE.modifyDto2Entity(modifyOverhaulDto);

        UpdateWrapper<Overhaul> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Overhaul::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂检修表信息
     *
     * @param id 吊挂检修表Id
     * @return 删除吊挂检修表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Overhaul> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Overhaul::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂检修表 信息
     *
     * @param queryOverhaulDto 查询吊挂检修表dto
     * @return 吊挂检修表 信息
     */
    @Override
    public Overhaul queryByModel(OverhaulQueryDto queryOverhaulDto) {
        QueryWrapper<Overhaul> queryWrapper = buildQueryWrapper(queryOverhaulDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂检修表ID查询吊挂检修表信息
     *
     * @param id 吊挂检修表ID
     * @return 根据吊挂检修表ID查询吊挂检修表信息
     */
    @Override
    public Overhaul queryById(String id) {
        QueryWrapper<Overhaul> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Overhaul::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂检修表列表（不分页）
     *
     * @param queryOverhaulDto 查询吊挂检修表dto
     * @return 吊挂检修表列表
     */
    @Override
    public List<Overhaul> queryList(OverhaulQueryDto queryOverhaulDto) {

        // 1、查询吊挂检修表列表信息
        return dao.selectList(buildQueryWrapper(queryOverhaulDto));
    }


    /**
     * 分页查询吊挂检修表列表
     *
     * @param queryOverhaulDto 查询吊挂检修表dto
     * @return 吊挂检修表列表
     */
    @Override
    public PageInfo<OverhaulViewDto> queryOverhaulPage(OverhaulQueryDto queryOverhaulDto) {
        if (queryOverhaulDto.getIndex() != null && queryOverhaulDto.getSize() != null) {
            PageHelper.startPage(queryOverhaulDto.getIndex(), queryOverhaulDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂检修表列表信息
        List<Overhaul> infoList = dao.selectList(buildQueryWrapper(queryOverhaulDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Overhaul> srcPageInfo = new PageInfo<>(infoList);

        return OverhaulMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean updateFinishByIdList(List<String> collect) {

        UpdateWrapper<Overhaul> wrapper = new UpdateWrapper<>();
        wrapper.in("id", collect);

        Overhaul overhaul = new Overhaul();
        overhaul.setFinishStatus(OverhaulFinishStatus.DEL.getCode());
        overhaul.setUpdateTime(LocalDateTime.now());
        return dao.update(overhaul, wrapper) > 0;
    }

    /**
     * pc 多条件多表查询 吊挂检修表列表 （分页）
     *
     * @param queryOverhaulDto
     * @return
     */
    @Override
    public PageInfo<OverhaulViewDto> queryByOverhaulFlowPage(OverhaulQueryDto queryOverhaulDto) {
        List<OverhaulViewDto> overhaulViewDtos = dao.queryOverhaul(queryOverhaulDto);

        // 1、查询吊挂检修表列表信息
        if (CollUtil.isEmpty(overhaulViewDtos)) {
            return null;
        }

        return new PageInfo<>(overhaulViewDtos);
    }

    /**
     * 查询每天的检修数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulViewDto }>
     */
    @Override
    public List<OverhaulViewDto> queryRepairNumByDay(OverhaulQueryDto queryDto) {
        QueryWrapper<Overhaul> queryWrapper = new QueryWrapper<>();
        if (queryDto.getOverhaulType() != null) {
            queryWrapper.eq("overhaul_type", queryDto.getOverhaulType());
        }
        // 创建时间条件
        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDto.getEndCreateTime());
        }
        return dao.queryRepairNumByDay(queryWrapper);
    }

    @Override
    public OverhaulViewDto querySingleFlowCount(OverhaulQueryDto queryDto) {
        QueryWrapper<Overhaul> queryWrapper = new QueryWrapper<>();
        if (queryDto.getOverhaulType() != null) {
            queryWrapper.eq("overhaul_type", queryDto.getOverhaulType());
        }
        // 创建时间条件
        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDto.getEndCreateTime());
        }
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("line_id", queryDto.getLineIdList());
        }
        return dao.querySingleFlowCount(queryWrapper);
    }

    /**
     * 按产线主键查询单个流
     *
     * @param queryDto 查询dto
     * @return {@link OverhaulViewDto }
     */
    @Override
    public List<OverhaulViewDto> querySingleFlowByLineId(OverhaulQueryDto queryDto) {
        QueryWrapper<Overhaul> queryWrapper = new QueryWrapper<>();
        if (queryDto.getOverhaulType() != null) {
            queryWrapper.eq("overhaul_type", queryDto.getOverhaulType());
        }
        // 创建时间条件
        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDto.getEndCreateTime());
        }
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("line_id", queryDto.getLineIdList());
        }
        return dao.querySingleFlowByLineId(queryWrapper);
    }


    /**
     * 组装查询吊挂检修表条件信息
     *
     * @param queryOverhaulDto 查询吊挂检修表dto
     * @return 查询吊挂检修表条件
     */
    private QueryWrapper<Overhaul> buildQueryWrapper(OverhaulQueryDto queryOverhaulDto) {
        QueryWrapper<Overhaul> queryWrapper = new QueryWrapper<>();

        //查询指定字段
        if (CollUtil.isNotEmpty(queryOverhaulDto.getSelectColumns())){
            queryWrapper.select(queryOverhaulDto.getSelectColumns());
        }

        extracted(queryOverhaulDto, queryWrapper);

        extracted1(queryOverhaulDto, queryWrapper);

        extracted2(queryOverhaulDto, queryWrapper);

        if (queryOverhaulDto.getSortStatus() == null || queryOverhaulDto.getSortStatus()) {
            if (StrUtil.isBlank(queryOverhaulDto.getSortColumn())) {
                queryWrapper.orderByDesc("create_time");
            } else {
                List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryOverhaulDto.getSortColumn());
                if (CollUtil.isNotEmpty(commonSortDtoList)) {
                    for (CommonSortDto sortDto : commonSortDtoList) {
                        queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                    }
                }
            }
        }


        //分组
        if (CollUtil.isNotEmpty(queryOverhaulDto.getGroupByColumns())){
            queryWrapper.groupBy(queryOverhaulDto.getGroupByColumns());
        }

        return queryWrapper;
    }

    private void extracted2(OverhaulQueryDto queryOverhaulDto, QueryWrapper<Overhaul> queryWrapper) {
        if (StrUtil.isNotBlank(queryOverhaulDto.getCreateName())) {
            queryWrapper.like("create_name", queryOverhaulDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryOverhaulDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryOverhaulDto.getUpdater())) {
            queryWrapper.like("updater", queryOverhaulDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryOverhaulDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryOverhaulDto.getUpdateName())) {
            queryWrapper.like("update_name", queryOverhaulDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryOverhaulDto.getEqUpdateName());
        }


        if (queryOverhaulDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryOverhaulDto.getUpdateTime());
        }


        if (queryOverhaulDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryOverhaulDto.getDelFlag());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getModelCode())) {
            queryWrapper.eq("model_code", queryOverhaulDto.getModelCode());
        }
        // 创建时间条件
        if (queryOverhaulDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryOverhaulDto.getStartCreateTime());
        }
        if (queryOverhaulDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryOverhaulDto.getEndCreateTime());
        }
    }

    private void extracted1(OverhaulQueryDto queryOverhaulDto, QueryWrapper<Overhaul> queryWrapper) {
        if (StrUtil.isNotBlank(queryOverhaulDto.getLineId())) {
            queryWrapper.eq("line_id", queryOverhaulDto.getLineId());
        }
        if (CollUtil.isNotEmpty(queryOverhaulDto.getLineIdList())) {
            queryWrapper.in("line_id", queryOverhaulDto.getLineIdList());
        }

        if (StrUtil.isNotBlank(queryOverhaulDto.getStationId())) {
            queryWrapper.eq("station_id", queryOverhaulDto.getStationId());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqStationId())) {
            queryWrapper.eq("station_id", queryOverhaulDto.getEqStationId());
        }


        if (StrUtil.isNotBlank(queryOverhaulDto.getStationCode())) {
            queryWrapper.like("station_code", queryOverhaulDto.getStationCode());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqStationCode())) {
            queryWrapper.eq("station_code", queryOverhaulDto.getEqStationCode());
        }


        if (StrUtil.isNotBlank(queryOverhaulDto.getStationName())) {
            queryWrapper.like("station_name", queryOverhaulDto.getStationName());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqStationName())) {
            queryWrapper.eq("station_name", queryOverhaulDto.getEqStationName());
        }


        if (queryOverhaulDto.getFinishStatus() != null) {
            queryWrapper.eq("finish_status", queryOverhaulDto.getFinishStatus());
        }


        if (queryOverhaulDto.getFlawNum() != null) {
            queryWrapper.eq("flaw_num", queryOverhaulDto.getFlawNum());
        }


        if (queryOverhaulDto.getProcessNum() != null) {
            queryWrapper.eq("process_num", queryOverhaulDto.getProcessNum());
        }


        if (queryOverhaulDto.getOverhaulNum() != null) {
            queryWrapper.eq("overhaul_num", queryOverhaulDto.getOverhaulNum());
        }


        if (StrUtil.isNotBlank(queryOverhaulDto.getCreator())) {
            queryWrapper.like("creator", queryOverhaulDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqCreator())) {
            queryWrapper.eq("creator", queryOverhaulDto.getEqCreator());
        }
    }

    private void extracted(OverhaulQueryDto queryOverhaulDto, QueryWrapper<Overhaul> queryWrapper) {
        if (StrUtil.isNotBlank(queryOverhaulDto.getId())) {
            queryWrapper.eq("id", queryOverhaulDto.getId());
        }

        if (CollUtil.isNotEmpty(queryOverhaulDto.getIdList())) {
            queryWrapper.in("id", queryOverhaulDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryOverhaulDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryOverhaulDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryOverhaulDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryOverhaulDto.getSingleFlowId())) {
            queryWrapper.eq("single_flow_id", queryOverhaulDto.getSingleFlowId());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqSingleFlowId())) {
            queryWrapper.eq("single_flow_id", queryOverhaulDto.getEqSingleFlowId());
        }


        if (StrUtil.isNotBlank(queryOverhaulDto.getSingleFlowCode())) {
            queryWrapper.like("single_flow_code", queryOverhaulDto.getSingleFlowCode());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqSingleFlowCode())) {
            queryWrapper.eq("single_flow_code", queryOverhaulDto.getEqSingleFlowCode());
        }


        if (StrUtil.isNotBlank(queryOverhaulDto.getCarrierCode())) {
            queryWrapper.like("carrier_code", queryOverhaulDto.getCarrierCode());
        }
        if (StrUtil.isNotBlank(queryOverhaulDto.getEqCarrierCode())) {
            queryWrapper.eq("carrier_code", queryOverhaulDto.getEqCarrierCode());
        }


        if (queryOverhaulDto.getOverhaulType() != null) {
            queryWrapper.eq("overhaul_type", queryOverhaulDto.getOverhaulType());
        }

        if (CollUtil.isNotEmpty(queryOverhaulDto.getOverhaulTypeList())) {
            queryWrapper.in("overhaul_type", queryOverhaulDto.getOverhaulTypeList());
        }

        if (queryOverhaulDto.getLineType() != null) {
            queryWrapper.eq("line_type", queryOverhaulDto.getLineType());
        }

        if (queryOverhaulDto.getOverhaulStatus() != null) {
            queryWrapper.eq("overhaul_status", queryOverhaulDto.getOverhaulStatus());
        }
    }
}
