package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.product.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.product.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.dto.view.WorkFileViewDto;
import com.cnatii.mom.product.entity.WorkFile;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 生产文件库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface WorkFileBiz extends IService<WorkFile> {

    /**
     * 新增生产文件库信息
     *
     * @param addWorkFileDto 新增生产文件库信息
     * @return 新增生产文件库信息
     */
    Boolean add(WorkFileAddDto addWorkFileDto);


    /**
     * 批量新增生产文件库信息
     *
     * @param addWorkFileDtoList 批量新增生产文件库信息
     * @return 批量新增生产文件库信息
     */
    Boolean batchAdd(List<WorkFileAddDto> addWorkFileDtoList);


    /**
     * 更新生产文件库信息
     *
     * @param modifyWorkFileDto 更新生产文件库信息
     * @return 更新生产文件库信息
     */
    Boolean update(WorkFileModifyDto modifyWorkFileDto);


    /**
     * 删除生产文件库信息
     *
     * @param id 生产文件库Id
     * @return 删除生产文件库信息
     */
    Boolean delete(String id);


    /**
     * 根据生产文件库ID查询生产文件库信息
     *
     * @param id 生产文件库ID
     * @return 根据生产文件库ID查询生产文件库信息
     */
    WorkFile queryById(String id);


    /**
     * 根据条件查询生产文件库 信息
     *
     * @param queryWorkFileDto 查询生产文件库dto
     * @return 生产文件库 信息
     */
    WorkFile queryByModel(WorkFileQueryDto queryWorkFileDto);


    /**
     * 查询生产文件库列表（不分页）
     *
     * @param queryWorkFileDto 查询生产文件库dto
     * @return 生产文件库列表
     */
    List<WorkFile> queryList(WorkFileQueryDto queryWorkFileDto);

    /**
     * 通过款式工序分析主键查询对应的列表
     *
     * @param analysisId 分析id
     * @return {@link List}<{@link WorkFile}>
     */
    List<WorkFile> queryListByAnalysisId(String analysisId);


    /**
     * 分页查询生产文件库列表
     *
     * @param queryWorkFileDto 查询生产文件库dto
     * @return 生产文件库列表
     */
    PageInfo<WorkFileViewDto> queryWorkFilePage(WorkFileQueryDto queryWorkFileDto);

}
