package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.RelaxCloth;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.RelaxClothAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothModifyDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS松布管理 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
public interface RelaxClothBiz extends IService<RelaxCloth> {

    /**
     * 新增WMS松布管理信息
     *
     * @param addRelaxClothDto 新增WMS松布管理信息
     * @return 新增WMS松布管理信息
     */
    Boolean add(RelaxClothAddDto addRelaxClothDto);


    /**
     * 批量新增WMS松布管理信息
     *
     * @param addRelaxClothDtoList 批量新增WMS松布管理信息
     * @return 批量新增WMS松布管理信息
     */
    Boolean batchAdd(List<RelaxClothAddDto> addRelaxClothDtoList);


    /**
     * 更新WMS松布管理信息
     *
     * @param modifyRelaxClothDto 更新WMS松布管理信息
     * @return 更新WMS松布管理信息
     */
    Boolean update(RelaxClothModifyDto modifyRelaxClothDto);


    /**
     * 删除WMS松布管理信息
     *
     * @param id WMS松布管理Id
     * @return 删除WMS松布管理信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS松布管理ID查询WMS松布管理信息
     *
     * @param id WMS松布管理ID
     * @return 根据WMS松布管理ID查询WMS松布管理信息
     */
    RelaxCloth queryById(String id);


    /**
     * 根据条件查询WMS松布管理 信息
     *
     * @param queryRelaxClothDto 查询WMS松布管理dto
     * @return WMS松布管理 信息
     */
    RelaxCloth queryByModel(RelaxClothQueryDto queryRelaxClothDto);


    /**
     * 查询WMS松布管理列表（不分页）
     *
     * @param queryRelaxClothDto 查询WMS松布管理dto
     * @return WMS松布管理列表
     */
    List<RelaxCloth> queryList(RelaxClothQueryDto queryRelaxClothDto);


    /**
     * 分页查询WMS松布管理列表
     *
     * @param queryRelaxClothDto 查询WMS松布管理dto
     * @return WMS松布管理列表
     */
    PageInfo<RelaxClothViewDto> queryRelaxClothPage(RelaxClothQueryDto queryRelaxClothDto);

}
