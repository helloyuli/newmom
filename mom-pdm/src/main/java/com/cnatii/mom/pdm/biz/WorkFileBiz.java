package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.WorkFile;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkFileViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 生产文件库 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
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
         * 分页查询生产文件库列表
         *
         * @param queryWorkFileDto 查询生产文件库dto
         * @return 生产文件库列表
         */
        PageInfo<WorkFileViewDto> queryWorkFilePage(WorkFileQueryDto queryWorkFileDto);

        }
