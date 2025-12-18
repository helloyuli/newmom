package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.SizeRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.SizeRecordAddDto;
import com.cnatii.mom.common.hanger.dto.modify.SizeRecordModifyDto;
import com.cnatii.mom.common.hanger.dto.query.SizeRecordQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SizeRecordViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 线外质检尺码记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
public interface SizeRecordBiz extends IService<SizeRecord> {

        /**
         * 新增线外质检尺码记录表信息
         *
         * @param addSizeRecordDto 新增线外质检尺码记录表信息
         * @return 新增线外质检尺码记录表信息
         */
        Boolean add(SizeRecordAddDto addSizeRecordDto);


        /**
         * 批量新增线外质检尺码记录表信息
         *
         * @param addSizeRecordDtoList 批量新增线外质检尺码记录表信息
         * @return 批量新增线外质检尺码记录表信息
         */
        Boolean batchAdd(List<SizeRecordAddDto> addSizeRecordDtoList);


        /**
         * 更新线外质检尺码记录表信息
         *
         * @param modifySizeRecordDto 更新线外质检尺码记录表信息
         * @return 更新线外质检尺码记录表信息
         */
        Boolean update(SizeRecordModifyDto modifySizeRecordDto);


        /**
         * 删除线外质检尺码记录表信息
         *
         * @param id 线外质检尺码记录表Id
         * @return 删除线外质检尺码记录表信息
         */
        Boolean delete(String id);


        /**
         * 根据线外质检尺码记录表ID查询线外质检尺码记录表信息
         *
         * @param id 线外质检尺码记录表ID
         * @return 根据线外质检尺码记录表ID查询线外质检尺码记录表信息
         */
    SizeRecord queryById(String id);


        /**
         * 根据条件查询线外质检尺码记录表 信息
         *
         * @param querySizeRecordDto 查询线外质检尺码记录表dto
         * @return 线外质检尺码记录表 信息
         */
    SizeRecord queryByModel(SizeRecordQueryDto querySizeRecordDto);


        /**
         * 查询线外质检尺码记录表列表（不分页）
         *
         * @param querySizeRecordDto 查询线外质检尺码记录表dto
         * @return 线外质检尺码记录表列表
         */
        List<SizeRecord> queryList(SizeRecordQueryDto querySizeRecordDto);


        /**
         * 分页查询线外质检尺码记录表列表
         *
         * @param querySizeRecordDto 查询线外质检尺码记录表dto
         * @return 线外质检尺码记录表列表
         */
        PageInfo<SizeRecordViewDto> querySizeRecordPage(SizeRecordQueryDto querySizeRecordDto);

        }
