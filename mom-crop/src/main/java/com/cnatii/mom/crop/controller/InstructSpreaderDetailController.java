package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.mapper.InstructFormRelationMapper;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailMapper;
import com.cnatii.mom.crop.service.InstructSpreaderDetailCropNewService;
import com.cnatii.mom.crop.service.InstructSpreaderDetailService;
import com.cnatii.mom.crop.vo.input.DeleteInfoVo;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailFormAllPostVo;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailPostVo;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormRelationGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailClothGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailVo;
import com.cnatii.mom.crop.vo.query.InstructFormRelationQueryVo;
import com.cnatii.mom.crop.vo.query.InstructSpreaderDetailQueryCheckVo;
import com.cnatii.mom.crop.vo.query.InstructSpreaderDetailQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 拉布详情 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-spreader-detail")
@Tag(name = "拉布详情")
public class InstructSpreaderDetailController {

    private final InstructSpreaderDetailBiz biz;

    private final CropInstructFormBiz cropInstructFormBiz;

    private final InstructFromAllBiz instructFromAllBiz;

    private final InstructSpreaderDetailService instructSpreaderDetailService;

    private final InstructFormPrintBiz instructFormPrintBiz;

    private final InstructFormAllocationBiz instructFormAllocationBiz;

    @Resource
    private InstructSpreaderDetailCropNewService instructSpreaderDetailCropNewService;

    @Autowired(required = false)
    public InstructSpreaderDetailController(InstructSpreaderDetailBiz biz, CropInstructFormBiz cropInstructFormBiz, InstructSpreaderDetailService instructSpreaderDetailService, InstructFromAllBiz instructFromAllBiz, InstructFormPrintBiz instructFormPrintBiz, InstructFormAllocationBiz instructFormAllocationBiz) {
        this.biz = biz;
        this.instructSpreaderDetailService = instructSpreaderDetailService;
        this.cropInstructFormBiz = cropInstructFormBiz;
        this.instructFromAllBiz = instructFromAllBiz;
        this.instructFormPrintBiz = instructFormPrintBiz;
        this.instructFormAllocationBiz = instructFormAllocationBiz;
    }


    /**
     * 根据裁剪单主键查询拉床次
     *
     * @param id 根据裁剪单主键查询拉床次
     * @return 拉床次信息
     */
    @GetMapping("/queryTaskTimes/{id}")
    @Operation(summary = "根据裁剪单主键查询拉床次")
    public RestResult<List<Integer>> queryTaskTimes(@PathVariable String id) {
        log.info("InstructSpreaderDetailController#querySpreaderDetail,请求参数信息为instructSpreaderDetailPostVo:{}", id);

        List<Integer> times = instructSpreaderDetailService.queryTaskTimes(id);

        return RestResult.success(times);
    }


    /**
     * 查询拉布详情输入信息
     *
     * @param id 查询拉布详情输入信息
     * @return 查询拉布详情输入信息
     */
    @GetMapping("/querySpreaderDetailInput/{id}")
    @Operation(summary = "根据裁剪单主键查询拉布详情")
    public RestResult<InstructSpreaderDetailVo> querySpreaderDetailInput(@PathVariable String id) {
        log.info("InstructSpreaderDetailController#querySpreaderDetailInput,请求参数信息为id:{}", id);

        InstructSpreaderDetailVo instructSpreaderDetailGetVoList = instructSpreaderDetailService.querySpreaderDetailInput(id);

        return RestResult.success(instructSpreaderDetailGetVoList);
    }


    /**
     * 查询拉布详情信息
     *
     * @param id 查询拉布详情信息
     * @return 查询拉布详情信息
     */
    @GetMapping({"/querySpreaderDetailInfo/{id}"})
    @Operation(summary = "根据裁剪单主键查询拉布详情历史信息")
    public RestResult<InstructSpreaderDetailVo> querySpreaderDetailInfo(@PathVariable String id) {

        InstructSpreaderDetailVo instructSpreaderDetailGetVoList = instructSpreaderDetailService.querySpreaderDetail(id);

        return RestResult.success(instructSpreaderDetailGetVoList);
    }



    /**
     * 查询拉布详情输入信息
     *
     * @param id 查询拉布详情输入信息
     * @return 查询拉布详情输入信息
     */
    @GetMapping("/querySpreaderDetailInputByAllocationId/{id}")
    @Operation(summary = "新-根据裁剪单主键查询拉布详情通过分配表主键")
    public RestResult<InstructSpreaderDetailVo> querySpreaderDetailInputByAllocationId(@PathVariable String id) {
        log.info("InstructSpreaderDetailController#querySpreaderDetailInput,请求参数信息为id:{}", id);

        InstructSpreaderDetailVo instructSpreaderDetailGetVoList = instructSpreaderDetailService.querySpreaderDetailInputByAllocationId(id);

        return RestResult.success(instructSpreaderDetailGetVoList);
    }


