package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.crop.vo.input.InstructFormPrintCreateVo;

import java.util.HashMap;
import java.util.HashSet;

/**
 * 生成菲票打印
 */
public interface PrintCreateService {

    /**
     * 生成菲票打印
     * @param instructFormPrintCreateVo
     * @return
     */
    Boolean createPrintNew(InstructFormPrintCreateVo instructFormPrintCreateVo);

    /**
     * 菲票合并
     *
     * @param articleNoAndMeasureAndSerialNumberMap
     * @param timesIdList
     */
    void printMerge(Integer bedNumber, HashMap<String, InstructFormCropSortViewDto> articleNoAndMeasureAndSerialNumberMap, HashSet<String> timesIdList);

    /**
     *  生成补裁菲票接口
     *
     * @param formPrintCreateVo 创建vo
     * @return {@link Boolean }
     */
    Boolean createRestockPrint(InstructFormPrintCreateVo formPrintCreateVo);
}
