package com.cnatii.mom.crop.controller.pubApp;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.InspectAddDto;
import com.cnatii.mom.common.crop.dto.query.InspectQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.crop.biz.InspectBiz;
import com.cnatii.mom.crop.mapper.InspectMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.InspectService;
import com.cnatii.mom.crop.vo.input.InspectPostVo;
import com.cnatii.mom.crop.vo.input.InspectUpdateVo;
import com.cnatii.mom.crop.vo.output.InspectGetVo;
import com.cnatii.mom.crop.vo.output.QualityTestTypeGetVo;
import com.cnatii.mom.crop.vo.query.InspectQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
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
 * 裁剪检验 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/inspect")
@Tag(name = "APP-裁剪检验")
public class OutInspectController {

    private final InspectBiz biz;
    @Resource
    private InspectService inspectService;

    @Autowired(required = false)
    public OutInspectController(InspectBiz biz) {
        this.biz = biz;
    }


    /**
     * APP-裁片部位下工段
     *
     * @param instructFormPrintId 包次主键
     * @return 新增结果
     */
    @PostMapping({"/queryPartWorkshop/{instructFormPrintId}"})
    @Operation(summary = "APP-裁片部位下工段")
    public RestResult<List<QualityTestTypeGetVo>> queryPartWorkshop(@PathVariable String instructFormPrintId) {
        log.info("OutInspectController#queryPartWorkshop,请求参数信息为instructFormPrintId:{}", instructFormPrintId);

        return inspectService.queryPartWorkshop(instructFormPrintId);
    }


    /**
     * 生成裁剪检验
     *
     * @param postInspectVo 生成裁剪检验vo
     * @return 新增结果
     */
    @PostMapping({"/create"})
    @Operation(summary = "APP-印绣花检验or裁片检验")
    @RepeatSubmit
    public RestResult<String> add(@RequestBody @Valid InspectPostVo postInspectVo) {
        // 1裁片检验,2印绣花检验，裁片检验工段不能为空
        if (1 == postInspectVo.getType() && StrUtil.isBlank(postInspectVo.getWorkshopId())) {
            return RestResult.fail("工段不能为空");
        }

        // 1、新增处理
        InspectAddDto addDto = InspectMapper.INSTANCE.postVo2Dto(postInspectVo);

        Boolean addFlg = inspectService.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping({"/create/batch"})
    @Operation(summary = "APP-印绣花检验or裁片检验-批量提交")
    @RepeatSubmit
    public RestResult<String> addBatch(@RequestBody @Valid InspectPostVo postInspectVo) {

        // 1、新增处理
        InspectAddDto addDto = InspectMapper.INSTANCE.postVo2Dto(postInspectVo);

        Boolean addFlg = inspectService.addBatch(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁剪检验
     *
     * @param vo 更新裁剪检验vo
     * @return 更新结果
     */
    @PutMapping({"/update"})
    @Operation(summary = "APP-确定换片")
    public RestResult<String> update(@RequestBody @Valid InspectUpdateVo vo) {

        Boolean updateFlg = inspectService.updateStatus(vo.getIdList());

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 分页查询裁剪检验列表
     *
     * @param queryInspectVo 查询裁剪检验vo
     * @return 裁剪检验列表
     */
    @PostMapping({"/page"})
    @Operation(summary = "APP-换片查询")
    public RestResult<List<InspectGetVo>> queryPage(@RequestBody @Valid InspectQueryVo queryInspectVo) {

        //1、信息转换处理
        InspectQueryDto queryInspectDto = InspectMapper.INSTANCE.queryVo2Dto(queryInspectVo);

        //3、查询处理
        PageInfo<InspectViewDto> pageInfo = inspectService.queryInspectPage(queryInspectDto);

        List<InspectGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InspectMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
