package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.YieldHourAddDto;
import com.cnatii.mom.common.hanger.dto.modify.YieldHourModifyDto;
import com.cnatii.mom.common.hanger.dto.query.YieldHourQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldHourViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.YieldHourBiz;
import com.cnatii.mom.hanger.dao.YieldHourDao;
import com.cnatii.mom.hanger.entity.YieldHour;
import com.cnatii.mom.hanger.mapper.YieldHourMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 时段产量汇总表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-11-12
 */
@Service
public class YieldHourBizImpl extends ServiceImpl<YieldHourDao, YieldHour> implements YieldHourBiz {

    private final YieldHourDao dao;

    @Autowired(required = false)
    public YieldHourBizImpl(YieldHourDao dao) {
        this.dao = dao;
    }


    /**
     * 新增时段产量汇总表信息
     *
     * @param addYieldHourDto 新增时段产量汇总表信息
     * @return 新增时段产量汇总表信息
     */
    @Override
    public Boolean add(YieldHourAddDto addYieldHourDto) {
        YieldHour info = YieldHourMapper.INSTANCE.addDto2Entity(addYieldHourDto);
        if (addYieldHourDto.getIsAutoFillSpecial() != null && addYieldHourDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addYieldHourDto.getIsAutoFill() != null && addYieldHourDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserPresentNum(StringUtils.defaultString(info.getUserPresentNum()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineCode(StringUtils.defaultString(info.getLineCode()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setStationName(StringUtils.defaultString(info.getStationName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
        info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
        info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));
        info.setRankLineId(StringUtils.defaultString(info.getRankLineId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增时段产量汇总表信息
     *
     * @param addYieldHourDtoList 批量新增时段产量汇总表信息
     * @return 批量新增时段产量汇总表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<YieldHourAddDto> addYieldHourDtoList) {
        List<YieldHour> infoList = YieldHourMapper.INSTANCE.addDtoList2Entity(addYieldHourDtoList);
        if (addYieldHourDtoList.get(0).getIsAutoFill() != null && addYieldHourDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addYieldHourDtoList.get(0).getIsAutoFillSpecial() != null && addYieldHourDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (YieldHour info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserPresentNum(StringUtils.defaultString(info.getUserPresentNum()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setStationName(StringUtils.defaultString(info.getStationName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
            info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setRankLineId(StringUtils.defaultString(info.getRankLineId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新时段产量汇总表信息
     *
     * @param modifyYieldHourDto 更新时段产量汇总表信息
     * @return 更新时段产量汇总表信息
     */
    @Override
    public Boolean update(YieldHourModifyDto modifyYieldHourDto) {
        YieldHour info = YieldHourMapper.INSTANCE.modifyDto2Entity(modifyYieldHourDto);
        if (modifyYieldHourDto.getIsAutoFillSpecial() != null && modifyYieldHourDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyYieldHourDto.getIsAutoFill() != null && modifyYieldHourDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<YieldHour> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(YieldHour::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除时段产量汇总表信息
     *
     * @param id 时段产量汇总表Id
     * @return 删除时段产量汇总表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<YieldHour> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YieldHour::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询时段产量汇总表 信息
     *
     * @param queryYieldHourDto 查询时段产量汇总表dto
     * @return 时段产量汇总表 信息
     */
    @Override
    public YieldHour queryByModel(YieldHourQueryDto queryYieldHourDto) {
        QueryWrapper<YieldHour> queryWrapper = buildQueryWrapper(queryYieldHourDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据时段产量汇总表ID查询时段产量汇总表信息
     *
     * @param id 时段产量汇总表ID
     * @return 根据时段产量汇总表ID查询时段产量汇总表信息
     */
    @Override
    public YieldHour queryById(String id) {
        QueryWrapper<YieldHour> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YieldHour::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询时段产量汇总表列表（不分页）
     *
     * @param queryYieldHourDto 查询时段产量汇总表dto
     * @return 时段产量汇总表列表
     */
    @Override
    public List<YieldHour> queryList(YieldHourQueryDto queryYieldHourDto) {

        // 1、查询时段产量汇总表列表信息
        return dao.selectList(buildQueryWrapper(queryYieldHourDto));
    }


    /**
     * 分页查询时段产量汇总表列表
     *
     * @param queryYieldHourDto 查询时段产量汇总表dto
     * @return 时段产量汇总表列表
     */
    @Override
    public PageInfo<YieldHourViewDto> queryYieldHourPage(YieldHourQueryDto queryYieldHourDto) {
        if (queryYieldHourDto.getIndex() != null && queryYieldHourDto.getSize() != null) {
            PageHelper.startPage(queryYieldHourDto.getIndex(), queryYieldHourDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询时段产量汇总表列表信息
        List<YieldHour> infoList = dao.selectList(buildQueryWrapper(queryYieldHourDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YieldHour> srcPageInfo = new PageInfo<>(infoList);

        return YieldHourMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 通过主键更新小时产量
     *
     * @param id 身份证件
     */
    @Override
    public void updateHourNumById(String id) {
        UpdateWrapper<YieldHour> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", id);
        wrapper.setSql("hour_num = hour_num + 1, update_time = now()");
        dao.update(null, wrapper);
    }


    /**
     * 组装查询时段产量汇总表条件信息
     *
     * @param queryYieldHourDto 查询时段产量汇总表dto
     * @return 查询时段产量汇总表条件
     */
    private QueryWrapper<YieldHour> buildQueryWrapper(YieldHourQueryDto queryYieldHourDto) {
        QueryWrapper<YieldHour> queryWrapper = new QueryWrapper<>();

        extracted(queryYieldHourDto, queryWrapper);

        if (StrUtil.isNotBlank(queryYieldHourDto.getArticleNo())) {
            queryWrapper.eq("article_no", queryYieldHourDto.getArticleNo());
        }

        extracted1(queryYieldHourDto, queryWrapper);

        extracted2(queryYieldHourDto, queryWrapper);

        if (StrUtil.isBlank(queryYieldHourDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryYieldHourDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted2(YieldHourQueryDto queryYieldHourDto, QueryWrapper<YieldHour> queryWrapper) {
        if (StrUtil.isNotBlank(queryYieldHourDto.getCreateName())) {
            queryWrapper.eq("create_name", queryYieldHourDto.getCreateName());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getUpdater())) {
            queryWrapper.eq("updater", queryYieldHourDto.getUpdater());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getUpdateName())) {
            queryWrapper.eq("update_name", queryYieldHourDto.getUpdateName());
        }


        if (queryYieldHourDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryYieldHourDto.getUpdateTime());
        }


        if (queryYieldHourDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryYieldHourDto.getDelFlag());
        }

        // 创建时间条件
        if (queryYieldHourDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryYieldHourDto.getStartCreateTime());
        }
        if (queryYieldHourDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryYieldHourDto.getEndCreateTime());
        }
    }

    private void extracted1(YieldHourQueryDto queryYieldHourDto, QueryWrapper<YieldHour> queryWrapper) {
        if (StrUtil.isNotBlank(queryYieldHourDto.getColor())) {
            queryWrapper.eq("color", queryYieldHourDto.getColor());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getMeasures())) {
            queryWrapper.eq("measures", queryYieldHourDto.getMeasures());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getModelPartId())) {
            queryWrapper.eq("model_part_id", queryYieldHourDto.getModelPartId());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getModelPartCode())) {
            queryWrapper.eq("model_part_code", queryYieldHourDto.getModelPartCode());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getModelPartName())) {
            queryWrapper.eq("model_part_name", queryYieldHourDto.getModelPartName());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getProcessLibId())) {
            queryWrapper.eq("process_lib_id", queryYieldHourDto.getProcessLibId());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getProcessLibCode())) {
            queryWrapper.eq("process_lib_code", queryYieldHourDto.getProcessLibCode());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getProcessLibName())) {
            queryWrapper.eq("process_lib_name", queryYieldHourDto.getProcessLibName());
        }


        if (queryYieldHourDto.getHourNum() != null) {
            queryWrapper.eq("hour_num", queryYieldHourDto.getHourNum());
        }


        if (queryYieldHourDto.getDayDate() != null) {
            queryWrapper.eq("day_date", queryYieldHourDto.getDayDate());
        }


        if (queryYieldHourDto.getDayTime() != null) {
            queryWrapper.eq("day_time", queryYieldHourDto.getDayTime());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getRankId())) {
            queryWrapper.eq("rank_id", queryYieldHourDto.getRankId());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getRankLineId())) {
            queryWrapper.eq("rank_line_id", queryYieldHourDto.getRankLineId());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getCreator())) {
            queryWrapper.eq("creator", queryYieldHourDto.getCreator());
        }
    }

    private void extracted(YieldHourQueryDto queryYieldHourDto, QueryWrapper<YieldHour> queryWrapper) {
        if (CollUtil.isNotEmpty(queryYieldHourDto.getIdList())) {
            queryWrapper.in("id", queryYieldHourDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryYieldHourDto.getTenantId());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getUserId())) {
            queryWrapper.eq("user_id", queryYieldHourDto.getUserId());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getUserPresentNum())) {
            queryWrapper.eq("user_present_num", queryYieldHourDto.getUserPresentNum());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getWorkNo())) {
            queryWrapper.eq("work_no", queryYieldHourDto.getWorkNo());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getUserName())) {
            queryWrapper.eq("user_name", queryYieldHourDto.getUserName());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getLineId())) {
            queryWrapper.eq("line_id", queryYieldHourDto.getLineId());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getLineCode())) {
            queryWrapper.eq("line_code", queryYieldHourDto.getLineCode());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getLineName())) {
            queryWrapper.eq("line_name", queryYieldHourDto.getLineName());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getStationId())) {
            queryWrapper.eq("station_id", queryYieldHourDto.getStationId());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getStationCode())) {
            queryWrapper.eq("station_code", queryYieldHourDto.getStationCode());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getStationName())) {
            queryWrapper.eq("station_name", queryYieldHourDto.getStationName());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getModelId())) {
            queryWrapper.eq("model_id", queryYieldHourDto.getModelId());
        }


        if (StrUtil.isNotBlank(queryYieldHourDto.getModelCode())) {
            queryWrapper.eq("model_code", queryYieldHourDto.getModelCode());
        }
    }
}