    /**
     * 查询拉布详情信息
     *
     * @param id 查询拉布详情信息
     * @return 查询拉布详情信息
     */
    @GetMapping({"/querySpreaderDetailInfoByAllocationId/{id}"})
    @Operation(summary = "新-根据裁剪单主键查询拉布详情历史信息通过分配表主键")
    public RestResult<InstructSpreaderDetailVo> querySpreaderDetailInfoByAllocationId(@PathVariable String id) {

        InstructSpreaderDetailVo instructSpreaderDetailGetVoList = instructSpreaderDetailService.querySpreaderDetailInfoByAllocationId(id);

        return RestResult.success(instructSpreaderDetailGetVoList);
    }


    /**
     * 检测物料编码是否存在
     *
     * @param instructSpreaderDetailQueryCheckVo 生成拉布详情vo
     * @return 检测物料编码是否存在
     */
    @PostMapping("/check")
    @Operation(summary = "检测物料编码是否存在")
    public RestResult<String> check(@RequestBody @Valid InstructSpreaderDetailQueryCheckVo instructSpreaderDetailQueryCheckVo) {
        log.info("InstructSpreaderDetailController#add,请求参数信息为instructSpreaderDetailQueryCheckVo:{}", JsonUtils.toJsonString(instructSpreaderDetailQueryCheckVo));

        boolean es = instructSpreaderDetailService.check(instructSpreaderDetailQueryCheckVo);

        return es ? RestResult.success("检测成功") : RestResult.fail("检测失败");
    }


    /**
     * 根据裁剪单主键更新拉布开始时间
     *
     * @param id 拉布开始时间
     * @return 根据裁剪单主键更新拉布开始时间
     */
    @GetMapping("/startTime/{id}")
    @Operation(summary = "根据裁剪单主键更新拉布开始时间")
    public RestResult<String> startTime(@PathVariable String id) {
        log.info("InstructSpreaderDetailController#update,请求参数信息为id:{}", id);

        boolean updateFlg = instructSpreaderDetailService.updateTime(id);

        return updateFlg ? RestResult.success("更新时间成功") : RestResult.fail("更新时间失败");
    }


    /**
     * todo 可能要废弃了
     * @param instructSpreaderDetailPostVoList
     * @return
     */
    @PostMapping("/saveAndCompleteByAllocation")
    @RepeatSubmit
    @Operation(summary = "新-拉布记录--保存/完成")
    public RestResult<JSONArray> saveAndCompleteByAllocationFromAll(@RequestBody @Valid List<InstructSpreaderDetailPostVo> instructSpreaderDetailPostVoList) {
        log.info("InstructSpreaderDetailController#saveAndComplete,请求参数信息为instructSpreaderDetailPostVoList:{}", JsonUtils.toJsonString(instructSpreaderDetailPostVoList));

        if (CollUtil.isEmpty(instructSpreaderDetailPostVoList) || instructSpreaderDetailPostVoList.isEmpty()) {
            throw new ServiceException("传入数据为空");
        }

        List<InstructSpreaderDetailAddDto> spreaderDetailAddDtos = InstructSpreaderDetailMapper.INSTANCE.postVo2Dto(instructSpreaderDetailPostVoList);

        // 1、保存/完成处理
        JSONArray resultStr = instructSpreaderDetailService.saveAndCompleteByAllocationFromAll(spreaderDetailAddDtos);

        return RestResult.success(resultStr);

    }

    @PostMapping("/saveAndCompleteByAllocationFromAllNew")
    @RepeatSubmit
    @Operation(summary = "新-拉布记录--保存/完成")
    public RestResult<JSONArray> saveAndCompleteByAllocationFromAllNew(@RequestBody @Valid InstructSpreaderDetailFormAllPostVo postVo) {


        // 1、保存/完成处理
        JSONArray resultStr = instructSpreaderDetailService.saveAndCompleteByAllocationFromAllNew(postVo);

        return RestResult.success(resultStr);

    }

