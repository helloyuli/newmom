package com.cnatii.mom.crop.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedViewDto;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.crop.vo.input.InstructFormBedPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormBedGetNewVo;
import com.cnatii.mom.crop.vo.query.InstructFormBedQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁剪任务床次唛架 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
public interface InstructFormBedService {

    /**
     * 获取菲票床次打印计划数据
     * @param formBedQueryDto
     * @return
     */
    InstructFormBedGetNewVo queryBedNumPrint(InstructFormBedQueryDto formBedQueryDto);


    /**
     * 更新菲票床次打印计划数据
     * @param bedNumJSON
     * @return
     */
    Boolean updateBedNumPrint(JSONObject bedNumJSON);

    /**
     * 更新菲票床次数据(规则)
     * @param putInstructFormBedVo
     * @return
     */
    Boolean updateBed(InstructFormBedPutVo putInstructFormBedVo);

    /**
     * 生成菲票接口(按照任务主键+床次生成)
     * @param formBedModifyDto
     * @return
     */
    Boolean createBedPrint(InstructFormBedModifyDto formBedModifyDto);


    /**
     * 重置菲票(删除)
     * @param formBedModifyDto
     * @return
     */
    Boolean resetDeletePrint(InstructFormBedModifyDto formBedModifyDto);

    /**
     * 拉布-> 完工查询拉布中的数据
     * @param formBedQueryDto
     * @return
     */
    List<JSONObject> queryPartSpreader(InstructFormBedQueryDto formBedQueryDto);

    /**
     * 拉布-> 完工床次拉布状态
     * @param bedModifyDto
     * @return
     */
    Boolean completeBedSpreader(InstructFormBedModifyDto bedModifyDto);

    /**
     * 获取裁片下拉数据
     * @param queryVo
     * @return
     */
    List<JSONObject> optionsPart(InstructFormBedQueryVo queryVo);

    /**
     * 获取顺序号下拉数据
     * @param queryVo
     * @return
     */
    List<JSONObject> optionsNextId(InstructFormBedQueryVo queryVo);

    /**
     * 获取尺码下拉数据
     * @param queryVo
     * @return
     */
    List<JSONObject> optionsMeasure(InstructFormBedQueryVo queryVo);

    /**
     * 拆分拉布剩余层数，新增床次
     * @param putInstructFormBedVo
     * @return
     */
    Boolean splitFormBed( InstructFormBedPutVo putInstructFormBedVo);

    /**
     * 拆分拉布剩余层数，查询拆分后的床次
     * @param queryVo
     * @return
     */
    List<JSONObject> waitSplitQueryBed(InstructFormBedQueryVo queryVo);

    /**
     * 多色合并裁剪拆分
     * @param putInstructFormBedVo
     * @return
     */
    Boolean mergeSplitFormBed(InstructFormBedPutVo putInstructFormBedVo);

    /**
     * 获取床次货号
     * @param formBedQueryDto
     * @return
     */
    List<CommonSelectDto> queryBedArtileNo(InstructFormBedQueryDto formBedQueryDto);

    /**
     * 拆分拉布剩余层数，获取拆分后的床次最大值
     * @param queryVo
     * @return
     */
    Integer splitGetMaxBed(InstructFormBedQueryVo queryVo);

    /**
     * 获取菲票床次尺码拆分件数
     * @param queryVo
     * @return
     */
    JSONObject queryBedNumSplitMarker(InstructFormBedQueryVo queryVo);

    /**
     * 更新菲票床次尺码拆分件数
     * @param bedNumJSON
     * @return
     */
    Boolean updateBedNumSplitMarker(JSONObject bedNumJSON);
}
