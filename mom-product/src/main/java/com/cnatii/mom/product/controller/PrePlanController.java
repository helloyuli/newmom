package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.product.PrePlanConfType;
import com.cnatii.mom.common.product.dto.add.PrePlanAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfQueryDto;
import com.cnatii.mom.common.product.dto.query.PrePlanQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanBomViewDto;
import com.cnatii.mom.common.product.dto.view.PrePlanViewDto;
import com.cnatii.mom.product.biz.PrePlanBiz;
import com.cnatii.mom.product.biz.PrePlanConfBiz;
import com.cnatii.mom.product.entity.PrePlan;
import com.cnatii.mom.product.entity.PrePlanConf;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanMapper;
import com.cnatii.mom.product.service.PrePlanService;
import com.cnatii.mom.product.vo.input.PrePlanPostVo;
import com.cnatii.mom.product.vo.input.PrePlanPutVo;
import com.cnatii.mom.product.vo.output.PrePlanGetVo;
import com.cnatii.mom.product.vo.query.PrePlanQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 产前计划 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan")
@RequiredArgsConstructor
@Tag(name = "产前计划")
public class PrePlanController {

    private final PrePlanBiz biz;
    private final PrePlanService service;
    private final PrePlanConfBiz prePlanConfBiz;


    /**
     * 生成产前计划
     *
     * @param postPrePlanVo 生成产前计划vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前计划")
    public RestResult<String> add(@RequestBody @Valid PrePlanPostVo postPrePlanVo) {

        // 1、新增处理
        PrePlanAddDto addDto = PrePlanMapper.INSTANCE.postVo2Dto(postPrePlanVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前计划
     *
     * @param putPrePlanVo 更新产前计划vo
     * @return 更新结果
     */
    @PostMapping("/addOrUpdatePrePlan")
    @Operation(summary = "更新产前计划及尺码Bom相关数据")
    public RestResult<String> addOrUpdatePrePlan(@RequestBody @Valid PrePlanPutVo putPrePlanVo) {

        // 1、更新处理
        PrePlanModifyDto modifyDto = PrePlanMapper.INSTANCE.putVo2Dto(putPrePlanVo);

        Boolean updateFlg = service.addOrUpdatePrePlan(modifyDto);

        return updateFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 下发
     *
     * @param putPrePlanVo 制定预先计划
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/dispatch")
    @Operation(summary = "产前计划下发")
    public RestResult<String> dispatch(@RequestBody PrePlanPutVo putPrePlanVo){
        PrePlanModifyDto modifyDto = PrePlanMapper.INSTANCE.putVo2Dto(putPrePlanVo);
        service.dispatch(modifyDto);
        return RestResult.success("下发成功");
    }


    /**
     * 删除产前计划
     *
     * @param id 产前计划Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前计划")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前计划列表
     *
     * @param queryPrePlanVo 查询产前计划vo
     * @return 产前计划列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前计划列表")
    public RestResult<List<PrePlanGetVo>> queryPage(@RequestBody @Valid PrePlanQueryVo queryPrePlanVo) {

        //1、信息转换处理
        PrePlanQueryDto queryPrePlanDto = PrePlanMapper.INSTANCE.queryVo2Dto(queryPrePlanVo);

        //2、查询处理
        PageInfo<PrePlanViewDto> pageInfo = service.queryPrePlanPage(queryPrePlanDto);

        List<PrePlanGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前计划列表（不分页）
     *
     * @param queryPrePlanVo 查询产前计划vo
     * @return 产前计划列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前计划列表")
    public RestResult<List<PrePlanGetVo>> queryList(@RequestBody @Valid PrePlanQueryVo queryPrePlanVo) {

        //1、信息转换处理
        PrePlanQueryDto queryPrePlanDto = PrePlanMapper.INSTANCE.queryVo2Dto(queryPrePlanVo);

        //2、查询处理
        List<PrePlanViewDto> viewDtoList = service.queryList(queryPrePlanDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanGetVo> getVoList = PrePlanMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前计划详情
     *
     * @param id 产前计划ID
     * @return 产前计划信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前计划ID查询产前计划详情")
    public RestResult<PrePlanGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlan viewPrePlanDto = biz.queryById(id);
        if (viewPrePlanDto == null) {
            return RestResult.success(null);
        }

        PrePlanGetVo getPrePlanVo = PrePlanMapper.INSTANCE.entity2Vo(viewPrePlanDto);
        return RestResult.success(getPrePlanVo);
    }


    /**
     * 根据款式id或 产前计划id 统一获取 款式尺码,bom,印绣花,计划配置
     */
    @PostMapping("/combinationQueryList")
    @Operation(summary = "查询产前计划相关表数据")
    public RestResult<PrePlanGetVo> combinationQueryList(@RequestBody @Valid PrePlanQueryVo queryPrePlanVo) {

        //1、信息转换处理
        PrePlanQueryDto queryPrePlanDto = PrePlanMapper.INSTANCE.queryVo2Dto(queryPrePlanVo);

        //2、查询处理
        PrePlanViewDto prePlanViewDto = service.combinationQueryList(queryPrePlanDto);

        PrePlanGetVo prePlanGetVo = new PrePlanGetVo();
        if (prePlanViewDto != null) {
            prePlanGetVo = PrePlanMapper.INSTANCE.viewDto2Vo(prePlanViewDto);
        }
        return RestResult.success(prePlanGetVo);
    }


    /**
     * 产前计划进度图
     *
     * @param id 身份证件
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/10/16 19:53:25
     */
    @GetMapping("/prePlanProgressChart/{id}")
    @Operation(summary = "产前计划进度图")
    public RestResult<Object> prePlanProgressChart(@PathVariable String id) {
        return RestResult.success(service.prePlanProgressChart(id));
    }



    /**
     * 发货单主表信息通过excel批量导入
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "产前计划-Bom导入")
    public RestResult<List<PrePlanBomViewDto>> importExcel(@Valid @RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId) {
        return RestResult.success(service.importExcel(file,modelId));
    }

    /**
     * 产前计划-同步bom
     *
     * @param queryPrePlanVo 产前计划信息
     * @return {@link List }<{@link PrePlanBomViewDto }>
     * @author lifuhao
     * @date 2024/10/21 18:55:04
     */
    @PostMapping("/sysModelBom")
    @Operation(summary = "产前计划-同步Bom")
    public RestResult<List<PrePlanBomViewDto>> sysModelBom(@RequestBody @Valid PrePlanQueryVo queryPrePlanVo) {
        return RestResult.success(service.sysModelBom(queryPrePlanVo.getModelId()));
    }


    /**
     * 产前计划-Bom导出
     *
     * @param queryPrePlanVo 请求 参数
     * @param response 响应
     */
    @PostMapping("/prePlanModelBomExport")
    @Operation(summary = "产前计划-Bom导出")
    public void prePlanModelBomExport(@RequestBody @Valid PrePlanQueryVo queryPrePlanVo, HttpServletResponse response) {
        service.prePlanModelBomExport(queryPrePlanVo.getParams(), response);
    }

    /**
     * 修复历史记录
     *
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/fixHistory")
    @Operation(summary = "修复历史数据")
    public RestResult<String> fixHistory(){
        List<PrePlanConf> confList = prePlanConfBiz.queryList(PrePlanConfQueryDto.builder()
                .nonProcessFlag(BooleanEnum.YES.getIntCode()).build());
        List<PrePlanConf> updateList = new ArrayList<>();
        if (CollUtil.isNotEmpty(confList)) {
            confList.stream().collect(Collectors.groupingBy(PrePlanConf::getProcessCode)).forEach((processCode, tmpList)->{
                PrePlanConfType enumByCode = PrePlanConfType.getEnumByCode(processCode);
                for (PrePlanConf prePlanConf : tmpList) {
                    if (enumByCode != null) {
                        prePlanConf.setProcessType(enumByCode.getType());
                        updateList.add(prePlanConf);
                    }
                }
            });
        }
        if (CollUtil.isNotEmpty(updateList)) {
            prePlanConfBiz.updateBatchById(updateList);
        }
        return RestResult.success("修复成功");
    }

}
