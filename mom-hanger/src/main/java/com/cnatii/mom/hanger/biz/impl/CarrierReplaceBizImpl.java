package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.CarrierReplaceAddDto;
import com.cnatii.mom.common.hanger.dto.modify.CarrierReplaceModifyDto;
import com.cnatii.mom.common.hanger.dto.query.CarrierReplaceQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierReplaceViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.CarrierReplaceBiz;
import com.cnatii.mom.hanger.dao.CarrierReplaceDao;
import com.cnatii.mom.hanger.entity.CarrierReplace;
import com.cnatii.mom.hanger.mapper.CarrierReplaceMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 吊挂衣架更换表流水信息 服务实现类
 * </p>
 *
 * @author ZhangYu
 * @since 2024-04-18
 */
@Service
public class CarrierReplaceBizImpl extends ServiceImpl<CarrierReplaceDao, CarrierReplace> implements CarrierReplaceBiz {

    private final CarrierReplaceDao dao;

    @Autowired(required = false)
    public CarrierReplaceBizImpl(CarrierReplaceDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂衣架更换表流水信息信息
     *
     * @param addCarrierReplaceDto 新增吊挂衣架更换表流水信息信息
     * @return 新增吊挂衣架更换表流水信息信息
     */
    @Override
    public Boolean add(CarrierReplaceAddDto addCarrierReplaceDto) {
        CarrierReplace info = CarrierReplaceMapper.INSTANCE.addDto2Entity(addCarrierReplaceDto);
        if (addCarrierReplaceDto.getIsAutoFillSpecial() != null && addCarrierReplaceDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addCarrierReplaceDto.getIsAutoFill() != null && addCarrierReplaceDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setOldCarrierCode(StringUtils.defaultString(info.getOldCarrierCode()));
        info.setNewCarrierCode(StringUtils.defaultString(info.getNewCarrierCode()));
        info.setSingleFlowId(StringUtils.defaultString(info.getSingleFlowId()));
        info.setStyle(StringUtils.defaultString(info.getStyle()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
        info.setNextStationId(StringUtils.defaultString(info.getNextStationId()));
        info.setInOrbitCode(StringUtils.defaultString(info.getInOrbitCode()));
        info.setNextOrbitCode(StringUtils.defaultString(info.getNextOrbitCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂衣架更换表流水信息信息
     *
     * @param addCarrierReplaceDtoList 批量新增吊挂衣架更换表流水信息信息
     * @return 批量新增吊挂衣架更换表流水信息信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CarrierReplaceAddDto> addCarrierReplaceDtoList) {
        List<CarrierReplace> infoList = CarrierReplaceMapper.INSTANCE.addDtoList2Entity(addCarrierReplaceDtoList);
        if (addCarrierReplaceDtoList.get(0).getIsAutoFill() != null && addCarrierReplaceDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addCarrierReplaceDtoList.get(0).getIsAutoFillSpecial() != null && addCarrierReplaceDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (CarrierReplace info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setOldCarrierCode(StringUtils.defaultString(info.getOldCarrierCode()));
            info.setNewCarrierCode(StringUtils.defaultString(info.getNewCarrierCode()));
            info.setSingleFlowId(StringUtils.defaultString(info.getSingleFlowId()));
            info.setStyle(StringUtils.defaultString(info.getStyle()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
            info.setNextStationId(StringUtils.defaultString(info.getNextStationId()));
            info.setInOrbitCode(StringUtils.defaultString(info.getInOrbitCode()));
            info.setNextOrbitCode(StringUtils.defaultString(info.getNextOrbitCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新吊挂衣架更换表流水信息信息
     *
     * @param modifyCarrierReplaceDto 更新吊挂衣架更换表流水信息信息
     * @return 更新吊挂衣架更换表流水信息信息
     */
    @Override
    public Boolean update(CarrierReplaceModifyDto modifyCarrierReplaceDto) {
        CarrierReplace info = CarrierReplaceMapper.INSTANCE.modifyDto2Entity(modifyCarrierReplaceDto);
        if (modifyCarrierReplaceDto.getIsAutoFillSpecial() != null && modifyCarrierReplaceDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyCarrierReplaceDto.getIsAutoFill() != null && modifyCarrierReplaceDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<CarrierReplace> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CarrierReplace::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂衣架更换表流水信息信息
     *
     * @param id 吊挂衣架更换表流水信息Id
     * @return 删除吊挂衣架更换表流水信息信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CarrierReplace> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarrierReplace::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂衣架更换表流水信息 信息
     *
     * @param queryCarrierReplaceDto 查询吊挂衣架更换表流水信息dto
     * @return 吊挂衣架更换表流水信息 信息
     */
    @Override
    public CarrierReplace queryByModel(CarrierReplaceQueryDto queryCarrierReplaceDto) {
        QueryWrapper<CarrierReplace> queryWrapper = buildQueryWrapper(queryCarrierReplaceDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂衣架更换表流水信息ID查询吊挂衣架更换表流水信息信息
     *
     * @param id 吊挂衣架更换表流水信息ID
     * @return 根据吊挂衣架更换表流水信息ID查询吊挂衣架更换表流水信息信息
     */
    @Override
    public CarrierReplace queryById(String id) {
        QueryWrapper<CarrierReplace> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarrierReplace::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂衣架更换表流水信息列表（不分页）
     *
     * @param queryCarrierReplaceDto 查询吊挂衣架更换表流水信息dto
     * @return 吊挂衣架更换表流水信息列表
     */
    @Override
    public List<CarrierReplace> queryList(CarrierReplaceQueryDto queryCarrierReplaceDto) {

        // 1、查询吊挂衣架更换表流水信息列表信息
        return dao.selectList(buildQueryWrapper(queryCarrierReplaceDto));
    }


    /**
     * 分页查询吊挂衣架更换表流水信息列表
     *
     * @param queryCarrierReplaceDto 查询吊挂衣架更换表流水信息dto
     * @return 吊挂衣架更换表流水信息列表
     */
    @Override
    public PageInfo<CarrierReplaceViewDto> queryCarrierReplacePage(CarrierReplaceQueryDto queryCarrierReplaceDto) {
        if (queryCarrierReplaceDto.getIndex() != null && queryCarrierReplaceDto.getSize() != null) {
            PageHelper.startPage(queryCarrierReplaceDto.getIndex(), queryCarrierReplaceDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂衣架更换表流水信息列表信息
        List<CarrierReplace> infoList = dao.selectList(buildQueryWrapper(queryCarrierReplaceDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CarrierReplace> srcPageInfo = new PageInfo<>(infoList);

        return CarrierReplaceMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询吊挂衣架更换表流水信息条件信息
     *
     * @param queryCarrierReplaceDto 查询吊挂衣架更换表流水信息dto
     * @return 查询吊挂衣架更换表流水信息条件
     */
    private QueryWrapper<CarrierReplace> buildQueryWrapper(CarrierReplaceQueryDto queryCarrierReplaceDto) {
        QueryWrapper<CarrierReplace> queryWrapper = new QueryWrapper<>();

        extracted(queryCarrierReplaceDto, queryWrapper);

        extracted1(queryCarrierReplaceDto, queryWrapper);

        // 创建时间条件
        if (queryCarrierReplaceDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryCarrierReplaceDto.getStartCreateTime());
        }
        if (queryCarrierReplaceDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryCarrierReplaceDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryCarrierReplaceDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryCarrierReplaceDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted1(CarrierReplaceQueryDto queryCarrierReplaceDto, QueryWrapper<CarrierReplace> queryWrapper) {
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getCurrentLineId())) {
            queryWrapper.like("current_line_id", queryCarrierReplaceDto.getCurrentLineId());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqCurrentLineId())) {
            queryWrapper.eq("current_line_id", queryCarrierReplaceDto.getEqCurrentLineId());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getCurrentStationId())) {
            queryWrapper.like("current_station_id", queryCarrierReplaceDto.getCurrentStationId());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqCurrentStationId())) {
            queryWrapper.eq("current_station_id", queryCarrierReplaceDto.getEqCurrentStationId());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getNextStationId())) {
            queryWrapper.like("next_station_id", queryCarrierReplaceDto.getNextStationId());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqNextStationId())) {
            queryWrapper.eq("next_station_id", queryCarrierReplaceDto.getEqNextStationId());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getInOrbitCode())) {
            queryWrapper.like("in_orbit_code", queryCarrierReplaceDto.getInOrbitCode());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqInOrbitCode())) {
            queryWrapper.eq("in_orbit_code", queryCarrierReplaceDto.getEqInOrbitCode());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getNextOrbitCode())) {
            queryWrapper.like("next_orbit_code", queryCarrierReplaceDto.getNextOrbitCode());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqNextOrbitCode())) {
            queryWrapper.eq("next_orbit_code", queryCarrierReplaceDto.getEqNextOrbitCode());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getCreator())) {
            queryWrapper.like("creator", queryCarrierReplaceDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqCreator())) {
            queryWrapper.eq("creator", queryCarrierReplaceDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getCreateName())) {
            queryWrapper.like("create_name", queryCarrierReplaceDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryCarrierReplaceDto.getEqCreateName());
        }
    }

    private void extracted(CarrierReplaceQueryDto queryCarrierReplaceDto, QueryWrapper<CarrierReplace> queryWrapper) {
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getId())) {
            queryWrapper.eq("id", queryCarrierReplaceDto.getId());
        }

        if (CollUtil.isNotEmpty(queryCarrierReplaceDto.getIdList())) {
            queryWrapper.in("id", queryCarrierReplaceDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryCarrierReplaceDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryCarrierReplaceDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getOldCarrierCode())) {
            queryWrapper.like("old_carrier_code", queryCarrierReplaceDto.getOldCarrierCode());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqOldCarrierCode())) {
            queryWrapper.eq("old_carrier_code", queryCarrierReplaceDto.getEqOldCarrierCode());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getNewCarrierCode())) {
            queryWrapper.like("new_carrier_code", queryCarrierReplaceDto.getNewCarrierCode());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqNewCarrierCode())) {
            queryWrapper.eq("new_carrier_code", queryCarrierReplaceDto.getEqNewCarrierCode());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getSingleFlowId())) {
            queryWrapper.like("single_flow_id", queryCarrierReplaceDto.getSingleFlowId());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqSingleFlowId())) {
            queryWrapper.eq("single_flow_id", queryCarrierReplaceDto.getEqSingleFlowId());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getStyle())) {
            queryWrapper.like("style", queryCarrierReplaceDto.getStyle());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqStyle())) {
            queryWrapper.eq("style", queryCarrierReplaceDto.getEqStyle());
        }


        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getArticleNo())) {
            queryWrapper.like("article_no", queryCarrierReplaceDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryCarrierReplaceDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryCarrierReplaceDto.getEqArticleNo());
        }
    }
}
