package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelBarcode;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelBarcodeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelBarcodeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelBarcodeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款条码码表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelBarcodeBiz extends IService<ModelBarcode> {

    /**
     * 新增款条码码表信息
     *
     * @param addModelBarcodeDto 新增款条码码表信息
     * @return 新增款条码码表信息
     */
    Boolean add(ModelBarcodeAddDto addModelBarcodeDto);


    /**
     * 批量新增款条码码表信息
     *
     * @param addModelBarcodeDtoList 批量新增款条码码表信息
     * @return 批量新增款条码码表信息
     */
    Boolean batchAdd(List<ModelBarcodeAddDto> addModelBarcodeDtoList);


    /**
     * 更新款条码码表信息
     *
     * @param modifyModelBarcodeDto 更新款条码码表信息
     * @return 更新款条码码表信息
     */
    Boolean update(ModelBarcodeModifyDto modifyModelBarcodeDto);


    /**
     * 删除款条码码表信息
     *
     * @param id 款条码码表Id
     * @return 删除款条码码表信息
     */
    Boolean delete(String id);

    /**
     * 删除款条码码表信息
     *
     * @param idList 款条码码表Id
     * @return 删除款条码码表信息
     */
    Boolean batchDelete(List<String> idList);


    /**
     * 根据款条码码表ID查询款条码码表信息
     *
     * @param id 款条码码表ID
     * @return 根据款条码码表ID查询款条码码表信息
     */
    ModelBarcode queryById(String id);


    /**
     * 根据条件查询款条码码表 信息
     *
     * @param queryModelBarcodeDto 查询款条码码表dto
     * @return 款条码码表 信息
     */
    ModelBarcode queryByModel(ModelBarcodeQueryDto queryModelBarcodeDto);


    /**
     * 查询款条码码表列表（不分页）
     *
     * @param queryModelBarcodeDto 查询款条码码表dto
     * @return 款条码码表列表
     */
    List<ModelBarcode> queryList(ModelBarcodeQueryDto queryModelBarcodeDto);


    /**
     * 分页查询款条码码表列表
     *
     * @param queryModelBarcodeDto 查询款条码码表dto
     * @return 款条码码表列表
     */
    PageInfo<ModelBarcodeViewDto> queryModelBarcodePage(ModelBarcodeQueryDto queryModelBarcodeDto);

}
