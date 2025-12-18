package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.query.SampleClothingProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingProgressViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingProgress;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 样衣进度服务接口
 */
public interface SampleClothingProgressService {

    /**
     * 初始化进度信息
     *
     * @param initData
     * @return
     */
    Boolean initProgressInfo(SampleClothingProgress initData);

    /**
     * 更新订单相关信息
     *
     * @param modelId             款式ID
     * @param confirmContractDate 订单确认日期
     * @return 更新结果
     */
    Boolean updateOrderInfo(String modelId, String merchandiser, String merchandiserName, LocalDateTime confirmContractDate);

    /**
     * 更新打版确认日期
     *
     * @param modelId            款式ID
     * @param patternConfirmDate 打版确认日期
     * @return 更新结果
     */
    Boolean updatePatternConfirmDate(String modelId, String patternMaker, String patternMakerName, LocalDateTime patternConfirmDate);

    /**
     * 更新唛架信息
     *
     * @param modelId                款式ID
     * @param markerMakerId          唛架师ID
     * @param markerMakerName        唛架师姓名
     * @param markerMakerConfirmDate 唛架师确认日期
     * @return 更新结果
     */
    Boolean updateMarkerInfo(String modelId, String markerMakerId, String markerMakerName, LocalDateTime markerMakerConfirmDate);

    /**
     * 更新裁剪信息
     *
     * @param modelId            款式ID
     * @param cropWorkshopId     裁剪班组ID
     * @param cropWorkshopCode   裁剪班组code
     * @param cropWorkshopName   裁剪班组名称
     * @param cropRealityEndTime 裁剪完成日期
     * @return 更新结果
     */
    Boolean updateCropInfo(String modelId, String cropWorkshopId, String cropWorkshopCode, String cropWorkshopName, LocalDateTime cropRealityEndTime);

    /**
     * 更新印绣花完成日期
     *
     * @param modelId                     款式ID
     * @param embroideryActualRecycleTime 印绣花完成日期
     * @return 更新结果
     */
    Boolean updateEmbroideryInfo(String modelId, LocalDate embroideryActualRecycleTime);

    /**
     * 更新车缝信息
     *
     * @param modelId         款式ID
     * @param sewingStartTime 车缝开始日期
     * @param sewingEndTime   车缝完成日期
     * @return 更新结果
     */
    Boolean updateSewingInfo(String modelId, LocalDateTime sewingStartTime, LocalDateTime sewingEndTime);

    /**
     * 更新出货日期
     *
     * @param modelId      款式ID
     * @param shipmentDate 出货日期
     * @return 更新结果
     */
    Boolean updateShipmentInfo(String modelId, LocalDateTime shipmentDate);

    /**
     * 分页查询
     *
     * @param queryDto
     * @return
     */
    PageInfo<SampleClothingProgressViewDto> queryPageList(SampleClothingProgressQueryDto queryDto);

    /**
     * 导出
     *
     * @param queryDto
     * @param response
     */
    void exportExcel(SampleClothingProgressQueryDto queryDto, HttpServletResponse response);
}