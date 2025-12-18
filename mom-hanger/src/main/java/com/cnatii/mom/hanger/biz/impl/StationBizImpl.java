package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.HangerStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationViewDto;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.dao.StationDao;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.mapper.StationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 吊挂站位管理 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Service
public class StationBizImpl extends ServiceImpl<StationDao, Station> implements StationBiz {

    private final StationDao dao;

    @Autowired(required = false)
    public StationBizImpl(StationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂站位管理信息
     *
     * @param addStationDto 新增吊挂站位管理信息
     * @return 新增吊挂站位管理信息
     */
    @Override
    public String add(HangerStationAddDto addStationDto) {
        Station info = StationMapper.INSTANCE.addDto2Entity(addStationDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setStationName(StringUtils.defaultString(info.getStationName()));
        info.setStationTypeCode(StringUtils.defaultString(info.getStationTypeCode()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setCurrentUserId(StringUtils.defaultString(info.getCurrentUserId()));
        info.setWorktionId(StringUtils.defaultString(info.getWorktionId()));
        info.setWorktionCode(StringUtils.defaultString(info.getWorktionCode()));
        info.setWorktionName(StringUtils.defaultString(info.getWorktionName()));
        info.setHangerBrandCode(StringUtils.defaultString(info.getHangerBrandCode()));
        info.setHangerBrandName(StringUtils.defaultString(info.getHangerBrandName()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));
        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增吊挂站位管理信息
     *
     * @param addStationDtoList 批量新增吊挂站位管理信息
     * @return 批量新增吊挂站位管理信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<HangerStationAddDto> addStationDtoList) {
        List<Station> infoList = StationMapper.INSTANCE.addDtoList2Entity(addStationDtoList);

        int size = infoList.size();
        int count = 0;
        for (Station info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setStationName(StringUtils.defaultString(info.getStationName()));
            info.setStationTypeCode(StringUtils.defaultString(info.getStationTypeCode()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setCurrentUserId(StringUtils.defaultString(info.getCurrentUserId()));
            info.setWorktionId(StringUtils.defaultString(info.getWorktionId()));
            info.setWorktionCode(StringUtils.defaultString(info.getWorktionCode()));
            info.setWorktionName(StringUtils.defaultString(info.getWorktionName()));
            info.setHangerBrandCode(StringUtils.defaultString(info.getHangerBrandCode()));
            info.setHangerBrandName(StringUtils.defaultString(info.getHangerBrandName()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新吊挂站位管理信息
     *
     * @param modifyStationDto 更新吊挂站位管理信息
     * @return 更新吊挂站位管理信息
     */
    @Override
    public Boolean update(HangerStationModifyDto modifyStationDto) {
        Station info = StationMapper.INSTANCE.modifyDto2Entity(modifyStationDto);

        UpdateWrapper<Station> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Station::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂站位管理信息
     *
     * @param id 吊挂站位管理Id
     * @return 删除吊挂站位管理信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Station> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Station::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂站位管理 信息
     *
     * @param queryStationDto 查询吊挂站位管理dto
     * @return 吊挂站位管理 信息
     */
    @Override
    public Station queryByModel(HangerStationQueryDto queryStationDto) {
        QueryWrapper<Station> queryWrapper = buildQueryWrapper(queryStationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂站位管理ID查询吊挂站位管理信息
     *
     * @param id 吊挂站位管理ID
     * @return 根据吊挂站位管理ID查询吊挂站位管理信息
     */
    @Override
    public Station queryById(String id) {
        QueryWrapper<Station> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Station::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂站位管理列表（不分页）
     *
     * @param queryStationDto 查询吊挂站位管理dto
     * @return 吊挂站位管理列表
     */
    @Override
    public List<Station> queryList(HangerStationQueryDto queryStationDto) {

        // 1、查询吊挂站位管理列表信息
        return dao.selectList(buildQueryWrapper(queryStationDto));
    }


    /**
     * 分页查询吊挂站位管理列表
     *
     * @param queryStationDto 查询吊挂站位管理dto
     * @return 吊挂站位管理列表
     */
    @Override
    public PageInfo<HangerStationViewDto> queryStationPage(HangerStationQueryDto queryStationDto) {
        if (queryStationDto.getIndex() != null && queryStationDto.getSize() != null) {
            PageHelper.startPage(queryStationDto.getIndex(), queryStationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂站位管理列表信息
        List<Station> infoList = dao.selectList(buildQueryWrapper(queryStationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Station> srcPageInfo = new PageInfo<>(infoList);

        return StationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 根据条件更新站位数据
     *
     * @param station
     * @return
     */
    @Override
    public Boolean updateByParam(Station station) {
        UpdateWrapper<Station> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Station::getId, station.getId());
        updateWrapper.set("device_external_code", station.getDeviceExternalCode());
        return dao.update(station, updateWrapper) > 0;
    }


    /**
     * 组装查询吊挂站位管理条件信息
     *
     * @param queryStationDto 查询吊挂站位管理dto
     * @return 查询吊挂站位管理条件
     */
    private QueryWrapper<Station> buildQueryWrapper(HangerStationQueryDto queryStationDto) {
        QueryWrapper<Station> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryStationDto.getId())) {
            queryWrapper.eq("id", queryStationDto.getId());
        }

        if (CollUtil.isNotEmpty(queryStationDto.getIdList())) {
            queryWrapper.in("id", queryStationDto.getIdList());
        }

        extracted(queryStationDto, queryWrapper);

        extracted1(queryStationDto, queryWrapper);

        extracted2(queryStationDto, queryWrapper);

        if (StrUtil.isBlank(queryStationDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryStationDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
        return queryWrapper;
    }

    private void extracted2(HangerStationQueryDto queryStationDto, QueryWrapper<Station> queryWrapper) {
        if (StrUtil.isNotBlank(queryStationDto.getUpdater())) {
            queryWrapper.like("updater", queryStationDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryStationDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryStationDto.getUpdateName())) {
            queryWrapper.like("update_name", queryStationDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryStationDto.getEqUpdateName());
        }


        if (queryStationDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryStationDto.getUpdateTime());
        }


        if (queryStationDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryStationDto.getDelFlag());
        }

        // 创建时间条件
        if (queryStationDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryStationDto.getStartCreateTime());
        }
        if (queryStationDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryStationDto.getEndCreateTime());
        }

        if (StrUtil.isNotBlank(queryStationDto.getRuleValues())) {
            queryWrapper.eq("rule_values", queryStationDto.getRuleValues());
        }

        if (Objects.equals(queryStationDto.getCurrentUserIdNotNull(), Boolean.TRUE)) {
            queryWrapper.isNotNull("current_user_id");
            queryWrapper.ne("current_user_id", "");
        }

        if (CollUtil.isNotEmpty(queryStationDto.getStationCodeList())) {
            for (int i = 0; i < queryStationDto.getStationCodeList().size(); i++) {
                queryWrapper.like("station_code", queryStationDto.getStationCodeList().get(i));
                if (i != queryStationDto.getStationCodeList().size() - 1) {
                    queryWrapper.or();
                }
            }
        }
    }

    private void extracted1(HangerStationQueryDto queryStationDto, QueryWrapper<Station> queryWrapper) {
        if (queryStationDto.getDisplayStatus() != null) {
            queryWrapper.eq("display_status", queryStationDto.getDisplayStatus());
        }

        if (queryStationDto.getMaxVolume() != null) {
            queryWrapper.eq("max_volume", queryStationDto.getMaxVolume());
        }

        if (queryStationDto.getCurrentVolume() != null) {
            queryWrapper.like("current_volume", queryStationDto.getCurrentVolume());
        }

        if (StrUtil.isNotBlank(queryStationDto.getCurrentUserId())) {
            queryWrapper.like("current_dept_id", queryStationDto.getCurrentUserId());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqCurrentUserId())) {
            queryWrapper.eq("current_dept_id", queryStationDto.getEqCurrentUserId());
        }

        if (StrUtil.isNotBlank(queryStationDto.getHangerBrandCode())) {
            queryWrapper.like("hanger_brand_code", queryStationDto.getHangerBrandCode());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqhangerBrandCode())) {
            queryWrapper.eq("hanger_brand_code", queryStationDto.getEqhangerBrandCode());
        }

        if (StrUtil.isNotBlank(queryStationDto.getRemarks())) {
            queryWrapper.like("remarks", queryStationDto.getRemarks());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqRemarks())) {
            queryWrapper.eq("remarks", queryStationDto.getEqRemarks());
        }


        if (StrUtil.isNotBlank(queryStationDto.getCreator())) {
            queryWrapper.like("creator", queryStationDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqCreator())) {
            queryWrapper.eq("creator", queryStationDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryStationDto.getCreateName())) {
            queryWrapper.like("create_name", queryStationDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryStationDto.getEqCreateName());
        }
    }

    private void extracted(HangerStationQueryDto queryStationDto, QueryWrapper<Station> queryWrapper) {
        if (StrUtil.isNotBlank(queryStationDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryStationDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryStationDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryStationDto.getStationCode())) {
            queryWrapper.like("station_code", queryStationDto.getStationCode());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqStationCode())) {
            queryWrapper.eq("station_code", queryStationDto.getEqStationCode());
        }


        if (StrUtil.isNotBlank(queryStationDto.getStationName())) {
            queryWrapper.like("station_name", queryStationDto.getStationName());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqStationName())) {
            queryWrapper.eq("station_name", queryStationDto.getEqStationName());
        }


        if (StrUtil.isNotBlank(queryStationDto.getStationTypeCode())) {
            queryWrapper.like("station_type_code", queryStationDto.getStationTypeCode());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqstationTypeCode())) {
            queryWrapper.eq("station_type_code", queryStationDto.getEqstationTypeCode());
        }
        if (StrUtil.isNotBlank(queryStationDto.getNonStationTypeCode())) {
            queryWrapper.ne("station_type_code", queryStationDto.getNonStationTypeCode());
        }

        if (StrUtil.isNotBlank(queryStationDto.getLineId())) {
            queryWrapper.like("line_id", queryStationDto.getLineId());
        }
        if (StrUtil.isNotBlank(queryStationDto.getEqLineId())) {
            queryWrapper.eq("line_id", queryStationDto.getEqLineId());
        }
        if (CollUtil.isNotEmpty(queryStationDto.getLineIdList())) {
            queryWrapper.in("line_id", queryStationDto.getLineIdList());
        }


        if (queryStationDto.getStationStatus() != null) {
            queryWrapper.eq("station_status", queryStationDto.getStationStatus());
        }
    }

    @Override
    public Integer stationUpHandfullstatus(String stationCode, String fullStatus) {
        return dao.stationUpHandfullstatus(stationCode, fullStatus);
    }
    
    
    @Override
    public Integer queryOntrckVolm(String stationId, String updateTime) {
        return dao.queryOntrckVolm(stationId, updateTime);
    }
    @Override
    public Integer queryOntransitVolm(String stationId, String updateTime) {
        return dao.queryOntransitVolm(stationId, updateTime);
    }
    
    @Override
    public Integer queryOntrckVolmNottime(String stationId) {
        return dao.queryOntrckVolmNottime(stationId);
    }
    @Override
    public Integer queryOntransitVolmNottime(String stationId) {
        return dao.queryOntransitVolmNottime(stationId);
    }

    @Override
    public void updateCarrierCountIn(String stationId) {
        dao.updateCarrierCountIn(stationId);
    }

}
