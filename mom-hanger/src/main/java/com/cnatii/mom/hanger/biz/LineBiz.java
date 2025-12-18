package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.HangerLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.hanger.entity.Line;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂产线管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
public interface LineBiz extends IService<Line> {

    /**
     * 新增吊挂产线管理信息
     *
     * @param addLineDto 新增吊挂产线管理信息
     * @return 新增吊挂产线管理信息
     */
    Boolean add(HangerLineAddDto addLineDto);


    /**
     * 批量新增吊挂产线管理信息
     *
     * @param addLineDtoList 批量新增吊挂产线管理信息
     * @return 批量新增吊挂产线管理信息
     */
    Boolean batchAdd(List<HangerLineAddDto> addLineDtoList);


    /**
     * 更新吊挂产线管理信息
     *
     * @param modifyLineDto 更新吊挂产线管理信息
     * @return 更新吊挂产线管理信息
     */
    Boolean update(HangerLineModifyDto modifyLineDto);


    /**
     * 删除吊挂产线管理信息
     *
     * @param id 吊挂产线管理Id
     * @return 删除吊挂产线管理信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂产线管理ID查询吊挂产线管理信息
     *
     * @param id 吊挂产线管理ID
     * @return 根据吊挂产线管理ID查询吊挂产线管理信息
     */
    Line queryById(String id);


    /**
     * 根据条件查询吊挂产线管理 信息
     *
     * @param queryLineDto 查询吊挂产线管理dto
     * @return 吊挂产线管理 信息
     */
    Line queryByModel(HangerLineQueryDto queryLineDto);


    /**
     * 查询吊挂产线管理列表（不分页）
     *
     * @param queryLineDto 查询吊挂产线管理dto
     * @return 吊挂产线管理列表
     */
    List<Line> queryList(HangerLineQueryDto queryLineDto);


    /**
     * 分页查询吊挂产线管理列表
     *
     * @param queryLineDto 查询吊挂产线管理dto
     * @return 吊挂产线管理列表
     */
    PageInfo<HangerLineViewDto> queryLinePage(HangerLineQueryDto queryLineDto);

}
