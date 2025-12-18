package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.CarrierLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.CarrierLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.CarrierLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierLogViewDto;
import com.cnatii.mom.hanger.biz.CarrierLogBiz;
import com.cnatii.mom.hanger.dao.CarrierLogDao;
import com.cnatii.mom.hanger.entity.CarrierLog;
import com.cnatii.mom.hanger.mapper.CarrierLogMapper;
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
 * 吊挂衣架流水表信息 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@Service
public class CarrierLogBizImpl extends ServiceImpl<CarrierLogDao, CarrierLog> implements CarrierLogBiz {

    private final CarrierLogDao dao;

    @Autowired(required = false)
    public CarrierLogBizImpl(CarrierLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂衣架流水表信息信息
     *
     * @param addCarrierLogDto 新增吊挂衣架流水表信息信息
     * @return 新增吊挂衣架流水表信息信息
     */
    @Override
    public String add(CarrierLogAddDto addCarrierLogDto) {
        CarrierLog info = CarrierLogMapper.INSTANCE.addDto2Entity(addCarrierLogDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
        info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
        info.setCurrentLineId(StringUtils.defaultString(info.getCurrentLineId()));
        info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
        info.setPrevStationId(StringUtils.defaultString(info.getPrevStationId()));
        info.setNextStationId(StringUtils.defaultString(info.getNextStationId()));
        info.setStyle(StringUtils.defaultString(info.getStyle()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));
        info.setHangerBrandCode(StringUtils.defaultString(info.getHangerBrandCode()));
        info.setHangerBrandName(StringUtils.defaultString(info.getHangerBrandName()));
        info.setCreateTime(LocalDateTime.now());
        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增吊挂衣架流水表信息信息
     *
     * @param addCarrierLogDtoList 批量新增吊挂衣架流水表信息信息
     * @return 批量新增吊挂衣架流水表信息信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CarrierLogAddDto> addCarrierLogDtoList) {
        List<CarrierLog> infoList = CarrierLogMapper.INSTANCE.addDtoList2Entity(addCarrierLogDtoList);

        int size = infoList.size();
        int count = 0;
        for (CarrierLog info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
            info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
            info.setCurrentLineId(StringUtils.defaultString(info.getCurrentLineId()));
            info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
            info.setPrevStationId(StringUtils.defaultString(info.getPrevStationId()));
            info.setNextStationId(StringUtils.defaultString(info.getNextStationId()));
            info.setStyle(StringUtils.defaultString(info.getStyle()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));
            info.setHangerBrandCode(StringUtils.defaultString(info.getHangerBrandCode()));
            info.setHangerBrandName(StringUtils.defaultString(info.getHangerBrandName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新吊挂衣架流水表信息信息
     *
     * @param modifyCarrierLogDto 更新吊挂衣架流水表信息信息
     * @return 更新吊挂衣架流水表信息信息
     */
    @Override
    public Boolean update(CarrierLogModifyDto modifyCarrierLogDto) {
        CarrierLog info = CarrierLogMapper.INSTANCE.modifyDto2Entity(modifyCarrierLogDto);

        UpdateWrapper<CarrierLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CarrierLog::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂衣架流水表信息信息
     *
     * @param id 吊挂衣架流水表信息Id
     * @return 删除吊挂衣架流水表信息信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CarrierLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarrierLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂衣架流水表信息 信息
     *
     * @param queryCarrierLogDto 查询吊挂衣架流水表信息dto
     * @return 吊挂衣架流水表信息 信息
     */
    @Override
    public CarrierLog queryByModel(CarrierLogQueryDto queryCarrierLogDto) {
        QueryWrapper<CarrierLog> queryWrapper = buildQueryWrapper(queryCarrierLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂衣架流水表信息ID查询吊挂衣架流水表信息信息
     *
     * @param id 吊挂衣架流水表信息ID
     * @return 根据吊挂衣架流水表信息ID查询吊挂衣架流水表信息信息
     */
    @Override
    public CarrierLog queryById(String id) {
        QueryWrapper<CarrierLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarrierLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂衣架流水表信息列表（不分页）
     *
     * @param queryCarrierLogDto 查询吊挂衣架流水表信息dto
     * @return 吊挂衣架流水表信息列表
     */
    @Override
    public List<CarrierLog> queryList(CarrierLogQueryDto queryCarrierLogDto) {

        // 1、查询吊挂衣架流水表信息列表信息
        return dao.selectList(buildQueryWrapper(queryCarrierLogDto));
    }


    /**
     * 分页查询吊挂衣架流水表信息列表
     *
     * @param queryCarrierLogDto 查询吊挂衣架流水表信息dto
     * @return 吊挂衣架流水表信息列表
     */
    @Override
    public PageInfo<CarrierLogViewDto> queryCarrierLogPage(CarrierLogQueryDto queryCarrierLogDto) {
        if (queryCarrierLogDto.getIndex() != null && queryCarrierLogDto.getSize() != null) {
            PageHelper.startPage(queryCarrierLogDto.getIndex(), queryCarrierLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂衣架流水表信息列表信息
        List<CarrierLog> infoList = dao.selectList(buildQueryWrapper(queryCarrierLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CarrierLog> srcPageInfo = new PageInfo<>(infoList);

        return CarrierLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 根据衣架号和单件流ID为空条件查询最新的一条衣架日志记录
     * {
     * 衣架上裁时新增的衣架日志记录表中拿不到单件流信息,
     * 必须绑定之后进行回写逻辑
     * }
     *
     * @param carrierCode
     * @return
     */
    @Override
    public CarrierLog queryLatestByCarrierCode(String carrierCode) {
        QueryWrapper<CarrierLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("carrier_code", carrierCode);
        queryWrapper.isNull("single_flow_id");
        queryWrapper.orderByDesc("create_time");
        queryWrapper.last("limit 1");

        return dao.selectOne(queryWrapper);
    }


    /**
     * 组装查询吊挂衣架流水表信息条件信息
     *
     * @param queryCarrierLogDto 查询吊挂衣架流水表信息dto
     * @return 查询吊挂衣架流水表信息条件
     */
    private QueryWrapper<CarrierLog> buildQueryWrapper(CarrierLogQueryDto queryCarrierLogDto) {
        QueryWrapper<CarrierLog> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryCarrierLogDto.getId())) {
            queryWrapper.eq("id", queryCarrierLogDto.getId());
        }

        if (CollUtil.isNotEmpty(queryCarrierLogDto.getIdList())) {
            queryWrapper.in("id", queryCarrierLogDto.getIdList());
        }

        extracted(queryCarrierLogDto, queryWrapper);

        if (StrUtil.isNotBlank(queryCarrierLogDto.getNextStationId())) {
            queryWrapper.like("next_station_id", queryCarrierLogDto.getNextStationId());
        }

        extracted1(queryCarrierLogDto, queryWrapper);

        extracted2(queryCarrierLogDto, queryWrapper);

        // 创建时间条件
        if (queryCarrierLogDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryCarrierLogDto.getStartCreateTime());
        }
        if (queryCarrierLogDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryCarrierLogDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryCarrierLogDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryCarrierLogDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted2(CarrierLogQueryDto queryCarrierLogDto, QueryWrapper<CarrierLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryCarrierLogDto.getCreator())) {
            queryWrapper.like("creator", queryCarrierLogDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqCreator())) {
            queryWrapper.eq("creator", queryCarrierLogDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getCreateName())) {
            queryWrapper.like("create_name", queryCarrierLogDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryCarrierLogDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getUpdater())) {
            queryWrapper.like("updater", queryCarrierLogDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryCarrierLogDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getUpdateName())) {
            queryWrapper.like("update_name", queryCarrierLogDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryCarrierLogDto.getEqUpdateName());
        }


        if (queryCarrierLogDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryCarrierLogDto.getUpdateTime());
        }


        if (queryCarrierLogDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryCarrierLogDto.getDelFlag());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getHangerBrandCode())) {
            queryWrapper.like("hanger_brand_code", queryCarrierLogDto.getHangerBrandCode());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqHangerBrandCode())) {
            queryWrapper.eq("hanger_brand_code", queryCarrierLogDto.getEqHangerBrandCode());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getHangerBrandName())) {
            queryWrapper.like("hanger_brand_name", queryCarrierLogDto.getHangerBrandName());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqHangerBrandName())) {
            queryWrapper.eq("hanger_brand_name", queryCarrierLogDto.getEqHangerBrandName());
        }
    }

    private void extracted1(CarrierLogQueryDto queryCarrierLogDto, QueryWrapper<CarrierLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqNextStationId())) {
            queryWrapper.eq("next_station_id", queryCarrierLogDto.getEqNextStationId());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getStyle())) {
            queryWrapper.like("style", queryCarrierLogDto.getStyle());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqStyle())) {
            queryWrapper.eq("style", queryCarrierLogDto.getEqStyle());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getArticleNo())) {
            queryWrapper.like("article_no", queryCarrierLogDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqArticleNo())) {
            queryWrapper.eq("article_no", queryCarrierLogDto.getEqArticleNo());
        }

        if (StrUtil.isNotBlank(queryCarrierLogDto.getSingleFlowId())) {
            queryWrapper.eq("single_flow_id", queryCarrierLogDto.getSingleFlowId());
        }

        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqProcessLibName())) {
            queryWrapper.eq("process_lib_name", queryCarrierLogDto.getEqProcessLibName());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getProcessLibName())) {
            queryWrapper.like("process_lib_name", queryCarrierLogDto.getProcessLibName());
        }

        if (StrUtil.isNotBlank(queryCarrierLogDto.getSortNum())) {
            queryWrapper.eq("sort_num", queryCarrierLogDto.getSortNum());
        }

        if (StrUtil.isNotBlank(queryCarrierLogDto.getUserId())) {
            queryWrapper.eq("user_id", queryCarrierLogDto.getUserId());
        }

        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqUserName())) {
            queryWrapper.eq("user_name", queryCarrierLogDto.getEqUserName());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getUserName())) {
            queryWrapper.like("user_name", queryCarrierLogDto.getUserName());
        }

        if (StrUtil.isNotBlank(queryCarrierLogDto.getRemarks())) {
            queryWrapper.like("remarks", queryCarrierLogDto.getRemarks());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqRemarks())) {
            queryWrapper.eq("remarks", queryCarrierLogDto.getEqRemarks());
        }
    }

    private void extracted(CarrierLogQueryDto queryCarrierLogDto, QueryWrapper<CarrierLog> queryWrapper) {
        if (StrUtil.isNotBlank(queryCarrierLogDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryCarrierLogDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryCarrierLogDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getCarrierId())) {
            queryWrapper.like("carrier_id", queryCarrierLogDto.getCarrierId());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqCarrierId())) {
            queryWrapper.eq("carrier_id", queryCarrierLogDto.getEqCarrierId());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getCarrierCode())) {
            queryWrapper.like("carrier_code", queryCarrierLogDto.getCarrierCode());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqCarrierCode())) {
            queryWrapper.eq("carrier_code", queryCarrierLogDto.getEqCarrierCode());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getCurrentLineId())) {
            queryWrapper.like("current_line_id", queryCarrierLogDto.getCurrentLineId());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqCurrentLineId())) {
            queryWrapper.eq("current_line_id", queryCarrierLogDto.getEqCurrentLineId());
        }


        if (queryCarrierLogDto.getStatus() != null) {
            queryWrapper.eq("status", queryCarrierLogDto.getStatus());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getCurrentStationId())) {
            queryWrapper.like("current_station_id", queryCarrierLogDto.getCurrentStationId());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqCurrentStationId())) {
            queryWrapper.eq("current_station_id", queryCarrierLogDto.getEqCurrentStationId());
        }


        if (StrUtil.isNotBlank(queryCarrierLogDto.getPrevStationId())) {
            queryWrapper.like("prev_station_id", queryCarrierLogDto.getPrevStationId());
        }
        if (StrUtil.isNotBlank(queryCarrierLogDto.getEqPrevStationId())) {
            queryWrapper.eq("prev_station_id", queryCarrierLogDto.getEqPrevStationId());
        }
    }
}
