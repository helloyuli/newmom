package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.StationOrbitAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StationOrbitModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StationOrbitQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StationOrbitViewDto;
import com.cnatii.mom.hanger.biz.StationOrbitBiz;
import com.cnatii.mom.hanger.dao.StationOrbitDao;
import com.cnatii.mom.hanger.entity.StationOrbit;
import com.cnatii.mom.hanger.mapper.StationOrbitMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 吊挂站位轨道配置 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
@Service
public class StationOrbitBizImpl extends ServiceImpl<StationOrbitDao, StationOrbit> implements StationOrbitBiz {

    private final StationOrbitDao dao;

    @Autowired(required = false)
    public StationOrbitBizImpl(StationOrbitDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂站位轨道配置信息
     *
     * @param addStationOrbitDto 新增吊挂站位轨道配置信息
     * @return 新增吊挂站位轨道配置信息
     */
    @Override
    public Boolean add(StationOrbitAddDto addStationOrbitDto) {
        StationOrbit info = StationOrbitMapper.INSTANCE.addDto2Entity(addStationOrbitDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setInOrbitCode(StringUtils.defaultString(info.getInOrbitCode()));
        info.setOrbitStatus(StringUtils.defaultString(info.getOrbitStatus()));
        info.setOrbitStatusName(StringUtils.defaultString(info.getOrbitStatusName()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂站位轨道配置信息
     *
     * @param addStationOrbitDtoList 批量新增吊挂站位轨道配置信息
     * @return 批量新增吊挂站位轨道配置信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StationOrbitAddDto> addStationOrbitDtoList) {
        List<StationOrbit> infoList = StationOrbitMapper.INSTANCE.addDtoList2Entity(addStationOrbitDtoList);

        int size = infoList.size();
        int count = 0;
        for (StationOrbit info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setInOrbitCode(StringUtils.defaultString(info.getInOrbitCode()));
            info.setOrbitStatus(StringUtils.defaultString(info.getOrbitStatus()));
            info.setOrbitStatusName(StringUtils.defaultString(info.getOrbitStatusName()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新吊挂站位轨道配置信息
     *
     * @param modifyStationOrbitDto 更新吊挂站位轨道配置信息
     * @return 更新吊挂站位轨道配置信息
     */
    @Override
    public Boolean update(StationOrbitModifyDto modifyStationOrbitDto) {
        StationOrbit info = StationOrbitMapper.INSTANCE.modifyDto2Entity(modifyStationOrbitDto);

        UpdateWrapper<StationOrbit> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StationOrbit::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂站位轨道配置信息
     *
     * @param id 吊挂站位轨道配置Id
     * @return 删除吊挂站位轨道配置信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StationOrbit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StationOrbit::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    @Override
    public Boolean deleteByStationId(String stationId) {
        QueryWrapper<StationOrbit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StationOrbit::getStationId, stationId);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂站位轨道配置 信息
     *
     * @param queryStationOrbitDto 查询吊挂站位轨道配置dto
     * @return 吊挂站位轨道配置 信息
     */
    @Override
    public StationOrbit queryByModel(StationOrbitQueryDto queryStationOrbitDto) {
        QueryWrapper<StationOrbit> queryWrapper = buildQueryWrapper(queryStationOrbitDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂站位轨道配置ID查询吊挂站位轨道配置信息
     *
     * @param id 吊挂站位轨道配置ID
     * @return 根据吊挂站位轨道配置ID查询吊挂站位轨道配置信息
     */
    @Override
    public StationOrbit queryById(String id) {
        QueryWrapper<StationOrbit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StationOrbit::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂站位轨道配置列表（不分页）
     *
     * @param queryStationOrbitDto 查询吊挂站位轨道配置dto
     * @return 吊挂站位轨道配置列表
     */
    @Override
    public List<StationOrbit> queryList(StationOrbitQueryDto queryStationOrbitDto) {

        // 1、查询吊挂站位轨道配置列表信息
        return dao.selectList(buildQueryWrapper(queryStationOrbitDto));
    }


    /**
     * 分页查询吊挂站位轨道配置列表
     *
     * @param queryStationOrbitDto 查询吊挂站位轨道配置dto
     * @return 吊挂站位轨道配置列表
     */
    @Override
    public PageInfo<StationOrbitViewDto> queryStationOrbitPage(StationOrbitQueryDto queryStationOrbitDto) {
        if (queryStationOrbitDto.getIndex() != null && queryStationOrbitDto.getSize() != null) {
            PageHelper.startPage(queryStationOrbitDto.getIndex(), queryStationOrbitDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂站位轨道配置列表信息
        List<StationOrbit> infoList = dao.selectList(buildQueryWrapper(queryStationOrbitDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StationOrbit> srcPageInfo = new PageInfo<>(infoList);

        return StationOrbitMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询吊挂站位轨道配置条件信息
     *
     * @param queryStationOrbitDto 查询吊挂站位轨道配置dto
     * @return 查询吊挂站位轨道配置条件
     */
    private QueryWrapper<StationOrbit> buildQueryWrapper(StationOrbitQueryDto queryStationOrbitDto) {
        QueryWrapper<StationOrbit> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryStationOrbitDto.getId())) {
            queryWrapper.eq("id", queryStationOrbitDto.getId());
        }

        if (CollUtil.isNotEmpty(queryStationOrbitDto.getIdList())) {
            queryWrapper.in("id", queryStationOrbitDto.getIdList());
        }

        extracted(queryStationOrbitDto, queryWrapper);

        if (queryStationOrbitDto.getOnTransitVolume() != null) {
            queryWrapper.eq("on_transit_volume", queryStationOrbitDto.getOnTransitVolume());
        }

        extracted1(queryStationOrbitDto, queryWrapper);

        if (queryStationOrbitDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryStationOrbitDto.getUpdateTime());
        }


        if (queryStationOrbitDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryStationOrbitDto.getDelFlag());
        }

        // 创建时间条件
        if (queryStationOrbitDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryStationOrbitDto.getStartCreateTime());
        }
        if (queryStationOrbitDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryStationOrbitDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryStationOrbitDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryStationOrbitDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted1(StationOrbitQueryDto queryStationOrbitDto, QueryWrapper<StationOrbit> queryWrapper) {
        if (queryStationOrbitDto.getOnTrackVolume() != null) {
            queryWrapper.eq("on_track_volume", queryStationOrbitDto.getOnTrackVolume());
        }


        if (queryStationOrbitDto.getCurrentVolume() != null) {
            queryWrapper.eq("current_volume", queryStationOrbitDto.getCurrentVolume());
        }

        if (StrUtil.isNotBlank(queryStationOrbitDto.getOrbitHardLoadStatus())) {
            queryWrapper.eq("orbit_hard_load_status", queryStationOrbitDto.getOrbitHardLoadStatus());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getRemarks())) {
            queryWrapper.like("remarks", queryStationOrbitDto.getRemarks());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqRemarks())) {
            queryWrapper.eq("remarks", queryStationOrbitDto.getEqRemarks());
        }


        if (queryStationOrbitDto.getSortNum() != null) {
            queryWrapper.eq("sort_num", queryStationOrbitDto.getSortNum());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getCreator())) {
            queryWrapper.like("creator", queryStationOrbitDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqCreator())) {
            queryWrapper.eq("creator", queryStationOrbitDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getCreateName())) {
            queryWrapper.like("create_name", queryStationOrbitDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryStationOrbitDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getUpdater())) {
            queryWrapper.like("updater", queryStationOrbitDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryStationOrbitDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getUpdateName())) {
            queryWrapper.like("update_name", queryStationOrbitDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryStationOrbitDto.getEqUpdateName());
        }
    }

    private void extracted(StationOrbitQueryDto queryStationOrbitDto, QueryWrapper<StationOrbit> queryWrapper) {
        if (StrUtil.isNotBlank(queryStationOrbitDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryStationOrbitDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryStationOrbitDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getStationId())) {
            queryWrapper.like("station_id", queryStationOrbitDto.getStationId());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqStationId())) {
            queryWrapper.eq("station_id", queryStationOrbitDto.getEqStationId());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getStationCode())) {
            queryWrapper.like("station_code", queryStationOrbitDto.getStationCode());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqStationCode())) {
            queryWrapper.eq("station_code", queryStationOrbitDto.getEqStationCode());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getInOrbitCode())) {
            queryWrapper.like("in_orbit_code", queryStationOrbitDto.getInOrbitCode());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqInOrbitCode())) {
            queryWrapper.eq("in_orbit_code", queryStationOrbitDto.getEqInOrbitCode());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getOrbitStatus())) {
            queryWrapper.like("orbit_status", queryStationOrbitDto.getOrbitStatus());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqOrbitStatus())) {
            queryWrapper.eq("orbit_status", queryStationOrbitDto.getEqOrbitStatus());
        }


        if (StrUtil.isNotBlank(queryStationOrbitDto.getOrbitStatusName())) {
            queryWrapper.like("orbit_status_name", queryStationOrbitDto.getOrbitStatusName());
        }
        if (StrUtil.isNotBlank(queryStationOrbitDto.getEqOrbitStatusName())) {
            queryWrapper.eq("orbit_status_name", queryStationOrbitDto.getEqOrbitStatusName());
        }


        if (queryStationOrbitDto.getMaxVolume() != null) {
            queryWrapper.eq("max_volume", queryStationOrbitDto.getMaxVolume());
        }
    }

    /**
     * 更新或获取站点轨道的完整状态信息
     *
     * @param inOrbitCode 轨道代码，用于标识特定的轨道信息
     * @param fullStatus  完整状态值，表示轨道的完整状态信息
     * @return 返回更新或查询后的完整状态结果
     */
    @Override
    public Integer stationOrbitUpHandfullstatus(String inOrbitCode, String fullStatus) {
        return dao.stationOrbitUpHandfullstatus(inOrbitCode, fullStatus);
    }

    /**
     * 获取站点轨道的载货状态信息
     *
     * @param inOrbitId  轨道ID，用于标识特定的轨道信息
     * @param fullStatus 完整状态值，表示轨道的完整状态信息
     * @return 载货状态结果
     */
    @Override
    public Integer stationOrbitUpHandLoadstatus(String inOrbitId, String fullStatus) {
        return dao.stationOrbitUpHandLoadstatus(inOrbitId, fullStatus);
    }

    /**
     * 查询轨道的在轨道中的货物数量
     *
     * @param inOrbitCode 轨道代码，用于标识特定的轨道信息
     * @param updateTime  更新时间，用于指定查询的更新时间
     * @return 在轨道中的货物数量
     */
    @Override
    public Integer queryOrbitOntrckVolm(String inOrbitCode, String updateTime) {
        return dao.queryOrbitOntrckVolm(inOrbitCode, updateTime);
    }

    /**
     * 获取轨道的在运输中的货物数量
     *
     * @param inOrbitCode 轨道代码，用于标识特定的轨道信息
     * @param updateTime  跟新时间，用于指定查询的更新时间
     * @return 在运输中的货物数量
     */
    @Override
    public Integer queryOrbitOntransitVolm(String inOrbitCode, String updateTime) {
        return dao.queryOrbitOntransitVolm(inOrbitCode, updateTime);
    }

    /**
     * 更新轨道的载货数量
     *
     * @param orbitId 轨道ID，用于标识特定的轨道信息
     */
    @Override
    public void updateCarrierCountIn(String orbitId) {
        dao.updateCarrierCountIn(orbitId);
    }
}
