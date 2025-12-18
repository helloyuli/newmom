package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataProductFileAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProductFileModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProductFileQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProductFileViewDto;
import com.cnatii.mom.data.entity.ProductFile;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 文件库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
public interface ProductFileBiz extends IService<ProductFile> {

    /**
     * 新增文件库信息
     *
     * @param addProductFileDto 新增文件库信息
     * @return 新增文件库信息
     */
    Boolean add(DataProductFileAddDto addProductFileDto);


    /**
     * 批量新增文件库信息
     *
     * @param addProductFileDtoList 批量新增文件库信息
     * @return 批量新增文件库信息
     */
    Boolean batchAdd(List<DataProductFileAddDto> addProductFileDtoList);


    /**
     * 更新文件库信息
     *
     * @param modifyProductFileDto 更新文件库信息
     * @return 更新文件库信息
     */
    Boolean update(DataProductFileModifyDto modifyProductFileDto);


    /**
     * 删除文件库信息
     *
     * @param id 文件库Id
     * @return 删除文件库信息
     */
    Boolean delete(String id);


    /**
     * 根据文件库ID查询文件库信息
     *
     * @param id 文件库ID
     * @return 根据文件库ID查询文件库信息
     */
    ProductFile queryById(String id);


    /**
     * 根据条件查询文件库 信息
     *
     * @param queryProductFileDto 查询文件库dto
     * @return 文件库 信息
     */
    ProductFile queryByModel(DataProductFileQueryDto queryProductFileDto);


    /**
     * 查询文件库列表（不分页）
     *
     * @param queryProductFileDto 查询文件库dto
     * @return 文件库列表
     */
    List<ProductFile> queryList(DataProductFileQueryDto queryProductFileDto);


    /**
     * 分页查询文件库列表
     *
     * @param queryProductFileDto 查询文件库dto
     * @return 文件库列表
     */
    PageInfo<DataProductFileViewDto> queryProductFilePage(DataProductFileQueryDto queryProductFileDto);

}
