package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataDictionaryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import com.cnatii.mom.data.entity.Dictionary;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 数据字典表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface DataDictionaryBiz extends IService<Dictionary> {

    /**
     * 新增数据字典表信息
     *
     * @param addDataDictionaryDto 新增数据字典表信息
     * @return 新增数据字典表信息
     */
    Boolean add(DataDictionaryAddDto addDataDictionaryDto);


    /**
     * 批量新增数据字典表信息
     *
     * @param addDataDictionaryDtoList 批量新增数据字典表信息
     * @return 批量新增数据字典表信息
     */
    Boolean batchAdd(List<DataDictionaryAddDto> addDataDictionaryDtoList);


    /**
     * 更新数据字典表信息
     *
     * @param modifyDataDictionaryDto 更新数据字典表信息
     * @return 更新数据字典表信息
     */
    Boolean update(DataDictionaryModifyDto modifyDataDictionaryDto);


    /**
     * 删除数据字典表信息
     *
     * @param id 数据字典表Id
     * @return 删除数据字典表信息
     */
    Boolean delete(String id);


    /**
     * 根据数据字典表ID查询数据字典表信息
     *
     * @param id 数据字典表ID
     * @return 根据数据字典表ID查询数据字典表信息
     */
    Dictionary queryById(String id);


    /**
     * 根据条件查询数据字典表 信息
     *
     * @param queryDataDictionaryDto 查询数据字典表dto
     * @return 数据字典表 信息
     */
    Dictionary queryByModel(DataDictionaryQueryDto queryDataDictionaryDto);


    /**
     * 查询数据字典表列表（不分页）
     *
     * @param queryDataDictionaryDto 查询数据字典表dto
     * @return 数据字典表列表
     */
    List<Dictionary> queryList(DataDictionaryQueryDto queryDataDictionaryDto);


    /**
     * 分页查询数据字典表列表
     *
     * @param queryDataDictionaryDto 查询数据字典表dto
     * @return 数据字典表列表
     */
    PageInfo<DataDictionaryViewDto> queryDataDictionaryPage(DataDictionaryQueryDto queryDataDictionaryDto);

}
