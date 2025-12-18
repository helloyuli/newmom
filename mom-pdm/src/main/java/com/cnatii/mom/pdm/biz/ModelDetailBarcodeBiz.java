package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelDetailBarcode;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelDetailBarcodeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailBarcodeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailBarcodeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款详情条码详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelDetailBarcodeBiz extends IService<ModelDetailBarcode> {

    /**
     * 新增款详情条码详情表信息
     *
     * @param addModelDetailBarcodeDto 新增款详情条码详情表信息
     * @return 新增款详情条码详情表信息
     */
    Boolean add(ModelDetailBarcodeAddDto addModelDetailBarcodeDto);


    /**
     * 批量新增款详情条码详情表信息
     *
     * @param addModelDetailBarcodeDtoList 批量新增款详情条码详情表信息
     * @return 批量新增款详情条码详情表信息
     */
    Boolean batchAdd(List<ModelDetailBarcodeAddDto> addModelDetailBarcodeDtoList);


    /**
     * 更新款详情条码详情表信息
     *
     * @param modifyModelDetailBarcodeDto 更新款详情条码详情表信息
     * @return 更新款详情条码详情表信息
     */
    Boolean update(ModelDetailBarcodeModifyDto modifyModelDetailBarcodeDto);


    /**
     * 删除款详情条码详情表信息
     *
     * @param id 款详情条码详情表Id
     * @return 删除款详情条码详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据款详情条码详情表ID查询款详情条码详情表信息
     *
     * @param id 款详情条码详情表ID
     * @return 根据款详情条码详情表ID查询款详情条码详情表信息
     */
    ModelDetailBarcode queryById(String id);


    /**
     * 根据条件查询款详情条码详情表 信息
     *
     * @param queryModelDetailBarcodeDto 查询款详情条码详情表dto
     * @return 款详情条码详情表 信息
     */
    ModelDetailBarcode queryByModel(ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto);


    /**
     * 查询款详情条码详情表列表（不分页）
     *
     * @param queryModelDetailBarcodeDto 查询款详情条码详情表dto
     * @return 款详情条码详情表列表
     */
    List<ModelDetailBarcode> queryList(ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto);


    /**
     * 分页查询款详情条码详情表列表
     *
     * @param queryModelDetailBarcodeDto 查询款详情条码详情表dto
     * @return 款详情条码详情表列表
     */
    PageInfo<ModelDetailBarcodeViewDto> queryModelDetailBarcodePage(ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto);

    int totoalCount(ModelDetailBarcodeQueryDto queryDto);

    Boolean batchDelete(List<String> idList);

}
