package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelBarcodeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelBarcodeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelBarcodeViewDto;
import com.cnatii.mom.pdm.vo.output.ModelBarcodeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelBarcodeQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款条码码表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelBarcodeService {

    RestResult<List<ModelBarcodeGetVo>> queryPage(ModelBarcodeQueryVo queryModelBarcodeVo);

    List<ModelBarcodeGetVo> queryList(ModelBarcodeQueryVo queryModelBarcodeVo);

    ModelBarcodeGetVo queryModelBarcode(ModelBarcodeQueryDto queryModelBarcodeDto);
}
