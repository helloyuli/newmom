package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.PackingArea;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.PackingAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.PackingAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.PackingAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.PackingAreaViewDto;
import com.cnatii.mom.wms.vo.output.PackingAreaReportGetVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 成品仓装箱区表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
public interface PackingAreaBiz extends IService<PackingArea> {

    /**
     * 新增成品仓装箱区表信息
     *
     * @param addPackingAreaDto 新增成品仓装箱区表信息
     * @return 新增成品仓装箱区表信息
     */
    Boolean add(PackingAreaAddDto addPackingAreaDto);


    /**
     * 批量新增成品仓装箱区表信息
     *
     * @param addPackingAreaDtoList 批量新增成品仓装箱区表信息
     * @return 批量新增成品仓装箱区表信息
     */
    Boolean batchAdd(List<PackingAreaAddDto> addPackingAreaDtoList);


    /**
     * 更新成品仓装箱区表信息
     *
     * @param modifyPackingAreaDto 更新成品仓装箱区表信息
     * @return 更新成品仓装箱区表信息
     */
    Boolean update(PackingAreaModifyDto modifyPackingAreaDto);


    /**
     * 删除成品仓装箱区表信息
     *
     * @param id 成品仓装箱区表Id
     * @return 删除成品仓装箱区表信息
     */
    Boolean delete(String id);


    /**
     * 根据成品仓装箱区表ID查询成品仓装箱区表信息
     *
     * @param id 成品仓装箱区表ID
     * @return 根据成品仓装箱区表ID查询成品仓装箱区表信息
     */
    PackingArea queryById(String id);


    /**
     * 根据条件查询成品仓装箱区表 信息
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表dto
     * @return 成品仓装箱区表 信息
     */
    PackingArea queryByModel(PackingAreaQueryDto queryPackingAreaDto);


    /**
     * 查询成品仓装箱区表列表（不分页）
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表dto
     * @return 成品仓装箱区表列表
     */
    List<PackingArea> queryList(PackingAreaQueryDto queryPackingAreaDto);


    /**
     * 分页查询成品仓装箱区表列表
     *
     * @param queryPackingAreaDto 查询成品仓装箱区表dto
     * @return 成品仓装箱区表列表
     */
    PageInfo<PackingAreaViewDto> queryPackingAreaPage(PackingAreaQueryDto queryPackingAreaDto);

    /**
     *  查询报工查询-查询成品仓装箱区表列表
     *
     * @param queryDto 查询DTO
     * @return {@link List }<{@link PackingAreaViewDto }>
     */
    List<PackingArea> queryPackingAreaReportList(PackingAreaQueryDto queryDto);

    /**
     *  查询成品仓装箱区表入库列表
     *
     * @param queryDto 查询DTO
     * @return {@link List }<{@link PackingAreaViewDto }>
     */
    PageInfo<PackingAreaViewDto> queryFinishReportPage(PackingAreaQueryDto queryDto);
}
