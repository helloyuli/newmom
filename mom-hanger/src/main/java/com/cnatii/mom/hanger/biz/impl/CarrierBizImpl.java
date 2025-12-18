package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCarrierQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCarrierViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.CarrierBiz;
import com.cnatii.mom.hanger.dao.CarrierDao;
import com.cnatii.mom.hanger.entity.Carrier;
import com.cnatii.mom.hanger.mapper.CarrierMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 吊挂衣架信息 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
@Service
public class CarrierBizImpl extends ServiceImpl<CarrierDao, Carrier> implements CarrierBiz {

    private final CarrierDao dao;

    @Autowired(required = false)
    public CarrierBizImpl(CarrierDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂衣架信息信息
     *
     * @param addCarrierDto 新增吊挂衣架信息信息
     * @return 新增吊挂衣架信息信息
     */
    @Override
    public String add(HangerCarrierAddDto addCarrierDto) {
        Carrier info = CarrierMapper.INSTANCE.addDto2Entity(addCarrierDto);
        if (addCarrierDto.getIsAutoFillSpecial() != null && addCarrierDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addCarrierDto.getIsAutoFill() != null && addCarrierDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(CommonStringUtils.defaultString(info.getId()));
        info.setTenantId(TenantEnum.CHANGTING.getCode());
        info.setCode(CommonStringUtils.defaultString(info.getCode()));
        info.setCurrentLineId(CommonStringUtils.defaultString(info.getCurrentLineId()));
        info.setCurrentStationId(CommonStringUtils.defaultString(info.getCurrentStationId()));
        info.setPrevStationId(CommonStringUtils.defaultString(info.getPrevStationId()));
        info.setNextStationId(CommonStringUtils.defaultString(info.getNextStationId()));
        info.setStyle(CommonStringUtils.defaultString(info.getStyle()));
        info.setArticleNo(CommonStringUtils.defaultString(info.getArticleNo()));
        info.setRemarks(CommonStringUtils.defaultString(info.getRemarks()));
        info.setHangerBrandCode(CommonStringUtils.defaultString(info.getHangerBrandCode()));
        info.setHangerBrandName(CommonStringUtils.defaultString(info.getHangerBrandName()));


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增吊挂衣架信息信息
     *
     * @param addCarrierDtoList 批量新增吊挂衣架信息信息
     * @return 批量新增吊挂衣架信息信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<HangerCarrierAddDto> addCarrierDtoList) {
        List<Carrier> infoList = CarrierMapper.INSTANCE.addDtoList2Entity(addCarrierDtoList);
        if (addCarrierDtoList.get(0).getIsAutoFill() != null && addCarrierDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addCarrierDtoList.get(0).getIsAutoFillSpecial() != null && addCarrierDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        int size = infoList.size();
        int count = 0;
        for (Carrier info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(CommonStringUtils.defaultString(info.getId()));
            info.setTenantId(CommonStringUtils.defaultString(info.getTenantId()));
            info.setCode(CommonStringUtils.defaultString(info.getCode()));
            info.setCurrentLineId(CommonStringUtils.defaultString(info.getCurrentLineId()));
            info.setCurrentStationId(CommonStringUtils.defaultString(info.getCurrentStationId()));
            info.setPrevStationId(CommonStringUtils.defaultString(info.getPrevStationId()));
            info.setNextStationId(CommonStringUtils.defaultString(info.getNextStationId()));
            info.setStyle(CommonStringUtils.defaultString(info.getStyle()));
            info.setArticleNo(CommonStringUtils.defaultString(info.getArticleNo()));
            info.setRemarks(CommonStringUtils.defaultString(info.getRemarks()));
            info.setCreator(CommonStringUtils.defaultString(info.getCreator()));
            info.setCreateName(CommonStringUtils.defaultString(info.getCreateName()));
            info.setUpdater(CommonStringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(CommonStringUtils.defaultString(info.getUpdateName()));
            info.setHangerBrandCode(CommonStringUtils.defaultString(info.getHangerBrandCode()));
            info.setHangerBrandName(CommonStringUtils.defaultString(info.getHangerBrandName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新吊挂衣架信息信息
     *
     * @param modifyCarrierDto 更新吊挂衣架信息信息
     * @return 更新吊挂衣架信息信息
     */
    @Override
    public Boolean update(HangerCarrierModifyDto modifyCarrierDto) {
        Carrier info = CarrierMapper.INSTANCE.modifyDto2Entity(modifyCarrierDto);
        if (modifyCarrierDto.getIsAutoFillSpecial() != null && modifyCarrierDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyCarrierDto.getIsAutoFill() != null && modifyCarrierDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }
        UpdateWrapper<Carrier> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Carrier::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    /**
     * 更新吊挂衣架信息信息
     *
     * @param modifyCarrierDto 更新吊挂衣架信息信息
     * @return 更新吊挂衣架信息信息
     */
    @Override
    public void updateTime(HangerCarrierModifyDto modifyCarrierDto) {
        String updateTime=CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD, modifyCarrierDto.getUpdateTime()) + " 00:00:00";
        dao.updateCarrierUpdateTime(modifyCarrierDto.getId(), updateTime);
    }


    /**
     * 删除吊挂衣架信息信息
     *
     * @param id 吊挂衣架信息Id
     * @return 删除吊挂衣架信息信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Carrier> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Carrier::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂衣架信息 信息
     *
     * @param queryCarrierDto 查询吊挂衣架信息dto
     * @return 吊挂衣架信息 信息
     */
    @Override
    public Carrier queryByModel(HangerCarrierQueryDto queryCarrierDto) {
        QueryWrapper<Carrier> queryWrapper = buildQueryWrapper(queryCarrierDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂衣架信息ID查询吊挂衣架信息信息
     *
     * @param id 吊挂衣架信息ID
     * @return 根据吊挂衣架信息ID查询吊挂衣架信息信息
     */
    @Override
    public Carrier queryById(String id) {
        QueryWrapper<Carrier> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Carrier::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂衣架信息列表（不分页）
     *
     * @param queryCarrierDto 查询吊挂衣架信息dto
     * @return 吊挂衣架信息列表
     */
    @Override
    public List<Carrier> queryList(HangerCarrierQueryDto queryCarrierDto) {

        // 1、查询吊挂衣架信息列表信息
        return dao.selectList(buildQueryWrapper(queryCarrierDto));
    }


    /**
     * 分页查询吊挂衣架信息列表
     *
     * @param queryCarrierDto 查询吊挂衣架信息dto
     * @return 吊挂衣架信息列表
     */
    @Override
    public PageInfo<HangerCarrierViewDto> queryCarrierPage(HangerCarrierQueryDto queryCarrierDto) {
        if (queryCarrierDto.getIndex() != null && queryCarrierDto.getSize() != null) {
            PageHelper.startPage(queryCarrierDto.getIndex(), queryCarrierDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂衣架信息列表信息
        List<Carrier> infoList = dao.selectList(buildQueryWrapper(queryCarrierDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Carrier> srcPageInfo = new PageInfo<>(infoList);

        return CarrierMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<Carrier> queryInventoryModelList(HangerCarrierQueryDto queryCarrierDto) {
        //1.创建查询条件构造器
        QueryWrapper<Carrier> queryWrapper = new QueryWrapper<>();

        if (CollUtil.isNotEmpty(queryCarrierDto.getCurrentStationIds())){
            queryWrapper.in("current_station_id", queryCarrierDto.getCurrentStationIds());
        }

        if (StrUtil.isNotBlank(queryCarrierDto.getCurrentStationId())) {
            queryWrapper.eq("current_station_id", queryCarrierDto.getCurrentStationId());
        }

        if (StrUtil.isNotBlank(queryCarrierDto.getStyle())) {
            queryWrapper.like("style", queryCarrierDto.getStyle());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqStyle())) {
            queryWrapper.eq("style", queryCarrierDto.getEqStyle());
        }

        if (StrUtil.isNotBlank(queryCarrierDto.getArticleNo())) {
            queryWrapper.like("article_no", queryCarrierDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryCarrierDto.getEqArticleNo());
        }

        if (StrUtil.isNotBlank(queryCarrierDto.getSingleFlowMeasures())) {
            queryWrapper.like("single_flow_measures", queryCarrierDto.getSingleFlowMeasures());
            queryWrapper.eq("single_flow_measures", queryCarrierDto.getSingleFlowMeasures());
        }

        if (StrUtil.isNotBlank(queryCarrierDto.getCountryName())) {
            queryWrapper.like("country_name", queryCarrierDto.getCountryName());
            queryWrapper.eq("country_name", queryCarrierDto.getCountryName());
        }

        queryWrapper.select("current_station_id", "COUNT(*) as remarks","current_line_id","article_no",
                "style","single_flow_measures","country_name","single_flow_id");

        queryWrapper.groupBy("current_station_id","current_line_id", "article_no", "style","single_flow_id","country_name"
        ,"single_flow_measures", "country_name", "single_flow_id");

        //2.查询吊挂衣架信息列表信息
        return dao.selectList(queryWrapper);
    }

    /**
     * 组装查询吊挂衣架信息条件信息
     *
     * @param queryCarrierDto 查询吊挂衣架信息dto
     * @return 查询吊挂衣架信息条件
     */
    private QueryWrapper<Carrier> buildQueryWrapper(HangerCarrierQueryDto queryCarrierDto) {
        QueryWrapper<Carrier> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryCarrierDto.getId())) {
            queryWrapper.eq("id", queryCarrierDto.getId());
        }

        if (CollUtil.isNotEmpty(queryCarrierDto.getIdList())) {
            queryWrapper.in("id", queryCarrierDto.getIdList());
        }

        extracted(queryCarrierDto, queryWrapper);

        if (StrUtil.isNotBlank(queryCarrierDto.getNextStationId())) {
            queryWrapper.eq("next_station_id", queryCarrierDto.getNextStationId());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqNextStationId())) {
            queryWrapper.eq("next_station_id", queryCarrierDto.getEqNextStationId());
        }

        extracted1(queryCarrierDto, queryWrapper);

        extracted2(queryCarrierDto, queryWrapper);

        if (StrUtil.isBlank(queryCarrierDto.getSortColumn())) {
            queryWrapper.orderByAsc("update_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryCarrierDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted2(HangerCarrierQueryDto queryCarrierDto, QueryWrapper<Carrier> queryWrapper) {
        if (StrUtil.isNotBlank(queryCarrierDto.getCreateName())) {
            queryWrapper.like("create_name", queryCarrierDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryCarrierDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getUpdater())) {
            queryWrapper.like("updater", queryCarrierDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryCarrierDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getUpdateName())) {
            queryWrapper.like("update_name", queryCarrierDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryCarrierDto.getEqUpdateName());
        }


        if (queryCarrierDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryCarrierDto.getUpdateTime());
        }


        if (queryCarrierDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryCarrierDto.getDelFlag());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getHangerBrandCode())) {
            queryWrapper.like("hanger_brand_code", queryCarrierDto.getHangerBrandCode());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqHangerBrandCode())) {
            queryWrapper.eq("hanger_brand_code", queryCarrierDto.getEqHangerBrandCode());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getHangerBrandName())) {
            queryWrapper.like("hanger_brand_name", queryCarrierDto.getHangerBrandName());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqHangerBrandName())) {
            queryWrapper.eq("hanger_brand_name", queryCarrierDto.getEqHangerBrandName());
        }

        // 创建时间条件
        if (queryCarrierDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryCarrierDto.getStartCreateTime());
        }
        if (queryCarrierDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryCarrierDto.getEndCreateTime());
        }
    }

    private void extracted1(HangerCarrierQueryDto queryCarrierDto, QueryWrapper<Carrier> queryWrapper) {
        if (StrUtil.isNotBlank(queryCarrierDto.getStationOrbitId())) {
            queryWrapper.eq("station_orbit_id", queryCarrierDto.getStationOrbitId());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getNextOrbitCode())) {
            queryWrapper.eq("next_orbit_code", queryCarrierDto.getNextOrbitCode());
        }

        if (StrUtil.isNotBlank(queryCarrierDto.getPrevStationOrbitId())) {
            queryWrapper.eq("prev_station_orbit_id", queryCarrierDto.getPrevStationOrbitId());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getPrevInOrbitCode())) {
            queryWrapper.eq("prev_in_orbit_code", queryCarrierDto.getPrevInOrbitCode());
        }

        if (StrUtil.isNotBlank(queryCarrierDto.getStyle())) {
            queryWrapper.like("style", queryCarrierDto.getStyle());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqStyle())) {
            queryWrapper.eq("style", queryCarrierDto.getEqStyle());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getArticleNo())) {
            queryWrapper.like("article_no", queryCarrierDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryCarrierDto.getEqArticleNo());
        }


        if (queryCarrierDto.getSort() != null) {
            queryWrapper.eq("sort", queryCarrierDto.getSort());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getRemarks())) {
            queryWrapper.like("remarks", queryCarrierDto.getRemarks());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqRemarks())) {
            queryWrapper.eq("remarks", queryCarrierDto.getEqRemarks());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getCreator())) {
            queryWrapper.like("creator", queryCarrierDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqCreator())) {
            queryWrapper.eq("creator", queryCarrierDto.getEqCreator());
        }
    }

    private void extracted(HangerCarrierQueryDto queryCarrierDto, QueryWrapper<Carrier> queryWrapper) {
        if (StrUtil.isNotBlank(queryCarrierDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryCarrierDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryCarrierDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getCode())) {
            queryWrapper.like("code", queryCarrierDto.getCode());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqCode())) {
            queryWrapper.eq("code", queryCarrierDto.getEqCode());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getCurrentLineId())) {
            queryWrapper.eq("current_line_id", queryCarrierDto.getCurrentLineId());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqCurrentLineId())) {
            queryWrapper.eq("current_line_id", queryCarrierDto.getEqCurrentLineId());
        }

        if (queryCarrierDto.getStatus() != null) {
            queryWrapper.eq("status", queryCarrierDto.getStatus());
        }

        if (queryCarrierDto.getLockStatus() != null) {
            queryWrapper.eq("lock_status", queryCarrierDto.getLockStatus());
        }

        if (StrUtil.isNotBlank(queryCarrierDto.getCurrentStationId())) {
            queryWrapper.eq("current_station_id", queryCarrierDto.getCurrentStationId());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqCurrentStationId())) {
            queryWrapper.eq("current_station_id", queryCarrierDto.getEqCurrentStationId());
        }


        if (StrUtil.isNotBlank(queryCarrierDto.getPrevStationId())) {
            queryWrapper.eq("prev_station_id", queryCarrierDto.getPrevStationId());
        }
        if (StrUtil.isNotBlank(queryCarrierDto.getEqPrevStationId())) {
            queryWrapper.eq("prev_station_id", queryCarrierDto.getEqPrevStationId());
        }

        if (StrUtil.isNotBlank(queryCarrierDto.getSingleFlowMeasures())) {
            queryWrapper.like("single_flow_measures", queryCarrierDto.getSingleFlowMeasures());
            queryWrapper.eq("single_flow_measures", queryCarrierDto.getSingleFlowMeasures());
        }
    }

    @Override
    public PageInfo<HangerCarrierViewDto> queryStationCarrier(HangerCarrierQueryDto queryCarrierDto){
        if (queryCarrierDto.getIndex() != null && queryCarrierDto.getSize() != null) {
            PageHelper.startPage(queryCarrierDto.getIndex(), queryCarrierDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂衣架信息列表信息
        List<Carrier> infoList = dao.queryStationCarrier(queryCarrierDto.getCurrentStationId());
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Carrier> srcPageInfo = new PageInfo<>(infoList);

        return CarrierMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }
}