    /**
     * 修改裁剪标志
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/modifyCropFlag")
    @Operation(summary = "更新裁剪状态")
    public RestResult<String> modifyCropFlag(@RequestBody InstructSpreaderDetailPutVo putVo) {
        log.info("InstructSpreaderDetailController#modifyCropFlag,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));
        InstructSpreaderDetailModifyDto modifyDto = InstructSpreaderDetailMapper.INSTANCE.putVo2Dto(putVo);

        Boolean modifyFlag = instructSpreaderDetailService.modifyCropFlag(modifyDto);

        return modifyFlag ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除拉布信息
     *
     * @param deleteInfoVo
     * @return {@link RestResult}<{@link ?}>
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除拉布信息")
    public RestResult<String> delete(@Parameter(description = "裁剪任务单主键") @RequestBody DeleteInfoVo deleteInfoVo) {
        log.info("InstructSpreaderDetailController#modifyCropFlag,请求参数信息为deleteInfoVo:{}", deleteInfoVo);

        if (StrUtil.isBlank(deleteInfoVo.getCropInstructFormAllocationId())){
            throw new ServiceException("裁剪任务分配主键为空");
        }

        boolean deleteSpreaderDetail =  instructSpreaderDetailService.deleteSpreaderDetail(deleteInfoVo);
        return deleteSpreaderDetail ?  RestResult.success("删除拉布记录成功") : RestResult.fail("更新裁剪单状态失败");



    }


    @PostMapping("/queryLastAllocationForm")
    @Operation(summary = "查询最新分配裁剪单-根据拉布机")
    public  RestResult<JSONObject> queryLastAllocationForm(@RequestBody String param){

        JSONObject obj = instructSpreaderDetailService.queryLastAllocationForm(param);

        return RestResult.success(obj);
    }


    @PostMapping("/fastFillDetailCloth")
    @Operation(summary = "平板拉布-快速填充卷包拉布记录")
    public  RestResult<List<InstructSpreaderDetailClothGetVo>> fastFillDetailCloth(@RequestBody String param){

        List<InstructSpreaderDetailClothGetVo>  obj = instructSpreaderDetailService.fastFillDetailCloth(param);

        return RestResult.success(obj);
    }


    @PostMapping("/returnAllocatedStorey")
    @Operation(summary = "分配层数退回")
    public  RestResult<String> returnAllocatedStorey(@RequestBody String param){

        return RestResult.success(instructSpreaderDetailService.returnAllocatedStorey(param));
    }


    /**
     * 查询拉布详情数据
     * 开始拉布|拉布详情用同一个接口
     * @param queryVo(查询具体的拉布床次)
     * @return
     */
    @PostMapping("/queryDetailByFormMarkerProp")
    @Operation(summary = "开始拉布|拉布详情 查询裁剪数据")
    public RestResult<InstructSpreaderDetailVo> queryDetailByFormMarkerProp(@RequestBody InstructSpreaderDetailQueryVo queryVo) {

        InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailMapper.INSTANCE.queryVo2Dto(queryVo);

        InstructSpreaderDetailVo instructSpreaderDetailGetVoList = instructSpreaderDetailCropNewService.queryDetailByFormMarkerProp(detailQueryDto);

        return RestResult.success(instructSpreaderDetailGetVoList);
    }


    @PostMapping("/saveAndCompleteByFormMarkerProp")
    @RepeatSubmit
    @Operation(summary = "拉布记录(唛架任务)--保存/完成")
    public RestResult<String> saveAndCompleteByFormMarkerProp(@RequestBody @Valid List<InstructSpreaderDetailPostVo> instructSpreaderDetailPostVoList) {

        if (CollUtil.isEmpty(instructSpreaderDetailPostVoList) || instructSpreaderDetailPostVoList.isEmpty()) {
            throw new ServiceException("传入数据为空");
        }

        List<InstructSpreaderDetailAddDto> spreaderDetailAddDtos = InstructSpreaderDetailMapper.INSTANCE.postVo2Dto(instructSpreaderDetailPostVoList);

        // 1、保存/完成处理
        Boolean saveFlag = instructSpreaderDetailCropNewService.saveAndCompleteByFormMarkerProp(spreaderDetailAddDtos);

        return RestResult.success(saveFlag ? "保存成功" : "保存失败");

    }



    @PostMapping("/calculateSpreaderDetailCloth")
    @Operation(summary = "添加卷包行数计算")
    public RestResult<InstructSpreaderDetailClothGetVo> calculateSpreaderDetailCloth(@RequestBody InstructSpreaderDetailClothGetVo clothGetVo) {

        return RestResult.success(instructSpreaderDetailCropNewService.calculateSpreaderDetailCloth(clothGetVo));
    }

}
