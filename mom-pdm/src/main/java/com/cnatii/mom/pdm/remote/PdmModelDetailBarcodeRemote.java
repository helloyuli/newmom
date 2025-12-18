package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.pdm.dto.query.ModelBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelBarcodeViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailBarcodeViewDto;
import com.cnatii.mom.pdm.biz.ModelBarcodeBiz;
import com.cnatii.mom.pdm.biz.ModelDetailBarcodeBiz;
import com.cnatii.mom.pdm.entity.ModelBarcode;
import com.cnatii.mom.pdm.entity.ModelDetailBarcode;
import com.cnatii.mom.pdm.mapper.ModelBarcodeMapper;
import com.cnatii.mom.pdm.mapper.ModelDetailBarcodeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * 类名称: PdmModelBarcodeRemote
 * <p>
 * 描述: 款条码明细表
 * 创建人: lifuhao
 * 创建人名称: 2024/12/05 14:45:00
 */
@RestController
@RequestMapping("/remote/pdm_model_detail_barcode")
@RequiredArgsConstructor
public class PdmModelDetailBarcodeRemote {
    private final ModelDetailBarcodeBiz modelDetailBarcodeBiz;


    @PostMapping("/queryList")
    public List<ModelDetailBarcodeViewDto> queryList(@RequestBody ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto) {
        List<ModelDetailBarcode> modelBarcodes = modelDetailBarcodeBiz.queryList(queryModelDetailBarcodeDto);
        if (CollUtil.isEmpty(modelBarcodes)){
            return null;
        }
        return ModelDetailBarcodeMapper.INSTANCE.entityList2ViewDtoList(modelBarcodes);
    }

    @PostMapping("/batchDelete")
    public Boolean batchDelete(@RequestBody List<String> idList) {
        return modelDetailBarcodeBiz.batchDelete(idList);
    }

}
