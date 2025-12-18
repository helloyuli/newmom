package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.LineDept;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.LineDeptAddDto;
import com.cnatii.mom.common.hanger.dto.modify.LineDeptModifyDto;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂产线班组详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-08-08
 */
public interface LineDeptBiz extends IService<LineDept> {

    /**
     * 新增吊挂产线班组详情表信息
     *
     * @param addLineDeptDto 新增吊挂产线班组详情表信息
     * @return 新增吊挂产线班组详情表信息
     */
    Boolean add(LineDeptAddDto addLineDeptDto);


    /**
     * 批量新增吊挂产线班组详情表信息
     *
     * @param addLineDeptDtoList 批量新增吊挂产线班组详情表信息
     * @return 批量新增吊挂产线班组详情表信息
     */
    Boolean batchAdd(List<LineDeptAddDto> addLineDeptDtoList);


    /**
     * 更新吊挂产线班组详情表信息
     *
     * @param modifyLineDeptDto 更新吊挂产线班组详情表信息
     * @return 更新吊挂产线班组详情表信息
     */
    Boolean update(LineDeptModifyDto modifyLineDeptDto);


    /**
     * 删除吊挂产线班组详情表信息
     *
     * @param id 吊挂产线班组详情表Id
     * @return 删除吊挂产线班组详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂产线班组详情表ID查询吊挂产线班组详情表信息
     *
     * @param id 吊挂产线班组详情表ID
     * @return 根据吊挂产线班组详情表ID查询吊挂产线班组详情表信息
     */
    LineDept queryById(String id);


    /**
     * 根据条件查询吊挂产线班组详情表 信息
     *
     * @param queryLineDeptDto 查询吊挂产线班组详情表dto
     * @return 吊挂产线班组详情表 信息
     */
    LineDept queryByModel(LineDeptQueryDto queryLineDeptDto);


    /**
     * 查询吊挂产线班组详情表列表（不分页）
     *
     * @param queryLineDeptDto 查询吊挂产线班组详情表dto
     * @return 吊挂产线班组详情表列表
     */
    List<LineDept> queryList(LineDeptQueryDto queryLineDeptDto);


    /**
     * 分页查询吊挂产线班组详情表列表
     *
     * @param queryLineDeptDto 查询吊挂产线班组详情表dto
     * @return 吊挂产线班组详情表列表
     */
    PageInfo<LineDeptViewDto> queryLineDeptPage(LineDeptQueryDto queryLineDeptDto);

}
