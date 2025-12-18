package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.QualityInspectionRework;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.QualityInspectionReworkAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityInspectionReworkModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityInspectionReworkQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityInspectionReworkViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 线外质检返工表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
public interface QualityInspectionReworkBiz extends IService<QualityInspectionRework> {

        /**
         * 新增线外质检返工表信息
         *
         * @param addQualityInspectionReworkDto 新增线外质检返工表信息
         * @return 新增线外质检返工表信息
         */
        Boolean add(QualityInspectionReworkAddDto addQualityInspectionReworkDto);


        /**
         * 批量新增线外质检返工表信息
         *
         * @param addQualityInspectionReworkDtoList 批量新增线外质检返工表信息
         * @return 批量新增线外质检返工表信息
         */
        Boolean batchAdd(List<QualityInspectionReworkAddDto> addQualityInspectionReworkDtoList);


        /**
         * 更新线外质检返工表信息
         *
         * @param modifyQualityInspectionReworkDto 更新线外质检返工表信息
         * @return 更新线外质检返工表信息
         */
        Boolean update(QualityInspectionReworkModifyDto modifyQualityInspectionReworkDto);


        /**
         * 删除线外质检返工表信息
         *
         * @param id 线外质检返工表Id
         * @return 删除线外质检返工表信息
         */
        Boolean delete(String id);


        /**
         * 根据线外质检返工表ID查询线外质检返工表信息
         *
         * @param id 线外质检返工表ID
         * @return 根据线外质检返工表ID查询线外质检返工表信息
         */
    QualityInspectionRework queryById(String id);


        /**
         * 根据条件查询线外质检返工表 信息
         *
         * @param queryQualityInspectionReworkDto 查询线外质检返工表dto
         * @return 线外质检返工表 信息
         */
    QualityInspectionRework queryByModel(QualityInspectionReworkQueryDto queryQualityInspectionReworkDto);


        /**
         * 查询线外质检返工表列表（不分页）
         *
         * @param queryQualityInspectionReworkDto 查询线外质检返工表dto
         * @return 线外质检返工表列表
         */
        List<QualityInspectionRework> queryList(QualityInspectionReworkQueryDto queryQualityInspectionReworkDto);


        /**
         * 分页查询线外质检返工表列表
         *
         * @param queryQualityInspectionReworkDto 查询线外质检返工表dto
         * @return 线外质检返工表列表
         */
        PageInfo<QualityInspectionReworkViewDto> queryQualityInspectionReworkPage(QualityInspectionReworkQueryDto queryQualityInspectionReworkDto);

        }
