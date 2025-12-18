package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.WorkFile;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.system.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.system.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.system.dto.view.WorkFileViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 公共文件库 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-07-04
 */
public interface WorkFileBiz extends IService<WorkFile> {

        /**
         * 新增公共文件库信息
         *
         * @param addWorkFileDto 新增公共文件库信息
         * @return 新增公共文件库信息
         */
        Boolean add(WorkFileAddDto addWorkFileDto);


        /**
         * 批量新增公共文件库信息
         *
         * @param addWorkFileDtoList 批量新增公共文件库信息
         * @return 批量新增公共文件库信息
         */
        Boolean batchAdd(List<WorkFileAddDto> addWorkFileDtoList);


        /**
         * 更新公共文件库信息
         *
         * @param modifyWorkFileDto 更新公共文件库信息
         * @return 更新公共文件库信息
         */
        Boolean update(WorkFileModifyDto modifyWorkFileDto);


        /**
         * 删除公共文件库信息
         *
         * @param id 公共文件库Id
         * @return 删除公共文件库信息
         */
        Boolean delete(String id);


        /**
         * 根据公共文件库ID查询公共文件库信息
         *
         * @param id 公共文件库ID
         * @return 根据公共文件库ID查询公共文件库信息
         */
    WorkFile queryById(String id);


        /**
         * 根据条件查询公共文件库 信息
         *
         * @param queryWorkFileDto 查询公共文件库dto
         * @return 公共文件库 信息
         */
    WorkFile queryByModel(WorkFileQueryDto queryWorkFileDto);


        /**
         * 查询公共文件库列表（不分页）
         *
         * @param queryWorkFileDto 查询公共文件库dto
         * @return 公共文件库列表
         */
        List<WorkFile> queryList(WorkFileQueryDto queryWorkFileDto);


        /**
         * 分页查询公共文件库列表
         *
         * @param queryWorkFileDto 查询公共文件库dto
         * @return 公共文件库列表
         */
        PageInfo<WorkFileViewDto> queryWorkFilePage(WorkFileQueryDto queryWorkFileDto);

        }
