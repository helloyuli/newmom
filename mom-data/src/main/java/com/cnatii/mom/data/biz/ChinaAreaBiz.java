package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.ChinaArea;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataChinaAreaAddDto;
import com.cnatii.mom.common.data.dto.modify.DataChinaAreaModifyDto;
import com.cnatii.mom.common.data.dto.query.DataChinaAreaQueryDto;
import com.cnatii.mom.common.data.dto.view.DataChinaAreaViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 中国城市四级信息表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-12
 */
public interface ChinaAreaBiz extends IService<ChinaArea> {

        /**
         * 新增中国城市四级信息表信息
         *
         * @param addChinaAreaDto 新增中国城市四级信息表信息
         * @return 新增中国城市四级信息表信息
         */
        Boolean add(DataChinaAreaAddDto addChinaAreaDto);


        /**
         * 批量新增中国城市四级信息表信息
         *
         * @param addChinaAreaDtoList 批量新增中国城市四级信息表信息
         * @return 批量新增中国城市四级信息表信息
         */
        Boolean batchAdd(List<DataChinaAreaAddDto> addChinaAreaDtoList);


        /**
         * 更新中国城市四级信息表信息
         *
         * @param modifyChinaAreaDto 更新中国城市四级信息表信息
         * @return 更新中国城市四级信息表信息
         */
        Boolean update(DataChinaAreaModifyDto modifyChinaAreaDto);


        /**
         * 删除中国城市四级信息表信息
         *
         * @param id 中国城市四级信息表Id
         * @return 删除中国城市四级信息表信息
         */
        Boolean delete(String id);


        /**
         * 根据中国城市四级信息表ID查询中国城市四级信息表信息
         *
         * @param id 中国城市四级信息表ID
         * @return 根据中国城市四级信息表ID查询中国城市四级信息表信息
         */
    ChinaArea queryById(String id);


        /**
         * 根据条件查询中国城市四级信息表 信息
         *
         * @param queryChinaAreaDto 查询中国城市四级信息表dto
         * @return 中国城市四级信息表 信息
         */
    ChinaArea queryByModel(DataChinaAreaQueryDto queryChinaAreaDto);


        /**
         * 查询中国城市四级信息表列表（不分页）
         *
         * @param queryChinaAreaDto 查询中国城市四级信息表dto
         * @return 中国城市四级信息表列表
         */
        List<ChinaArea> queryList(DataChinaAreaQueryDto queryChinaAreaDto);


        /**
         * 分页查询中国城市四级信息表列表
         *
         * @param queryChinaAreaDto 查询中国城市四级信息表dto
         * @return 中国城市四级信息表列表
         */
        PageInfo<DataChinaAreaViewDto> queryChinaAreaPage(DataChinaAreaQueryDto queryChinaAreaDto);

        }
