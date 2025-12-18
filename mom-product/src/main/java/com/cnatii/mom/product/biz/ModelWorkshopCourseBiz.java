package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelWorkshopCourse;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopCourseAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopCourseModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-裁片流向状态表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
public interface ModelWorkshopCourseBiz extends IService<ModelWorkshopCourse> {

        /**
         * 新增款式-加工方案-裁片流向状态表信息
         *
         * @param addModelWorkshopCourseDto 新增款式-加工方案-裁片流向状态表信息
         * @return 新增款式-加工方案-裁片流向状态表信息
         */
        Boolean add(ModelWorkshopCourseAddDto addModelWorkshopCourseDto);


        /**
         * 批量新增款式-加工方案-裁片流向状态表信息
         *
         * @param addModelWorkshopCourseDtoList 批量新增款式-加工方案-裁片流向状态表信息
         * @return 批量新增款式-加工方案-裁片流向状态表信息
         */
        Boolean batchAdd(List<ModelWorkshopCourseAddDto> addModelWorkshopCourseDtoList);


        /**
         * 更新款式-加工方案-裁片流向状态表信息
         *
         * @param modifyModelWorkshopCourseDto 更新款式-加工方案-裁片流向状态表信息
         * @return 更新款式-加工方案-裁片流向状态表信息
         */
        Boolean update(ModelWorkshopCourseModifyDto modifyModelWorkshopCourseDto);


        /**
         * 删除款式-加工方案-裁片流向状态表信息
         *
         * @param id 款式-加工方案-裁片流向状态表Id
         * @return 删除款式-加工方案-裁片流向状态表信息
         */
        Boolean delete(String id);


        /**
         * 根据款式-加工方案-裁片流向状态表ID查询款式-加工方案-裁片流向状态表信息
         *
         * @param id 款式-加工方案-裁片流向状态表ID
         * @return 根据款式-加工方案-裁片流向状态表ID查询款式-加工方案-裁片流向状态表信息
         */
    ModelWorkshopCourse queryById(String id);


        /**
         * 根据条件查询款式-加工方案-裁片流向状态表 信息
         *
         * @param queryModelWorkshopCourseDto 查询款式-加工方案-裁片流向状态表dto
         * @return 款式-加工方案-裁片流向状态表 信息
         */
    ModelWorkshopCourse queryByModel(ModelWorkshopCourseQueryDto queryModelWorkshopCourseDto);


        /**
         * 查询款式-加工方案-裁片流向状态表列表（不分页）
         *
         * @param queryModelWorkshopCourseDto 查询款式-加工方案-裁片流向状态表dto
         * @return 款式-加工方案-裁片流向状态表列表
         */
        List<ModelWorkshopCourse> queryList(ModelWorkshopCourseQueryDto queryModelWorkshopCourseDto);


        /**
         * 分页查询款式-加工方案-裁片流向状态表列表
         *
         * @param queryModelWorkshopCourseDto 查询款式-加工方案-裁片流向状态表dto
         * @return 款式-加工方案-裁片流向状态表列表
         */
        PageInfo<ModelWorkshopCourseViewDto> queryModelWorkshopCoursePage(ModelWorkshopCourseQueryDto queryModelWorkshopCourseDto);

    /**
     * 删除批次
     *
     * @param modelWorkShopCoursesIdList 模型车间课程id列表
     * @author lifuhao
     * @date 2024/11/26 14:34:58
     */
    Boolean  deleteBatch(List<String> modelWorkShopCoursesIdList);
}
