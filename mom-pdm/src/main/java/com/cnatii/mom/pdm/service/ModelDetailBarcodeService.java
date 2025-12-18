package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.vo.output.ModelDetailBarcodeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDetailBarcodeQueryVo;
import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 * 款详情条码详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelDetailBarcodeService {
    /**
     * 入库查询
     *
     * @param queryModelDetailBarcodeVo 查询参数
     * @return List<ModelDetailBarcodeGetVo>
     */
    List<ModelDetailBarcodeGetVo> stockQueryList(ModelDetailBarcodeQueryVo queryModelDetailBarcodeVo);

    /**
     * 查询
     *
     * @param queryModelDetailBarcodeVo 搜索参数
     * @return List<ModelDetailBarcodeGetVo>
     */
    RestResult<List<ModelDetailBarcodeGetVo>> queryModelDetailBarcodePage(ModelDetailBarcodeQueryVo queryModelDetailBarcodeVo);

    /**
     * 查询
     *
     * @param queryModelDetailBarcodeVo 搜索参数
     * @return List<ModelDetailBarcodeGetVo>
     */
    List<ModelDetailBarcodeGetVo> queryList(ModelDetailBarcodeQueryVo queryModelDetailBarcodeVo);

    /**
     * 查询
     *
     * @param queryVo 搜索参数
     * @return List<ModelDetailBarcodeGetVo>
     */
    List<ModelDetailBarcodeGetVo> queryMeasureList(ModelDetailBarcodeQueryVo queryVo);
}
