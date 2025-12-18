package com.cnatii.mom.crop.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.crop.vo.input.CropObject;
import com.cnatii.mom.crop.vo.input.InstructFormMarkerPropPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormBedGetVo;
import com.cnatii.mom.crop.vo.output.InstructFormMarkerPropGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormMarkerPropQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁剪任务主表(布种) 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
public interface InstructFormMarkerPropService {

    /**
     * 查询待分配+已分配裁剪任务数据
     * @param queryDto
     * @return
     */
    PageInfo<InstructFormMarkerPropViewDto> queryAllocatedPage(InstructFormMarkerPropQueryDto queryDto);

    /**
     * 查询已分配已拉布  菲票打印数据
     * @param queryDto
     * @return
     */
    PageInfo<InstructFormMarkerPropViewDto> ticketPrintPage(InstructFormMarkerPropQueryDto queryDto);

    /**
     * 裁剪分配
     * @param cropObject
     * @return
     */
    Boolean allocation(CropObject cropObject);

    /**
     * 床次拆分任务分配
     * @param cropObject
     * @return
     */
    Boolean splitBedAllocation(@Valid CropObject cropObject);


    /**
     * 班组分配
     * @param cropObject
     * @return
     */
    Boolean deptAllocation(CropObject cropObject);

    /**
     * 确认裁剪
     * @param modifyDto
     * @return
     */
    Boolean confirmFormCrop(InstructFormMarkerPropModifyDto modifyDto);

    /**
     * 查询裁剪任务裁次数据
     * @param queryDto
     * @return
     */
    List<String> queryTaskTimes(InstructFormMarkerPropQueryDto queryDto);

    /**
     * 平板拉布待拉布数据 任务列表
     * @param queryDto
     * @return
     */
    PageInfo<InstructFormMarkerPropViewDto> queryListSpreader(InstructFormMarkerPropQueryDto queryDto);

    /**
     * 查询平板拉布拉布记录任务列表
     * @param queryDto
     * @return
     */
    PageInfo<InstructFormMarkerPropViewDto> queryListRecordSpreader(InstructFormMarkerPropQueryDto queryDto);

    /**
     * 更新开始时间
     * @param putVo
     * @return
     */
    Boolean updateStartTime(InstructFormMarkerPropPutVo putVo);


    /**
     * 查询班组分配列表
     * @param queryDto
     * @return
     */
    PageInfo<InstructFormMarkerPropViewDto> queryDeptAllocatedPage(InstructFormMarkerPropQueryDto queryDto);

    /**
     * 查询推送撤销列表
     * @param queryDto
     * @return
     */
    List<InstructFormMarkerPropGetVo> queryPushRevokeList(InstructFormMarkerPropQueryDto queryDto);

    /**
     * 推送撤销
     * @param queryDto
     * @return
     */
    boolean pushRevoke(InstructFormMarkerPropQueryDto queryDto);

    /**
     * 查询待裁剪床次
     * @param queryVo
     * @return
     */
    List<InstructFormBedGetVo> queryWaitCropBed(InstructFormMarkerPropQueryVo queryVo);

    /**
     * 裁剪任务-多色合裁
     * @param queryDto
     * @return
     */
    boolean mergeFormMarkerProp(InstructFormMarkerPropQueryDto queryDto);

    /**
     * 撤销分配
     * @param queryDto
     * @return
     */
    Boolean allocateRevoke(InstructFormMarkerPropQueryDto queryDto);
}
