package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.OverhaulFlawAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulFlawModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.hanger.biz.OverhaulFlawBiz;
import com.cnatii.mom.hanger.dao.OverhaulFlawDao;
import com.cnatii.mom.hanger.entity.OverhaulFlaw;
import com.cnatii.mom.hanger.mapper.OverhaulFlawMapper;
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
 * 检修疵点记录表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Service
public class OverhaulFlawBizImpl extends ServiceImpl<OverhaulFlawDao, OverhaulFlaw> implements OverhaulFlawBiz {

    private final OverhaulFlawDao dao;

    @Autowired(required = false)
    public OverhaulFlawBizImpl(OverhaulFlawDao dao) {
        this.dao = dao;
    }


    /**
     * 新增检修疵点记录表信息
     *
     * @param addOverhaulFlawDto 新增检修疵点记录表信息
     * @return 新增检修疵点记录表信息
     */
    @Override
    public Boolean add(OverhaulFlawAddDto addOverhaulFlawDto) {
        OverhaulFlaw info = OverhaulFlawMapper.INSTANCE.addDto2Entity(addOverhaulFlawDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setStationName(StringUtils.defaultString(info.getStationName()));
        info.setOverhaulId(StringUtils.defaultString(info.getOverhaulId()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
        info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
        info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
        info.setFlawId(StringUtils.defaultString(info.getFlawId()));
        info.setFlawName(StringUtils.defaultString(info.getFlawName()));
        info.setFlawCode(StringUtils.defaultString(info.getFlawCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增检修疵点记录表信息
     *
     * @param addOverhaulFlawDtoList 批量新增检修疵点记录表信息
     * @return 批量新增检修疵点记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OverhaulFlawAddDto> addOverhaulFlawDtoList) {
        List<OverhaulFlaw> infoList = OverhaulFlawMapper.INSTANCE.addDtoList2Entity(addOverhaulFlawDtoList);

        int size = infoList.size();
        int count = 0;
        for (OverhaulFlaw info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setStationName(StringUtils.defaultString(info.getStationName()));
            info.setOverhaulId(StringUtils.defaultString(info.getOverhaulId()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
            info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
            info.setFlawId(StringUtils.defaultString(info.getFlawId()));
            info.setFlawName(StringUtils.defaultString(info.getFlawName()));
            info.setFlawCode(StringUtils.defaultString(info.getFlawCode()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新检修疵点记录表信息
     *
     * @param modifyOverhaulFlawDto 更新检修疵点记录表信息
     * @return 更新检修疵点记录表信息
     */
    @Override
    public Boolean update(OverhaulFlawModifyDto modifyOverhaulFlawDto) {
        OverhaulFlaw info = OverhaulFlawMapper.INSTANCE.modifyDto2Entity(modifyOverhaulFlawDto);

        UpdateWrapper<OverhaulFlaw> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OverhaulFlaw::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除检修疵点记录表信息
     *
     * @param id 检修疵点记录表Id
     * @return 删除检修疵点记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OverhaulFlaw> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OverhaulFlaw::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询检修疵点记录表 信息
     *
     * @param queryOverhaulFlawDto 查询检修疵点记录表dto
     * @return 检修疵点记录表 信息
     */
    @Override
    public OverhaulFlaw queryByModel(OverhaulFlawQueryDto queryOverhaulFlawDto) {
        QueryWrapper<OverhaulFlaw> queryWrapper = buildQueryWrapper(queryOverhaulFlawDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据检修疵点记录表ID查询检修疵点记录表信息
     *
     * @param id 检修疵点记录表ID
     * @return 根据检修疵点记录表ID查询检修疵点记录表信息
     */
    @Override
    public OverhaulFlaw queryById(String id) {
        QueryWrapper<OverhaulFlaw> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OverhaulFlaw::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询检修疵点记录表列表（不分页）
     *
     * @param queryOverhaulFlawDto 查询检修疵点记录表dto
     * @return 检修疵点记录表列表
     */
    @Override
    public List<OverhaulFlaw> queryList(OverhaulFlawQueryDto queryOverhaulFlawDto) {

        // 1、查询检修疵点记录表列表信息
        return dao.selectList(buildQueryWrapper(queryOverhaulFlawDto));
    }

    /**
     * 根据产线和创建时间查询疵点记录表
     *
     * @param queryOverhaulFlawDto 查询检修疵点记录表dto
     * @return 检修疵点记录表列表
     */
    @Override
    public List<OverhaulFlawViewDto> getOverhaulFlawByLineIdAndCreateTime(OverhaulFlawQueryDto queryOverhaulFlawDto) {

        // 1、查询检修疵点记录表列表信息
        return dao.getOverhaulFlawByLineIdAndCreateTime(queryOverhaulFlawDto);
    }


    /**
     * 分页查询检修疵点记录表列表
     *
     * @param queryOverhaulFlawDto 查询检修疵点记录表dto
     * @return 检修疵点记录表列表
     */
    @Override
    public PageInfo<OverhaulFlawViewDto> queryOverhaulFlawPage(OverhaulFlawQueryDto queryOverhaulFlawDto) {
        if (queryOverhaulFlawDto.getIndex() != null && queryOverhaulFlawDto.getSize() != null) {
            PageHelper.startPage(queryOverhaulFlawDto.getIndex(), queryOverhaulFlawDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询检修疵点记录表列表信息
        List<OverhaulFlaw> infoList = dao.selectList(buildQueryWrapper(queryOverhaulFlawDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OverhaulFlaw> srcPageInfo = new PageInfo<>(infoList);

        return OverhaulFlawMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean updateByIdList(List<String> collect) {
        UpdateWrapper<OverhaulFlaw> wrapper = new UpdateWrapper<>();
        wrapper.in("id", collect);

        OverhaulFlaw flaw = new OverhaulFlaw();
        flaw.setFinishStatus(Boolean.TRUE);
        flaw.setUpdateTime(LocalDateTime.now());
        return dao.update(flaw, wrapper) > 0;
    }


    /**
     * 组装查询检修疵点记录表条件信息
     *
     * @param queryOverhaulFlawDto 查询检修疵点记录表dto
     * @return 查询检修疵点记录表条件
     */
    private QueryWrapper<OverhaulFlaw> buildQueryWrapper(OverhaulFlawQueryDto queryOverhaulFlawDto) {
        QueryWrapper<OverhaulFlaw> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getId())) {
            queryWrapper.eq("id", queryOverhaulFlawDto.getId());
        }

        if (CollUtil.isNotEmpty(queryOverhaulFlawDto.getIdList())) {
            queryWrapper.in("id", queryOverhaulFlawDto.getIdList());
        }

        extracted(queryOverhaulFlawDto, queryWrapper);

        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getProcessLibName())) {
            queryWrapper.like("process_lib_name", queryOverhaulFlawDto.getProcessLibName());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqProcessLibName())) {
            queryWrapper.eq("process_lib_name", queryOverhaulFlawDto.getEqProcessLibName());
        }

        extracted1(queryOverhaulFlawDto, queryWrapper);

        extracted2(queryOverhaulFlawDto, queryWrapper);

        if (StrUtil.isBlank(queryOverhaulFlawDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryOverhaulFlawDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted2(OverhaulFlawQueryDto queryOverhaulFlawDto, QueryWrapper<OverhaulFlaw> queryWrapper) {
        if (queryOverhaulFlawDto.getFinishStatus() != null) {
            queryWrapper.eq("finish_status", queryOverhaulFlawDto.getFinishStatus());
        }

        if (queryOverhaulFlawDto.getLineType() != null) {
            queryWrapper.eq("line_type", queryOverhaulFlawDto.getLineType());
        }


        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getCreator())) {
            queryWrapper.like("creator", queryOverhaulFlawDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqCreator())) {
            queryWrapper.eq("creator", queryOverhaulFlawDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getCreateName())) {
            queryWrapper.like("create_name", queryOverhaulFlawDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryOverhaulFlawDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getUpdater())) {
            queryWrapper.like("updater", queryOverhaulFlawDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryOverhaulFlawDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getUpdateName())) {
            queryWrapper.like("update_name", queryOverhaulFlawDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryOverhaulFlawDto.getEqUpdateName());
        }


        if (queryOverhaulFlawDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryOverhaulFlawDto.getUpdateTime());
        }


        if (queryOverhaulFlawDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryOverhaulFlawDto.getDelFlag());
        }

        // 创建时间条件
        if (queryOverhaulFlawDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryOverhaulFlawDto.getStartCreateTime());
        }
        if (queryOverhaulFlawDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryOverhaulFlawDto.getEndCreateTime());
        }
    }

    private void extracted1(OverhaulFlawQueryDto queryOverhaulFlawDto, QueryWrapper<OverhaulFlaw> queryWrapper) {
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getProcessLibId())) {
            queryWrapper.eq("process_lib_id", queryOverhaulFlawDto.getProcessLibId());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqProcessLibId())) {
            queryWrapper.eq("process_lib_id", queryOverhaulFlawDto.getEqProcessLibId());
        }
        if (CollUtil.isNotEmpty(queryOverhaulFlawDto.getProcessLibIdList())) {
            queryWrapper.in("process_lib_id", queryOverhaulFlawDto.getProcessLibIdList());
        }

        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getProcessLibCode())) {
            queryWrapper.like("process_lib_code", queryOverhaulFlawDto.getProcessLibCode());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryOverhaulFlawDto.getEqProcessLibCode());
        }

        if (queryOverhaulFlawDto.getEqProcessLibCode() != null) {
            queryWrapper.eq("sort_num", queryOverhaulFlawDto.getSortNum());
        }

        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getFlawId())) {
            queryWrapper.eq("flaw_id", queryOverhaulFlawDto.getFlawId());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqFlawId())) {
            queryWrapper.eq("flaw_id", queryOverhaulFlawDto.getEqFlawId());
        }
        if (CollUtil.isNotEmpty(queryOverhaulFlawDto.getFlawIdList())) {
            queryWrapper.in("flaw_id", queryOverhaulFlawDto.getFlawIdList());
        }


        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getFlawName())) {
            queryWrapper.like("flaw_name", queryOverhaulFlawDto.getFlawName());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqFlawName())) {
            queryWrapper.eq("flaw_name", queryOverhaulFlawDto.getEqFlawName());
        }


        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getFlawCode())) {
            queryWrapper.like("flaw_code", queryOverhaulFlawDto.getFlawCode());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqFlawCode())) {
            queryWrapper.eq("flaw_code", queryOverhaulFlawDto.getEqFlawCode());
        }
    }

    private void extracted(OverhaulFlawQueryDto queryOverhaulFlawDto, QueryWrapper<OverhaulFlaw> queryWrapper) {
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryOverhaulFlawDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryOverhaulFlawDto.getEqTenantId());
        }

        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getLineId())) {
            queryWrapper.eq("line_id", queryOverhaulFlawDto.getLineId());
        }
        if (CollUtil.isNotEmpty(queryOverhaulFlawDto.getLineIdList())) {
            queryWrapper.in("line_id", queryOverhaulFlawDto.getLineIdList());
        }

        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getStationId())) {
            queryWrapper.eq("station_id", queryOverhaulFlawDto.getStationId());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqStationId())) {
            queryWrapper.eq("station_id", queryOverhaulFlawDto.getEqStationId());
        }

        if (CollUtil.isNotEmpty(queryOverhaulFlawDto.getModelCodeList())){
            queryWrapper.in("model_code", queryOverhaulFlawDto.getModelCodeList());
        }


        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getStationCode())) {
            queryWrapper.like("station_code", queryOverhaulFlawDto.getStationCode());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqStationCode())) {
            queryWrapper.eq("station_code", queryOverhaulFlawDto.getEqStationCode());
        }


        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getStationName())) {
            queryWrapper.like("station_name", queryOverhaulFlawDto.getStationName());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqStationName())) {
            queryWrapper.eq("station_name", queryOverhaulFlawDto.getEqStationName());
        }


        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getOverhaulId())) {
            queryWrapper.eq("overhaul_id", queryOverhaulFlawDto.getOverhaulId());
        }
        if (StrUtil.isNotBlank(queryOverhaulFlawDto.getEqOverhaulId())) {
            queryWrapper.eq("overhaul_id", queryOverhaulFlawDto.getEqOverhaulId());
        }
    }
}
