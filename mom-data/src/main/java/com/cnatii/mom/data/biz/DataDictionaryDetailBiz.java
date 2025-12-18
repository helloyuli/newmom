package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataDictionaryDetailAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryDetailModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 数据字典详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface DataDictionaryDetailBiz extends IService<DictionaryDetail> {

    /**
     * 新增数据字典详情表信息
     *
     * @param addDataDictionaryDetailDto 新增数据字典详情表信息
     * @return 新增数据字典详情表信息
     */
    Boolean add(DataDictionaryDetailAddDto addDataDictionaryDetailDto);


    /**
     * 批量新增数据字典详情表信息
     *
     * @param addDataDictionaryDetailDtoList 批量新增数据字典详情表信息
     * @return 批量新增数据字典详情表信息
     */
    Boolean batchAdd(List<DataDictionaryDetailAddDto> addDataDictionaryDetailDtoList);


    /**
     * 更新数据字典详情表信息
     *
     * @param modifyDataDictionaryDetailDto 更新数据字典详情表信息
     * @return 更新数据字典详情表信息
     */
    Boolean update(DataDictionaryDetailModifyDto modifyDataDictionaryDetailDto);


    /**
     * 删除数据字典详情表信息
     *
     * @param id 数据字典详情表Id
     * @return 删除数据字典详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据数据字典详情表ID查询数据字典详情表信息
     *
     * @param id 数据字典详情表ID
     * @return 根据数据字典详情表ID查询数据字典详情表信息
     */
    DictionaryDetail queryById(String id);


    /**
     * 根据条件查询数据字典详情表 信息
     *
     * @param queryDataDictionaryDetailDto 查询数据字典详情表dto
     * @return 数据字典详情表 信息
     */
    DictionaryDetail queryByModel(DataDictionaryDetailQueryDto queryDataDictionaryDetailDto);


    /**
     * 查询数据字典详情表列表（不分页）
     *
     * @param queryDataDictionaryDetailDto 查询数据字典详情表dto
     * @return 数据字典详情表列表
     */
    List<DictionaryDetail> queryList(DataDictionaryDetailQueryDto queryDataDictionaryDetailDto);


    /**
     * 分页查询数据字典详情表列表
     *
     * @param queryDataDictionaryDetailDto 查询数据字典详情表dto
     * @return 数据字典详情表列表
     */
    PageInfo<DataDictionaryDetailViewDto> queryDataDictionaryDetailPage(DataDictionaryDetailQueryDto queryDataDictionaryDetailDto);

}
