package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.hanger.dto.add.OverhaulAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.biz.OverhaulBiz;
import com.cnatii.mom.hanger.entity.Overhaul;
import com.cnatii.mom.hanger.entity.OverhaulFlaw;
import com.cnatii.mom.hanger.mapper.OverhaulFlawMapper;
import com.cnatii.mom.hanger.mapper.OverhaulMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.OverhaulService;
import com.cnatii.mom.hanger.vo.input.OverhaulCombPostVo;
import com.cnatii.mom.hanger.vo.input.OverhaulPostVo;
import com.cnatii.mom.hanger.vo.input.OverhaulPutVo;
import com.cnatii.mom.hanger.vo.output.*;
import com.cnatii.mom.hanger.vo.query.OverhaulCountQueryVo;
import com.cnatii.mom.hanger.vo.query.OverhaulQueryProcessVo;
import com.cnatii.mom.hanger.vo.query.OverhaulQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 吊挂检修表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/overhaul")
@Tag(name = "吊挂检修表")
public class OverhaulController {

    private final OverhaulBiz biz;

    private final OverhaulService service;

    @Autowired(required = false)
    public OverhaulController(OverhaulBiz biz, OverhaulService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 生成吊挂检修表
     *
     * @param postOverhaulVo 生成吊挂检修表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂检修表")
    public RestResult<String> add(@RequestBody @Valid OverhaulPostVo postOverhaulVo) {
        log.info("OverhaulController#add,请求参数信息为postOverhaulVo:{}", JsonUtils.toJsonString(postOverhaulVo));

        // 1、新增处理
        OverhaulAddDto addDto = OverhaulMapper.INSTANCE.postVo2Dto(postOverhaulVo);

        String overhaulId = biz.add(addDto);
        if (StrUtil.isBlank(overhaulId)) {
            return RestResult.fail("新增失败");
        }

        return RestResult.success("新增成功");
    }

    /**
     * 新增并更新吊挂检修表
     *
     * @param postVo 生成吊挂检修表vo
     * @return 新增结果
     */
    @RepeatSubmit
    @PostMapping("/addAndUpdate")
    @Operation(summary = "新增并更新吊挂检修表")
    public RestResult<String> addAndUpdate(@RequestBody @Valid OverhaulCombPostVo postVo) {
        if (StrUtil.isBlank(postVo.getDeviceExternalCode()) && StrUtil.isBlank(postVo.getStationId())){
            return RestResult.fail("请先选择站位或绑定设备MAC后再操作");
        }

        Boolean addFlg = service.addAndUpdate(postVo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 更新吊挂检修表
     *
     * @param putOverhaulVo 更新吊挂检修表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂检修表")
    public RestResult<String> update(@RequestBody @Valid OverhaulPutVo putOverhaulVo) {
        log.info("OverhaulController#update,请求参数信息为putOverhaulVo:{}", JsonUtils.toJsonString(putOverhaulVo));

        // 1、更新处理
        OverhaulModifyDto modifyDto = OverhaulMapper.INSTANCE.putVo2Dto(putOverhaulVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 分页查询吊挂检修表列表
     *
     * @param queryOverhaulVo 查询吊挂检修表vo
     * @return 吊挂检修表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂检修表列表")
    public RestResult<List<OverhaulGetVo>> queryPage(@RequestBody @Valid OverhaulQueryVo queryOverhaulVo) {
        log.info("OverhaulController#queryPage,请求参数信息为queryOverhaulVo:{}", JsonUtils.toJsonString(queryOverhaulVo));

        //1、信息转换处理
        OverhaulQueryDto queryOverhaulDto = OverhaulMapper.INSTANCE.queryVo2Dto(queryOverhaulVo);

        //2、查询处理
        PageInfo<OverhaulViewDto> pageInfo = service.queryOverhaulPage(queryOverhaulDto);

        List<OverhaulGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OverhaulMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询吊挂检修表列表（不分页）
     *
     * @param queryOverhaulVo 查询吊挂检修表vo
     * @return 吊挂检修表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂检修表列表")
    public RestResult<List<OverhaulGetVo>> queryList(@RequestBody @Valid OverhaulQueryVo queryOverhaulVo) {
        log.info("OverhaulController#queryList,请求参数信息为queryOverhaulVo:{}", JsonUtils.toJsonString(queryOverhaulVo));

        //1、信息转换处理
        OverhaulQueryDto queryOverhaulDto = OverhaulMapper.INSTANCE.queryVo2Dto(queryOverhaulVo);

        //2、查询处理
        List<Overhaul> viewDtoList = biz.queryList(queryOverhaulDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<OverhaulGetVo> getVoList = OverhaulMapper.INSTANCE.entityList2VoList(viewDtoList);

        return RestResult.success(getVoList);
    }


    /**
     * 查询吊挂检修表详情
     *
     * @param id 吊挂检修表ID
     * @return 吊挂检修表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂检修表ID查询吊挂检修表详情")
    public RestResult<OverhaulGetVo> queryById(@PathVariable String id) {
        log.info("OverhaulController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Overhaul viewOverhaulDto = biz.queryById(id);
        if (viewOverhaulDto == null) {
            return RestResult.success(null);
        }

        OverhaulGetVo getOverhaulVo = OverhaulMapper.INSTANCE.entity2Vo(viewOverhaulDto);
        return RestResult.success(getOverhaulVo);
    }

    /**
     * 吊挂检修统计
     *
     * @param queryVo 吊挂检修统计VO
     * @return 吊挂检修统计
     */
    @PostMapping("/getCountBystationId")
    @Operation(summary = "吊挂检修统计")
    public RestResult<OverhaulCountGetVo> getCountBystationId(@RequestBody @Valid OverhaulCountQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getDeviceExternalCode()) && StrUtil.isBlank(queryVo.getStationId())){
            return RestResult.fail("请先选择站位或绑定设备MAC后再查询");
        }

        OverhaulCountGetVo overhaulCountGetVo = service.getCountBystationId(queryVo);

        return RestResult.success(overhaulCountGetVo);
    }

    /**
     * 吊挂检修统计合格明细汇总(组检/终检)
     *
     * @param queryVo 吊挂检修统计VO
     * @return 吊挂检修统计
     */
    @PostMapping("/queryOverhaulSumDetails")
    @Operation(summary = "吊挂检修统计合格明细汇总(组检/终检)")
    public RestResult<List<OverhaulSumDetailsGetVo>> queryOverhaulSumDetails(@RequestBody @Valid OverhaulCountQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getDeviceExternalCode()) && StrUtil.isBlank(queryVo.getStationId())){
            return RestResult.fail("请先选择站位或绑定设备MAC后再查询");
        }

        return RestResult.success(service.queryOverhaulSumDetails(queryVo));
    }

    /**
     * 根据衣架号查询单件流所做的工序信息
     *
     * @param queryVo 检修衣架号对应工序VO
     * @return 衣架号对应单件流工序信息
     */
    @PostMapping("/queryByTypeAndCarrierCode")
    @Operation(summary = "根据衣架号查询单件流所做的工序信息")
    public RestResult<OverhaulSingleFlowGetVo> queryByTypeAndCarrierCode(@RequestBody @Valid OverhaulQueryProcessVo queryVo) {
        log.info("OverhaulController#queryByTypeAndCarrierCode,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));

        OverhaulSingleFlowGetVo getVo = service.getOverhaulSingleFlowGetVo(queryVo);

        return RestResult.success(getVo);
    }

    /**
     * 衣架去返修站
     *
     * @param postVo
     * @return
     */
    @PostMapping("/backRepair")
    @Operation(summary = "衣架去返修站")
    public RestResult<String> backRepairNew(@RequestBody @Valid OverhaulCombPostVo postVo) {
        if (StrUtil.isBlank(postVo.getDeviceExternalCode()) && StrUtil.isBlank(postVo.getStationId())){
            return RestResult.fail("请先选择站位或绑定设备MAC后再操作");
        }

        postVo.setLineType(LineType.OUT_LINE.getCode());
        Boolean backRepairFlg = service.backRepairNew(postVo);

        return backRepairFlg ? RestResult.success("返修成功") : RestResult.fail("返修失败");
    }

    /**
     * 根据衣架号查询返修中的返修信息
     *
     * @param queryVo
     * @return
     */
    @PostMapping("/repairInRepair")
    @Operation(summary = "根据衣架号查询返修中的返修信息")
    public RestResult<OverhaulRepairInRepairGetVo> repairInRepair(@RequestBody @Valid OverhaulQueryProcessVo queryVo) {

        OverhaulRepairInRepairGetVo getVo = service.repairInRepair(queryVo.getCarrierCode());

        return RestResult.success(getVo);
    }

    /**
     * 组检弹窗信息查询
     *
     * @param queryVo
     * @return
     */
    @PostMapping("/queryFlawList")
    @Operation(summary = "组检弹窗信息查询")
    public RestResult<List<OverhaulFlawGetVo>> getBackRepairList(@RequestBody @Valid OverhaulQueryProcessVo queryVo) {

        //2、查询处理
        List<OverhaulFlaw> viewDtoList = service.getBackRepairList(queryVo);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<OverhaulFlawGetVo> getVoList = OverhaulFlawMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 导出检验返修数据
     *
     * @param param 导出检验返修数据vo
     * @return 导出检验返修数据
     */
    @PostMapping("/export")
    @Operation(summary = "导出检验返修数据")
    public void export(@RequestBody @Valid  OverhaulQueryVo param, HttpServletResponse response) {
        service.export(OverhaulMapper.INSTANCE.queryVo2Dto(param), response);
    }

}
