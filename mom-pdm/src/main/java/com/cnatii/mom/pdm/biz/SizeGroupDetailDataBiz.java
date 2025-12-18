package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SizeGroupDetailData;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailDataAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupDetailDataModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailDataQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupDetailDataViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式尺寸库尺寸详情数据表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SizeGroupDetailDataBiz extends IService<SizeGroupDetailData> {

    /**
     * 新增款式尺寸库尺寸详情数据表信息
     *
     * @param addSizeGroupDetailDataDto 新增款式尺寸库尺寸详情数据表信息
     * @return 新增款式尺寸库尺寸详情数据表信息
     */
    Boolean add(SizeGroupDetailDataAddDto addSizeGroupDetailDataDto);


    /**
     * 批量新增款式尺寸库尺寸详情数据表信息
     *
     * @param addSizeGroupDetailDataDtoList 批量新增款式尺寸库尺寸详情数据表信息
     * @return 批量新增款式尺寸库尺寸详情数据表信息
     */
    Boolean batchAdd(List<SizeGroupDetailDataAddDto> addSizeGroupDetailDataDtoList);


    /**
     * 更新款式尺寸库尺寸详情数据表信息
     *
     * @param modifySizeGroupDetailDataDto 更新款式尺寸库尺寸详情数据表信息
     * @return 更新款式尺寸库尺寸详情数据表信息
     */
    Boolean update(SizeGroupDetailDataModifyDto modifySizeGroupDetailDataDto);


    /**
     * 删除款式尺寸库尺寸详情数据表信息
     *
     * @param id 款式尺寸库尺寸详情数据表Id
     * @return 删除款式尺寸库尺寸详情数据表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式尺寸库尺寸详情数据表ID查询款式尺寸库尺寸详情数据表信息
     *
     * @param id 款式尺寸库尺寸详情数据表ID
     * @return 根据款式尺寸库尺寸详情数据表ID查询款式尺寸库尺寸详情数据表信息
     */
    SizeGroupDetailData queryById(String id);


    /**
     * 根据条件查询款式尺寸库尺寸详情数据表 信息
     *
     * @param querySizeGroupDetailDataDto 查询款式尺寸库尺寸详情数据表dto
     * @return 款式尺寸库尺寸详情数据表 信息
     */
    SizeGroupDetailData queryByModel(SizeGroupDetailDataQueryDto querySizeGroupDetailDataDto);


    /**
     * 查询款式尺寸库尺寸详情数据表列表（不分页）
     *
     * @param querySizeGroupDetailDataDto 查询款式尺寸库尺寸详情数据表dto
     * @return 款式尺寸库尺寸详情数据表列表
     */
    List<SizeGroupDetailData> queryList(SizeGroupDetailDataQueryDto querySizeGroupDetailDataDto);


    /**
     * 分页查询款式尺寸库尺寸详情数据表列表
     *
     * @param querySizeGroupDetailDataDto 查询款式尺寸库尺寸详情数据表dto
     * @return 款式尺寸库尺寸详情数据表列表
     */
    PageInfo<SizeGroupDetailDataViewDto> querySizeGroupDetailDataPage(SizeGroupDetailDataQueryDto querySizeGroupDetailDataDto);

}
