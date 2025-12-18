package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowShowViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowToAddDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.hanger.biz.RankProcessFlowBiz;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankProcessFlowMapper;
import com.cnatii.mom.hanger.service.RankProcessFlowService;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowBatchPutVo;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowPostVo;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowPutVo;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowToPostVo;
import com.cnatii.mom.hanger.vo.output.RankProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.RankProcessFlowShowGetVo;
import com.cnatii.mom.hanger.vo.query.RankProcessFlowAsyncVo;
import com.cnatii.mom.hanger.vo.query.RankProcessFlowQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 人机排位工序流 前端控制器
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rankProcessFlow")
@Tag(name = "人机排位工序流")
public class RankProcessFlowController {

    private final RankProcessFlowBiz biz;
    private final RankProcessFlowService service;

    @Autowired(required = false)
    public RankProcessFlowController(RankProcessFlowBiz biz, RankProcessFlowService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 款式工序流保存接口
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/allSave")
    @Operation(summary = "人机排位工序流保存接口")
    public RestResult<String> allSave(@Valid @RequestBody RankProcessFlowToPostVo postVo) {
        log.info("ModelProcessLibController#allSave,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        RankProcessFlowToAddDto addDto = RankProcessFlowMapper.INSTANCE.postToVo2Dto(postVo);

        Boolean saveFlag = service.allSave(addDto);

        return saveFlag ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    /**
     * 加载人机排位工序流
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/queryRankProcessLibFlow")
    @Operation(summary = "加载人机排位工序流")
    public RestResult<List<RankProcessFlowShowGetVo>> queryProcessLibFlow(@RequestBody RankProcessFlowQueryVo queryVo) {
        log.info("RankProcessFlowController#queryProcessLibFlow,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));
        RankProcessFlowQueryDto rankProcessLibQueryDto = RankProcessFlowMapper.INSTANCE.queryVo2Dto(queryVo);

        List<RankProcessFlowShowViewDto> showViewDtoList = service.queryProcessLibFlow(rankProcessLibQueryDto);
        if (CollUtil.isEmpty(showViewDtoList)) {
            return RestResult.success(null);
        }
        List<RankProcessFlowShowGetVo> getVoList = RankProcessFlowMapper.INSTANCE.showView2ShowVo(showViewDtoList);

        return RestResult.success(getVoList);
    }


    /**
     * 分页查询人机排位工序流列表
     *
     * @param queryRankProcessFlowVo 查询人机排位工序流vo
     * @return 人机排位工序流列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询人机排位工序流列表")
    public RestResult<List<RankProcessFlowGetVo>> queryPage(@RequestBody @Valid RankProcessFlowQueryVo queryRankProcessFlowVo) {

        //1、信息转换处理
        RankProcessFlowQueryDto queryRankProcessFlowDto = RankProcessFlowMapper.INSTANCE.queryVo2Dto(queryRankProcessFlowVo);

        //2、查询处理
        PageInfo<RankProcessFlowViewDto> pageInfo = biz.queryRankProcessFlowPage(queryRankProcessFlowDto);

        List<RankProcessFlowGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankProcessFlowMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询人机排位工序流列表（不分页）
     *
     * @param queryRankProcessFlowVo 查询人机排位工序流vo
     * @return 人机排位工序流列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询人机排位工序流列表")
    public RestResult<List<RankProcessFlowGetVo>> queryList(@RequestBody @Valid RankProcessFlowQueryVo queryRankProcessFlowVo) {

        //1、信息转换处理
        RankProcessFlowQueryDto queryRankProcessFlowDto = RankProcessFlowMapper.INSTANCE.queryVo2Dto(queryRankProcessFlowVo);

        //2、查询处理
        List<RankProcessFlowViewDto> viewDtoList = service.queryList(queryRankProcessFlowDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankProcessFlowGetVo> getVoList = RankProcessFlowMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询人机排位工序流详情
     *
     * @param id 人机排位工序流ID
     * @return 人机排位工序流信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据人机排位工序流ID查询人机排位工序流详情")
    public RestResult<RankProcessFlowGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        RankProcessFlow viewRankProcessFlowDto = biz.queryById(id);
        if (viewRankProcessFlowDto == null) {
            return RestResult.success(null);
        }

        RankProcessFlowGetVo getRankProcessFlowVo = RankProcessFlowMapper.INSTANCE.entity2Vo(viewRankProcessFlowDto);
        return RestResult.success(getRankProcessFlowVo);
    }

    /**
     * 同步款式工序流到人机排位工序流
     *
     * @param requestVo vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/asyncFlow")
    @Operation(summary = "批量同步款式工序流到人机排位工序流")
    public RestResult<String> asyncFlow(@RequestBody @Valid RankProcessFlowAsyncVo requestVo) {
        log.info("ModelProcessLibController#asyncFlow,请求参数信息为postVo:{}", JSONUtil.toJsonStr(requestVo));
        Boolean asyncFlag = service.asyncFlow(requestVo);
        return asyncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }

    /**
     * 修改人机排位工序线内线外类型
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/changeLineType")
    @Operation(summary = "修改人机排位工序线内线外类型")
    @RepeatSubmit
    public RestResult<String> changeLineType(@RequestBody @Valid RankProcessFlowPutVo requestVo) {
        log.info("ModelProcessLibController#asyncFlow,请求参数信息为postVo:{}", JSONUtil.toJsonStr(requestVo));
        RankProcessFlowModifyDto modifyDto = RankProcessFlowMapper.INSTANCE.putVo2Dto(requestVo);
        Boolean changeFlag = service.changeLineType(modifyDto);
        return changeFlag ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }

    @PostMapping("/batchChangeLineType")
    @Operation(summary = "批量修改人机排位工序线内线外类型")
    @RepeatSubmit
    public RestResult<String> batchChangeLineType(@RequestBody @Valid RankProcessFlowPostVo postVo) {
        log.info("ModelProcessLibController#asyncFlow,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));
        RankProcessFlowAddDto rankProcessFlowAddDto = RankProcessFlowMapper.INSTANCE.postVo2Dto(postVo);
        Boolean changeFlag = service.batchChangeLineType(rankProcessFlowAddDto);
        return changeFlag ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }


    /**
     * 人机排位工序流导出
     *
     * @param requestVo 请求vo
     * @param response  回答
     */
    @PostMapping("/exportLineFlow")
    @Operation(summary = "人机排位工序流导出")
    public void exportLineFlow(@RequestBody RankProcessFlowQueryVo requestVo, HttpServletResponse response) {
        log.info("ModelProcessLibController#exportLineFlow,请求参数信息为postVo:{}", JSONUtil.toJsonStr(requestVo));
        RankProcessFlowQueryDto queryDto = RankProcessFlowMapper.INSTANCE.queryVo2Dto(requestVo);
        service.exportLineFlow(queryDto, response);
    }


    /**
     * 人机排位工序流导入
     *
     * @param file   文件
     * @param rankId 等级id
     */
    @PostMapping("/importLineFlow")
    @Operation(summary = "人机排位工序流导入")
    public RestResult<String> importLineFlow(@RequestParam("file") MultipartFile file, @RequestParam("rankId") String rankId) {
        log.info("ModelProcessLibController#exportLineFlow,请求参数信息为rankId:{}", rankId);
        Boolean importFlag = service.importLineFlow(file, rankId);
        return importFlag ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }

    /**
     * 修改人机排位工序流序号
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/changeLineFlowSort")
    @Operation(summary = "修改人机排位工序流序号")
    public RestResult<String> changeLineFlowSort(@RequestBody RankProcessFlowBatchPutVo putVo) {
        log.info("ModelProcessLibController#changeLineFlowSort,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));

        Boolean changeFlag = service.changeLineFlowSort(putVo.getRankId(), RankProcessFlowMapper.INSTANCE.putVoList2DtoList(putVo.getLineList()));
        return changeFlag ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }

    /**
     * 人机排位工序流主动同步款式工序流
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncRankProcessFlow")
    @Operation(summary = "人机排位工序流主动同步款式工序流")
    @RepeatSubmit
    public RestResult<String> syncRankProcessFlow(@RequestBody RankProcessFlowQueryVo queryVo) {
        service.syncRankProcessFlow(queryVo.getRankId());
        return RestResult.success("同步成功");
    }

    /**
     * 人机排位工序流修改回流标志
     *
     * @param putVo 输入vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/changeReFlow")
    @Operation(summary = "人机排位工序流修改回流标志")
    @RepeatSubmit
    public RestResult<String> changeReFlow(@RequestBody RankProcessFlowPutVo putVo) {
        log.info("ModelProcessLibController#syncRankProcessFlow,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(putVo));
        RankProcessFlowModifyDto modifyDto = RankProcessFlowMapper.INSTANCE.putVo2Dto(putVo);
        Boolean modifyFlag = service.changeReFlow(modifyDto);
        return modifyFlag ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }


    /**
     * 批量修改回流标志
     *
     * @param queryVo 输入vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/batchChangeReFlow")
    @Operation(summary = "批量修改回流标志")
    @RepeatSubmit
    public RestResult<String> batchChangeReFlow(@RequestBody RankProcessFlowQueryVo queryVo) {
        log.info("ModelProcessLibController#syncRankProcessFlow,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));
        RankProcessFlowQueryDto queryDto = RankProcessFlowMapper.INSTANCE.queryVo2Dto(queryVo);
        Boolean modifyFlag = service.batchChangeReFlow(queryDto);
        return modifyFlag ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }

    /**
     * 查询当前人机部件信息
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link RankProcessFlowGetVo }>
     */
    @PostMapping("/queryComponentList")
    @Operation(summary = "查询当前人机部件信息")
    public RestResult<List<RankProcessFlowGetVo>> queryComponentList(@RequestBody RankProcessFlowQueryVo queryVo){
        RankProcessFlowQueryDto queryDto = RankProcessFlowMapper.INSTANCE.queryVo2Dto(queryVo);
        List<RankProcessFlowViewDto> viewDtoList = service.queryComponentList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankProcessFlowGetVo> rankProcessFlowGetVos = RankProcessFlowMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(rankProcessFlowGetVos);
    }
}
