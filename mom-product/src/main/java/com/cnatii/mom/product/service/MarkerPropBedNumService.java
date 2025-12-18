package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.product.entity.MarkerProp;
import com.cnatii.mom.product.entity.MarkerPropBed;
import com.cnatii.mom.product.vo.input.MarkerPropBedBunSaveSuitVo;
import com.cnatii.mom.product.vo.input.MarkerPropBedNumPutVo;
import com.cnatii.mom.product.vo.input.MarkerPropBedPutVo;
import com.cnatii.mom.product.vo.input.MarkerPropBedSplitPutVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedNumTableQueryVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedQueryVo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

/**
 * <p>
 * 唛架配比床次尺码数量表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface MarkerPropBedNumService {

    Object markerView(String batchId, String articleNo, String partCode, Boolean markPropListFlag);

    /**
     * (同安)订单信息-麦架配比
     * @param productInstructCropId 裁剪指令单id
     * @param articleNo
     * @param partCode
     * @return
     */
    Object taNewTableMarkerView(String productInstructCropId,String articleNo, String partCode, Boolean markPropListFlag);


    /**
     * 删除批次下面对应货号的数据
     * @param batchId
     * @param articleNo
     * @return
     */
    Boolean deleteBatchMarker(String batchId, String articleNo);

    /**
     * 导出货号信息
     * @param batchId
     * @param articleNo
     * @param response
     */
    void exportMarker(String productInstructCropId,String batchId, String articleNo, HttpServletResponse response);

    /**
     * 订单信息-货号套装布种
     * @param batchId
     * @param articleNo
     * @return
     */
    JSONArray tableSuitPartCode(String batchId, String articleNo);

    /**
     * 裁剪指令单信息-货号套装布种
     * @param productInstructCropId
     * @param articleNo
     * @return
     */
    JSONArray tableSuitPartCodeByCropId(String productInstructCropId, String articleNo);

    /**
     * 保存套装单个
     * @param param
     * @return
     */
    Boolean saveSuitPartCode(MarkerPropBedBunSaveSuitVo suitVo);

    /**
     * 裁剪指令单保存套装单个
     * @param suitVo
     * @return
     */
    Boolean saveSuitPartCodeByCropId(MarkerPropBedBunSaveSuitVo suitVo);

    /**
     * 拆分床次,层数
     * @param putVo
     * @return
     */
    Boolean splitBed(MarkerPropBedSplitPutVo putVo);

    /**
     *  拆分拉布剩余层数，新增床次
     * @param putVo
     * @return
     */
    String splitFormBed(MarkerPropBedSplitPutVo putVo);

    /**
     * 查询递增最大床次
     * @param bedQueryDto
     * @return
     */
    Integer incrementalBedCode(MarkerPropBedQueryDto bedQueryDto);

    /**
     * 获取符合条件的所有床次
     * @param markerProp
     * @return
     */
    List<Integer> getAllBedCode(MarkerProp markerProp);

    /**
     * 获取符合条件的所有床次
     * @param markerProp
     * @return
     */
    List<MarkerPropBed> getAllMarkerPropBed(MarkerProp markerProp);

    /**
     * 批量拆分床次,层数
     * @param putVo
     * @return
     */
    Boolean batchsplitBed(MarkerPropBedSplitPutVo putVo);

    /**
     * 多色任务唛架合并
     * @param modifyDto
     * @return
     */
    MarkerPropViewDto mergeMarkerPropFormBed(MarkerPropBedModifyDto modifyDto);

    /**
     * (同安)按照条件导出唛架
     * @param vo
     * @param response
     */
    void taExportMarker(MarkerPropBedNumTableQueryVo vo, HttpServletResponse response);

    /**
     * 删除和扣减多余的层数
     * @param modifyDto
     * @return
     */
    Boolean deleteAndDeductBedStorey(MarkerPropBedModifyDto modifyDto);

    /**
     * 查询关联来源床次
     * @param queryVo
     * @return
     */
    JSONObject queryCorrelationSourceBed(MarkerPropBedQueryVo queryVo);
}
