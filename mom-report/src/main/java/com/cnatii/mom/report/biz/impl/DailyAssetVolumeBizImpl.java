package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeAddDto;
import com.cnatii.mom.common.report.dto.modify.DailyAssetVolumeModifyDto;
import com.cnatii.mom.common.report.dto.query.DailyAssetVolumeQueryDto;
import com.cnatii.mom.common.report.dto.view.DailyAssetVolumeViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.DailyAssetVolumeBiz;
import com.cnatii.mom.report.dao.DailyAssetVolumeDao;
import com.cnatii.mom.report.entity.DailyAssetVolume;
import com.cnatii.mom.report.mapper.DailyAssetVolumeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 日件资产量报表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
@Service
public class DailyAssetVolumeBizImpl extends ServiceImpl<DailyAssetVolumeDao, DailyAssetVolume> implements DailyAssetVolumeBiz {

    private final DailyAssetVolumeDao dao;

    @Autowired(required = false)
    public DailyAssetVolumeBizImpl(DailyAssetVolumeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增日件资产量报表信息
     *
     * @param addDailyAssetVolumeDto 新增日件资产量报表信息
     * @return 新增日件资产量报表信息
     */
    @Override
    public Boolean add(DailyAssetVolumeAddDto addDailyAssetVolumeDto) {
        DailyAssetVolume info = DailyAssetVolumeMapper.INSTANCE.addDto2Entity(addDailyAssetVolumeDto);
        if (addDailyAssetVolumeDto.getIsAutoFillSpecial() != null && addDailyAssetVolumeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDailyAssetVolumeDto.getIsAutoFill() != null && addDailyAssetVolumeDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineCode(StringUtils.defaultString(info.getLineCode()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserPresentNum(StringUtils.defaultString(info.getUserPresentNum()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
        info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
        info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增日件资产量报表信息
     *
     * @param addDailyAssetVolumeDtoList 批量新增日件资产量报表信息
     * @return 批量新增日件资产量报表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DailyAssetVolumeAddDto> addDailyAssetVolumeDtoList) {
        List<DailyAssetVolume> infoList = DailyAssetVolumeMapper.INSTANCE.addDtoList2Entity(addDailyAssetVolumeDtoList);
        if (addDailyAssetVolumeDtoList.get(0).getIsAutoFill() != null && addDailyAssetVolumeDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addDailyAssetVolumeDtoList.get(0).getIsAutoFillSpecial() != null && addDailyAssetVolumeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (DailyAssetVolume info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserPresentNum(StringUtils.defaultString(info.getUserPresentNum()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setProcessLibCode(StringUtils.defaultString(info.getProcessLibCode()));
            info.setProcessLibName(StringUtils.defaultString(info.getProcessLibName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新日件资产量报表信息
     *
     * @param modifyDailyAssetVolumeDto 更新日件资产量报表信息
     * @return 更新日件资产量报表信息
     */
    @Override
    public Boolean update(DailyAssetVolumeModifyDto modifyDailyAssetVolumeDto) {
        DailyAssetVolume info = DailyAssetVolumeMapper.INSTANCE.modifyDto2Entity(modifyDailyAssetVolumeDto);
        if (modifyDailyAssetVolumeDto.getIsAutoFillSpecial() != null && modifyDailyAssetVolumeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDailyAssetVolumeDto.getIsAutoFill() != null && modifyDailyAssetVolumeDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DailyAssetVolume> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DailyAssetVolume::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除日件资产量报表信息
     *
     * @param id 日件资产量报表Id
     * @return 删除日件资产量报表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DailyAssetVolume> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DailyAssetVolume::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询日件资产量报表 信息
     *
     * @param queryDailyAssetVolumeDto 查询日件资产量报表dto
     * @return 日件资产量报表 信息
     */
    @Override
    public DailyAssetVolume queryByModel(DailyAssetVolumeQueryDto queryDailyAssetVolumeDto) {
        QueryWrapper<DailyAssetVolume> queryWrapper = buildQueryWrapper(queryDailyAssetVolumeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据日件资产量报表ID查询日件资产量报表信息
     *
     * @param id 日件资产量报表ID
     * @return 根据日件资产量报表ID查询日件资产量报表信息
     */
    @Override
    public DailyAssetVolume queryById(String id) {
        QueryWrapper<DailyAssetVolume> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DailyAssetVolume::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询日件资产量报表列表（不分页）
     *
     * @param queryDailyAssetVolumeDto 查询日件资产量报表dto
     * @return 日件资产量报表列表
     */
    @Override
    public List<DailyAssetVolume> queryList(DailyAssetVolumeQueryDto queryDailyAssetVolumeDto) {

        // 1、查询日件资产量报表列表信息
        return dao.selectList(buildQueryWrapper(queryDailyAssetVolumeDto));
    }


    /**
     * 分页查询日件资产量报表列表
     *
     * @param queryDailyAssetVolumeDto 查询日件资产量报表dto
     * @return 日件资产量报表列表
     */
    @Override
    public PageInfo<DailyAssetVolumeViewDto> queryDailyAssetVolumePage(DailyAssetVolumeQueryDto queryDailyAssetVolumeDto) {
        if (queryDailyAssetVolumeDto.getIndex() != null && queryDailyAssetVolumeDto.getSize() != null) {
            PageHelper.startPage(queryDailyAssetVolumeDto.getIndex(), queryDailyAssetVolumeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询日件资产量报表列表信息
        List<DailyAssetVolume> infoList = dao.selectList(buildQueryWrapper(queryDailyAssetVolumeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DailyAssetVolume> srcPageInfo = new PageInfo<>(infoList);

        return DailyAssetVolumeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     *  获取日件资产量报表
     *
     * @param queryDto 查询条件
     * @return {@link PageInfo }<{@link DailyAssetVolume }>
     */
    @Override
    public PageInfo<DailyAssetVolumeViewDto> topDailyAssetVolumeReport(DailyAssetVolumeQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        List<DailyAssetVolume> infoList = getDailyAssetVolumes(queryDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DailyAssetVolume> srcPageInfo = new PageInfo<>(infoList);
        return DailyAssetVolumeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     *  获取日件资产量报表
     *
     * @param queryDto 查询条件
     * @return {@link List }<{@link DailyAssetVolume }>
     */
    private List<DailyAssetVolume> getDailyAssetVolumes(DailyAssetVolumeQueryDto queryDto) {
        QueryWrapper<DailyAssetVolume> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(queryDto.getWorkNo())) {
            queryWrapper.eq("work_no", queryDto.getWorkNo());
        }
        if (StrUtil.isNotBlank(queryDto.getUserName())) {
            queryWrapper.eq("user_name", queryDto.getUserName());
        }
        if (StrUtil.isNotBlank(queryDto.getLineId())) {
            queryWrapper.eq("line_id", queryDto.getLineId());
        }
        if (queryDto.getStartDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getStartDayDate());
        }
        if (queryDto.getEndDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getEndDayDate());
        }

        List<String> goupByList = new ArrayList<>(List.of("work_no", "user_name", "line_id", "line_name"));
        List<String> selectList = new ArrayList<>(goupByList);
        selectList.add("sum(amount) as amount");
        queryWrapper.select(selectList);
        queryWrapper.groupBy(goupByList);
        return dao.selectList(queryWrapper);
    }


    /**
     *  获取日件资产量报表
     *
     * @param queryDto 查询条件
     * @return {@link List }<{@link DailyAssetVolume }>
     */
    @Override
    public List<DailyAssetVolume> topDailyAssetVolumeReportList(DailyAssetVolumeQueryDto queryDto) {
        return getDailyAssetVolumes(queryDto);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<DailyAssetVolume> buildQueryWrapper(DailyAssetVolumeQueryDto queryDto) {
        QueryWrapper<DailyAssetVolume> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto);
        if (queryDto.getMinDayDate() != null) {
            queryWrapper.ge("day_date", queryDto.getMinDayDate());
        }
        if (queryDto.getMaxDayDate() != null) {
            queryWrapper.le("day_date", queryDto.getMaxDayDate());
        }
        return queryWrapper;
    }

}
