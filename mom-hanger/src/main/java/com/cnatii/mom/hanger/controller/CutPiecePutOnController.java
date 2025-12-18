package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.biz.SingleFlowBiz;
import com.cnatii.mom.hanger.entity.SingleFlow;
import com.cnatii.mom.hanger.service.CutPiecePutOnService;
import com.cnatii.mom.hanger.vo.input.CutPiecePutOnAutoBindVo;
import com.cnatii.mom.hanger.vo.input.CutPiecePutOnBindVo;
import com.cnatii.mom.hanger.vo.input.CutPiecePutOnQuerySumVo;
import com.cnatii.mom.hanger.vo.output.CutPiecePutOnCombGetVo;
import com.cnatii.mom.hanger.vo.output.CutPiecePutOnGetVo;
import com.cnatii.mom.hanger.vo.output.SingleFlowCombGetVo;
import com.cnatii.mom.hanger.vo.output.SingleFlowGetVo;
import com.cnatii.mom.hanger.vo.query.CutPiecePutOnQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 吊挂裁片上架 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/cutPiece-putOn")
@Tag(name = "吊挂裁片上架")
public class CutPiecePutOnController {

    private final CutPiecePutOnService service;

    private final SingleFlowBiz singleFlowBiz;

    @Autowired(required = false)
    public CutPiecePutOnController(CutPiecePutOnService service, SingleFlowBiz singleFlowBiz) {
        this.service = service;
        this.singleFlowBiz = singleFlowBiz;
    }

