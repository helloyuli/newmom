package com.cnatii.mom.pdm.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingLocalAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLocalViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingLocal;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 样衣库位表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SampleClothingLocalBiz extends IService<SampleClothingLocal> {

    /**
     * 新增样衣库位表信息
     *
     * @param addSampleClothingLocalDto 新增样衣库位表信息
     * @return 新增样衣库位表信息
     */
    Boolean add(SampleClothingLocalAddDto addSampleClothingLocalDto);


    /**
     * 批量新增样衣库位表信息
     *
     * @param addSampleClothingLocalDtoList 批量新增样衣库位表信息
     * @return 批量新增样衣库位表信息
     */
    Boolean batchAdd(List<SampleClothingLocalAddDto> addSampleClothingLocalDtoList);

    /**
     * 批量修改样衣入库数据
     *
     * @param modifyDtoList
     * @return
     */
    Boolean batchUpdate(List<SampleClothingLocalModifyDto> modifyDtoList);

    /**
     * 批量修改样衣入库数据
     *
     * @param sampleClothingLocalList
     * @return
     */
    Boolean batchUpdateByDo(List<SampleClothingLocal> sampleClothingLocalList);


    /**
     * 更新样衣库位表信息
     *
     * @param modifySampleClothingLocalDto 更新样衣库位表信息
     * @return 更新样衣库位表信息
     */
    Boolean update(SampleClothingLocalModifyDto modifySampleClothingLocalDto);


    /**
     * 删除样衣库位表信息
     *
     * @param id 样衣库位表Id
     * @return 删除样衣库位表信息
     */
    Boolean delete(String id);


    /**
     * 根据样衣库位表ID查询样衣库位表信息
     *
     * @param id 样衣库位表ID
     * @return 根据样衣库位表ID查询样衣库位表信息
     */
    SampleClothingLocal queryById(String id);


    /**
     * 根据条件查询样衣库位表 信息
     *
     * @param querySampleClothingLocalDto 查询样衣库位表dto
     * @return 样衣库位表 信息
     */
    SampleClothingLocal queryByModel(SampleClothingLocalQueryDto querySampleClothingLocalDto);


    /**
     * 查询样衣库位表列表（不分页）
     *
     * @param querySampleClothingLocalDto 查询样衣库位表dto
     * @return 样衣库位表列表
     */
    List<SampleClothingLocal> queryList(SampleClothingLocalQueryDto querySampleClothingLocalDto);


    /**
     * 分页查询样衣库位表列表
     *
     * @param querySampleClothingLocalDto 查询样衣库位表dto
     * @return 样衣库位表列表
     */
    PageInfo<SampleClothingLocalViewDto> querySampleClothingLocalPage(SampleClothingLocalQueryDto querySampleClothingLocalDto);

}
