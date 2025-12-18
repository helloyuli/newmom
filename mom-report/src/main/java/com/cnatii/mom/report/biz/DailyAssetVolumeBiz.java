package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.DailyAssetVolume;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeAddDto;
import com.cnatii.mom.common.report.dto.modify.DailyAssetVolumeModifyDto;
import com.cnatii.mom.common.report.dto.query.DailyAssetVolumeQueryDto;
import com.cnatii.mom.common.report.dto.view.DailyAssetVolumeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 日件资产量报表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
public interface DailyAssetVolumeBiz extends IService<DailyAssetVolume> {

    /**
     * 新增日件资产量报表信息
     *
     * @param addDailyAssetVolumeDto 新增日件资产量报表信息
     * @return 新增日件资产量报表信息
     */
    Boolean add(DailyAssetVolumeAddDto addDailyAssetVolumeDto);


    /**
     * 批量新增日件资产量报表信息
     *
     * @param addDailyAssetVolumeDtoList 批量新增日件资产量报表信息
     * @return 批量新增日件资产量报表信息
     */
    Boolean batchAdd(List<DailyAssetVolumeAddDto> addDailyAssetVolumeDtoList);


    /**
     * 更新日件资产量报表信息
     *
     * @param modifyDailyAssetVolumeDto 更新日件资产量报表信息
     * @return 更新日件资产量报表信息
     */
    Boolean update(DailyAssetVolumeModifyDto modifyDailyAssetVolumeDto);


    /**
     * 删除日件资产量报表信息
     *
     * @param id 日件资产量报表Id
     * @return 删除日件资产量报表信息
     */
    Boolean delete(String id);


    /**
     * 根据日件资产量报表ID查询日件资产量报表信息
     *
     * @param id 日件资产量报表ID
     * @return 根据日件资产量报表ID查询日件资产量报表信息
     */
    DailyAssetVolume queryById(String id);


    /**
     * 根据条件查询日件资产量报表 信息
     *
     * @param queryDailyAssetVolumeDto 查询日件资产量报表dto
     * @return 日件资产量报表 信息
     */
    DailyAssetVolume queryByModel(DailyAssetVolumeQueryDto queryDailyAssetVolumeDto);


    /**
     * 查询日件资产量报表列表（不分页）
     *
     * @param queryDailyAssetVolumeDto 查询日件资产量报表dto
     * @return 日件资产量报表列表
     */
    List<DailyAssetVolume> queryList(DailyAssetVolumeQueryDto queryDailyAssetVolumeDto);


    /**
     * 分页查询日件资产量报表列表
     *
     * @param queryDailyAssetVolumeDto 查询日件资产量报表dto
     * @return 日件资产量报表列表
     */
    PageInfo<DailyAssetVolumeViewDto> queryDailyAssetVolumePage(DailyAssetVolumeQueryDto queryDailyAssetVolumeDto);

    /**
     *  获取日间资产量报表(统计分组)
     *
     * @param queryDto 查询日间资产量报表dto
     * @return {@link PageInfo }<{@link DailyAssetVolume }>
     */
    PageInfo<DailyAssetVolumeViewDto> topDailyAssetVolumeReport(DailyAssetVolumeQueryDto queryDto);


    /**
     *  获取日间资产量报表(统计分组不分页)
     *
     * @param queryDto 查询日间资产量报表dto
     * @return {@link PageInfo }<{@link DailyAssetVolume }>
     */
    List<DailyAssetVolume> topDailyAssetVolumeReportList(DailyAssetVolumeQueryDto queryDto);
}
