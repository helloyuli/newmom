package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataSizeAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSizeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.data.entity.Size;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 尺码表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface SizeBiz extends IService<Size> {

    /**
     * 新增尺码表信息
     *
     * @param addSizeDto 新增尺码表信息
     * @return 新增尺码表信息
     */
    Boolean add(DataSizeAddDto addSizeDto);


    /**
     * 批量新增尺码表信息
     *
     * @param addSizeDtoList 批量新增尺码表信息
     * @return 批量新增尺码表信息
     */
    Boolean batchAdd(List<DataSizeAddDto> addSizeDtoList);


    /**
     * 更新尺码表信息
     *
     * @param modifySizeDto 更新尺码表信息
     * @return 更新尺码表信息
     */
    Boolean update(DataSizeModifyDto modifySizeDto);


    /**
     * 删除尺码表信息
     *
     * @param id 尺码表Id
     * @return 删除尺码表信息
     */
    Boolean delete(String id);


    /**
     * 根据尺码表ID查询尺码表信息
     *
     * @param id 尺码表ID
     * @return 根据尺码表ID查询尺码表信息
     */
    Size queryById(String id);


    /**
     * 根据条件查询尺码表 信息
     *
     * @param querySizeDto 查询尺码表dto
     * @return 尺码表 信息
     */
    Size queryByModel(DataSizeQueryDto querySizeDto);


    /**
     * 查询尺码表列表（不分页）
     *
     * @param querySizeDto 查询尺码表dto
     * @return 尺码表列表
     */
    List<Size> queryList(DataSizeQueryDto querySizeDto);


    /**
     * 分页查询尺码表列表
     *
     * @param querySizeDto 查询尺码表dto
     * @return 尺码表列表
     */
    PageInfo<DataSizeViewDto> querySizePage(DataSizeQueryDto querySizeDto);

}
