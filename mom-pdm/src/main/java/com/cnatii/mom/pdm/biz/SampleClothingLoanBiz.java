package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SampleClothingLoan;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingLoanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLoanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLoanQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLoanViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 样衣借出表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SampleClothingLoanBiz extends IService<SampleClothingLoan> {

    /**
     * 新增样衣库位表信息
     *
     * @param addSampleClothingLoanDto 新增样衣库位表信息
     * @return 新增样衣库位表信息
     */
    Boolean add(SampleClothingLoanAddDto addSampleClothingLoanDto);


    /**
     * 批量新增样衣库位表信息
     *
     * @param addSampleClothingLoanDtoList 批量新增样衣库位表信息
     * @return 批量新增样衣库位表信息
     */
    Boolean batchAdd(List<SampleClothingLoanAddDto> addSampleClothingLoanDtoList);


    /**
     * 更新样衣库位表信息
     *
     * @param modifySampleClothingLoanDto 更新样衣库位表信息
     * @return 更新样衣库位表信息
     */
    Boolean update(SampleClothingLoanModifyDto modifySampleClothingLoanDto);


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
    SampleClothingLoan queryById(String id);


    /**
     * 根据条件查询样衣库位表 信息
     *
     * @param querySampleClothingLoanDto 查询样衣库位表dto
     * @return 样衣库位表 信息
     */
    SampleClothingLoan queryByModel(SampleClothingLoanQueryDto querySampleClothingLoanDto);


    /**
     * 查询样衣库位表列表（不分页）
     *
     * @param querySampleClothingLoanDto 查询样衣库位表dto
     * @return 样衣库位表列表
     */
    List<SampleClothingLoan> queryList(SampleClothingLoanQueryDto querySampleClothingLoanDto);


    /**
     * 分页查询样衣库位表列表
     *
     * @param querySampleClothingLoanDto 查询样衣库位表dto
     * @return 样衣库位表列表
     */
    PageInfo<SampleClothingLoanViewDto> querySampleClothingLoanPage(SampleClothingLoanQueryDto querySampleClothingLoanDto);

}
