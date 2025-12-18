package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PreProductionSample;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PreProductionSampleAddDto;
import com.cnatii.mom.common.product.dto.modify.PreProductionSampleModifyDto;
import com.cnatii.mom.common.product.dto.query.PreProductionSampleQueryDto;
import com.cnatii.mom.common.product.dto.view.PreProductionSampleViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前样技术 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
public interface PreProductionSampleBiz extends IService<PreProductionSample> {

    /**
     * 新增产前样技术信息
     *
     * @param addPreProductionSampleDto 新增产前样技术信息
     * @return 新增产前样技术信息
     */
    Boolean add(PreProductionSampleAddDto addPreProductionSampleDto);


    /**
     * 批量新增产前样技术信息
     *
     * @param addPreProductionSampleDtoList 批量新增产前样技术信息
     * @return 批量新增产前样技术信息
     */
    Boolean batchAdd(List<PreProductionSampleAddDto> addPreProductionSampleDtoList);


    /**
     * 更新产前样技术信息
     *
     * @param modifyPreProductionSampleDto 更新产前样技术信息
     * @return 更新产前样技术信息
     */
    Boolean update(PreProductionSampleModifyDto modifyPreProductionSampleDto);


    /**
     * 删除产前样技术信息
     *
     * @param id 产前样技术Id
     * @return 删除产前样技术信息
     */
    Boolean delete(String id);


    /**
     * 根据产前样技术ID查询产前样技术信息
     *
     * @param id 产前样技术ID
     * @return 根据产前样技术ID查询产前样技术信息
     */
    PreProductionSample queryById(String id);


    /**
     * 根据条件查询产前样技术 信息
     *
     * @param queryPreProductionSampleDto 查询产前样技术dto
     * @return 产前样技术 信息
     */
    PreProductionSample queryByModel(PreProductionSampleQueryDto queryPreProductionSampleDto);


    /**
     * 查询产前样技术列表（不分页）
     *
     * @param queryPreProductionSampleDto 查询产前样技术dto
     * @return 产前样技术列表
     */
    List<PreProductionSample> queryList(PreProductionSampleQueryDto queryPreProductionSampleDto);


    /**
     * 分页查询产前样技术列表
     *
     * @param queryPreProductionSampleDto 查询产前样技术dto
     * @return 产前样技术列表
     */
    PageInfo<PreProductionSampleViewDto> queryPreProductionSamplePage(PreProductionSampleQueryDto queryPreProductionSampleDto);

}
