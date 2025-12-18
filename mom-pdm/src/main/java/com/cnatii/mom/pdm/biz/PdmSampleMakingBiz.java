package com.cnatii.mom.pdm.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.PdmSampleMakingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.PdmSampleMakingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.PdmSampleMakingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.PdmSampleMakingViewDto;
import com.cnatii.mom.pdm.entity.PdmSampleMaking;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 样衣打样管理 服务类
 * </p>
 *
 * @author csy
 * @since 2024-06-07
 */
public interface PdmSampleMakingBiz extends IService<PdmSampleMaking> {

    /**
     * 新增样衣打样管理信息
     *
     * @param addPdmSampleMakingDto 新增样衣打样管理信息
     * @return 新增样衣打样管理信息
     */
    Boolean add(PdmSampleMakingAddDto addPdmSampleMakingDto);


    /**
     * 批量新增样衣打样管理信息
     *
     * @param addPdmSampleMakingDtoList 批量新增样衣打样管理信息
     * @return 批量新增样衣打样管理信息
     */
    Boolean batchAdd(List<PdmSampleMakingAddDto> addPdmSampleMakingDtoList);


    /**
     * 更新样衣打样管理信息
     *
     * @param modifyPdmSampleMakingDto 更新样衣打样管理信息
     * @return 更新样衣打样管理信息
     */
    Boolean update(PdmSampleMakingModifyDto modifyPdmSampleMakingDto);


    /**
     * 删除样衣打样管理信息
     *
     * @param id 样衣打样管理Id
     * @return 删除样衣打样管理信息
     */
    Boolean delete(String id);


    /**
     * 根据样衣打样管理ID查询样衣打样管理信息
     *
     * @param id 样衣打样管理ID
     * @return 根据样衣打样管理ID查询样衣打样管理信息
     */
    PdmSampleMaking queryById(String id);


    /**
     * 根据条件查询样衣打样管理 信息
     *
     * @param queryPdmSampleMakingDto 查询样衣打样管理dto
     * @return 样衣打样管理 信息
     */
    PdmSampleMaking queryByModel(PdmSampleMakingQueryDto queryPdmSampleMakingDto);


    /**
     * 查询样衣打样管理列表（不分页）
     *
     * @param queryPdmSampleMakingDto 查询样衣打样管理dto
     * @return 样衣打样管理列表
     */
    List<PdmSampleMaking> queryList(PdmSampleMakingQueryDto queryPdmSampleMakingDto);


    /**
     * 分页查询样衣打样管理列表
     *
     * @param queryPdmSampleMakingDto 查询样衣打样管理dto
     * @return 样衣打样管理列表
     */
    PageInfo<PdmSampleMakingViewDto> queryPdmSampleMakingPage(PdmSampleMakingQueryDto queryPdmSampleMakingDto);

}