    /**
     * 根据条件查询单件流详情
     *
     * @param queryVo 查询vo
     * @return 菲票对应的单件流信息
     */
    @PostMapping("/list")
    @Operation(summary = "根据条件查询单件流详情")
    public RestResult<List<SingleFlowGetVo>> queryPutOnSingleFlow(@RequestBody @Valid CutPiecePutOnQueryVo queryVo) {
        log.info("CutPiecePutOnController#querySingleFlow,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));

        // 1.判断菲票对应的单件流是否已经全部上架
        HangerSingleFlowQueryDto querySingleFlowDto = HangerSingleFlowQueryDto.builder()
                .eqMinPackageId(queryVo.getId())
                .build();

        List<SingleFlow> singleFlowList = singleFlowBiz.queryList(querySingleFlowDto);

        if (CollUtil.isNotEmpty(singleFlowList)) {
            // 判断当前款是否已经排人机
            SingleFlow singleFlow = singleFlowList.get(0);

            long leaveNum = singleFlowList.stream().filter(vo -> !vo.getSingleFlowStatus()).count();

            if (leaveNum <= 0) {
                return RestResult.fail("当前包号信息已全部上架,请扫描下一包号!!!");
            }
        }

        // 2.根据菲票ID查询对应的裁片信息并生成单件流数据
        List<SingleFlowGetVo> singleFlowGetVoList = service.queryByIdAndSingleFlow(queryVo);

        // 3.初始化前端返回名称数据
        for (SingleFlowGetVo singleFlowGetVo : singleFlowGetVoList) {
            // 单件流状态(默认:0:未上架|1:已上架)
            if (singleFlowGetVo.getSingleFlowStatus()) {
                singleFlowGetVo.setSingleFlowStatusName("已上架");
            } else {
                singleFlowGetVo.setSingleFlowStatusName("未上架");
            }
        }

        // 4.返回单件流数据
        return RestResult.success(singleFlowGetVoList);
    }

    /**
     * 根据条件查询上架汇总数据
     *
     * @param queryVo 查询vo
     * @return 汇总上架数据
     */
    @PostMapping("/count")
    @Operation(summary = "根据条件查询上架汇总数据")
    public RestResult<SingleFlowCombGetVo> queryCutPiecePutOnCount(@RequestBody @Valid CutPiecePutOnQueryVo queryVo) {
        log.info("CutPiecePutOnController#querySingleFlowCount,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));

        // 1.根据菲票ID查询对应的裁片信息
        SingleFlowCombGetVo singleFlowCombGetVo = service.queryCutPiecePutOnCount(queryVo);

        // 2.返回对应的组装数据
        return RestResult.success(singleFlowCombGetVo);
    }

    /**
     * 衣架绑定并更新上架状态
     *
     * @param bindVo 绑定衣架VO
     * @return
     */
    @PutMapping("/bind")
    @Operation(summary = "衣架绑定并更新上架状态")
    public RestResult<String> bindCarrierAndPutOn(@RequestBody @Valid CutPiecePutOnBindVo bindVo) {
        log.info("CutPiecePutOnController#bindCarrierAndPutOn,请求参数信息为queryVo:{}", JsonUtils.toJsonString(bindVo));

        // 绑定衣架信息
        Boolean updateFlg = service.bindCarrierAndPutOn(bindVo);

        if (!updateFlg) {
            return RestResult.fail("更新失败");
        }

        // 根据绑定信息查询上裁的下一站信息是否满站
        Boolean nextFlag = service.nextStationIsFull(bindVo);

        if (!nextFlag) {
            return RestResult.fail("fullStation", "已满站");
        }

        return RestResult.success("更新成功");
    }

    /**
     * 根据菲票码生成单件流并返回信息
     *
     * @param queryVo 扫描vo
     * @return 菲票对应的单件流信息
     */
    @PostMapping("/generateByScanFP")
    @Operation(summary = "根据菲票码生成单件流并返回信息")
    public RestResult<CutPiecePutOnGetVo> generateByScanFP(@RequestBody @Valid CutPiecePutOnQueryVo queryVo) {
        // 产线ID和设备mac编码必须有一个存在
        if (StrUtil.isBlank(queryVo.getDeviceExternalCode()) && StrUtil.isBlank(queryVo.getLineId())) {
            return RestResult.fail("产线选择和设备MAC绑定必须有一个存在");
        }

        return RestResult.success(service.generateByScanFP(queryVo));
    }

    /**
     * 衣架自动绑定并更新上架状态
     *
     * @param bindVo 绑定衣架VO
     * @return
     */
    @PutMapping("/automaticBindAndQuery")
    @Operation(summary = "衣架自动绑定并更新上架状态")
    public RestResult<CutPiecePutOnCombGetVo> automaticBindAndQuery(@RequestBody @Valid CutPiecePutOnAutoBindVo bindVo) {
        log.info("CutPiecePutOnController#automaticBind,请求参数信息为queryVo:{}", JsonUtils.toJsonString(bindVo));

        // 1.绑定衣架信息
        Boolean updateFlg = service.autoBindCarrierAndPutOn(bindVo);

        if (!updateFlg) {
            return RestResult.fail("当前衣架号" + bindVo.getCarrierCode() + "绑定失败");
        }

        // 2.根据菲票查询对应的裁片信息
        CutPiecePutOnCombGetVo cutPiecePutOnCombGetVo = service.queryCutPiecePutOn(bindVo);

        // 3.返回对应的数据
        return RestResult.success(cutPiecePutOnCombGetVo);
    }

    /**
     * 根据产线ID查询挂片款式明细汇总
     *
     * @param sumVo 款式明细查询汇总
     * @return 挂片款式明细汇总
     */
    @PostMapping("/queryPutOnSumDetails")
    @Operation(summary = "根据产线ID查询挂片款式明细汇总")
    public RestResult<List<CutPiecePutOnGetVo>> queryPutOnSumDetails(@RequestBody @Valid CutPiecePutOnQuerySumVo sumVo) {
        if (StrUtil.isBlank(sumVo.getLineId()) && StrUtil.isBlank(sumVo.getDeviceExternalCode())) {
            return RestResult.fail("请先选择产线或绑定设备MAC后再查询");
        }

        List<CutPiecePutOnGetVo> cutPiecePutOnGetVos = service.queryPutOnSumDetails(sumVo);

        return RestResult.success(cutPiecePutOnGetVos);
    }
}
