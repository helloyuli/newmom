package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.pdm.dto.query.ModelBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelBarcodeViewDto;
import com.cnatii.mom.pdm.biz.ModelBarcodeBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.entity.ModelBarcode;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.mapper.ModelBarcodeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * 类名称: PdmModelBarcodeRemote
 * <p>
 * 描述: 款条码表
 * 创建人: lifuhao
 * 创建人名称: 2024/12/05 14:45:00
 */
@RestController
@RequestMapping("/remote/pdm_model_barcode")
@RequiredArgsConstructor
public class PdmModelBarcodeRemote {
    private final ModelBarcodeBiz modelBarcodeBiz;


    @PostMapping("/queryList")
    public List<ModelBarcodeViewDto> queryList(@RequestBody ModelBarcodeQueryDto queryModelBarcodeDto) {
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(queryModelBarcodeDto);
        if (CollUtil.isEmpty(modelBarcodes)){
            return null;
        }
        return ModelBarcodeMapper.INSTANCE.entityList2ViewDtoList(modelBarcodes);
    }

    @PostMapping("/batchDelete")
    public Boolean batchDelete(@RequestBody List<String> idList) {
        return modelBarcodeBiz.batchDelete(idList);
    }

}
