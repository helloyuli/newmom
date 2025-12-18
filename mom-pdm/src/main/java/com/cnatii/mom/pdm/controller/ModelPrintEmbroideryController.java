package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPrintEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelConfirmQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import com.cnatii.mom.pdm.biz.ModelConfirmBiz;
import com.cnatii.mom.pdm.biz.ModelPrintEmbroideryBiz;
import com.cnatii.mom.pdm.entity.ModelConfirm;
import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.cnatii.mom.pdm.mapper.ModelPrintEmbroideryMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelPrintEmbroideryService;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryCopyPostVo;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryPostVo;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryPutVo;
import com.cnatii.mom.pdm.vo.output.ModelPrintEmbroideryGetVo;
import com.cnatii.mom.pdm.vo.query.ModelPrintEmbroideryQueryVo;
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
 * 款式印绣花表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-print-embroidery")
@Tag(name = "款式印绣花表")
public class ModelPrintEmbroideryController {

    private final ModelPrintEmbroideryBiz biz;
    private final ModelPrintEmbroideryService service;
    private final ModelConfirmBiz modelConfirmBiz;


    @Autowired(required = false)
    public ModelPrintEmbroideryController(ModelPrintEmbroideryBiz biz, ModelPrintEmbroideryService service, ModelConfirmBiz modelConfirmBiz) {
        this.biz = biz;
        this.service = service;
        this.modelConfirmBiz = modelConfirmBiz;
    }


    /**
     * 生成款式印绣花表
     *
     * @param postModelPrintEmbroideryVo 生成款式印绣花表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式印绣花表")
    public RestResult<String> add(@RequestBody @Valid ModelPrintEmbroideryPostVo postModelPrintEmbroideryVo) {
        if (postModelPrintEmbroideryVo == null || StrUtil.isBlank(postModelPrintEmbroideryVo.getModelId())) {
            return RestResult.fail("请填写需要保存的印绣花数据");
        }

        //校验数据必填内容(印绣花编码|类型|部位代码|使用部位|印绣花厂)
        if (StrUtil.isBlank(postModelPrintEmbroideryVo.getPrintEmbroideryType())
                || StrUtil.isBlank(postModelPrintEmbroideryVo.getPartCode())
                || StrUtil.isBlank(postModelPrintEmbroideryVo.getCustomerName())
                || StrUtil.isBlank(postModelPrintEmbroideryVo.getPrintEmbroideryNo())
                || StrUtil.isBlank(postModelPrintEmbroideryVo.getUsePart())) {
            return RestResult.fail("印绣花新增(印绣花编码|类型|部位代码|使用部位|印绣花厂)必填!");
        }

        ModelPrintEmbroideryAddDto addDto = ModelPrintEmbroideryMapper.INSTANCE.postVo2Dto(postModelPrintEmbroideryVo);
        Boolean addFlg = service.add(addDto);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    @PostMapping("/copy")
    @Operation(summary = "复制印绣花")
    public RestResult<String> copy(@RequestBody @Valid ModelPrintEmbroideryCopyPostVo copyVo) {
        Boolean success = service.copy(copyVo);
        return success ? RestResult.success("复制成功") : RestResult.fail("复制失败");
    }

    /**
     * 更新款式印绣花表
     *
     * @param putModelPrintEmbroideryVo 更新款式印绣花表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式印绣花表")
    public RestResult<String> update(@RequestBody @Valid ModelPrintEmbroideryPutVo putModelPrintEmbroideryVo) {
        if (putModelPrintEmbroideryVo == null || StrUtil.isBlank(putModelPrintEmbroideryVo.getId())
                || StrUtil.isBlank(putModelPrintEmbroideryVo.getModelId())) {
            return RestResult.fail("请选择需要更新的印绣花数据");
        }

        //校验数据必填内容(印绣花编码|类型|部位代码|使用部位|供应商)
        if (StrUtil.isBlank(putModelPrintEmbroideryVo.getPrintEmbroideryType())
                || StrUtil.isBlank(putModelPrintEmbroideryVo.getPartCode())
                || StrUtil.isBlank(putModelPrintEmbroideryVo.getCustomerName())
                || StrUtil.isBlank(putModelPrintEmbroideryVo.getPrintEmbroideryNo())
                || StrUtil.isBlank(putModelPrintEmbroideryVo.getUsePart())) {
            return RestResult.fail("印绣花更新(印绣花编码|类型|部位代码|使用部位|印绣花厂)必填!");
        }

        ModelPrintEmbroideryModifyDto modifyDto = ModelPrintEmbroideryMapper.INSTANCE.putVo2Dto(putModelPrintEmbroideryVo);
        Boolean updateFlg = service.update(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式印绣花表
     *
     * @param id 款式印绣花表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式印绣花表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式印绣花表列表
     *
     * @param queryModelPrintEmbroideryVo 查询款式印绣花表vo
     * @return 款式印绣花表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式印绣花表列表")
    public RestResult<List<ModelPrintEmbroideryGetVo>> queryPage(@RequestBody @Valid ModelPrintEmbroideryQueryVo queryModelPrintEmbroideryVo) {

        //1、信息转换处理
        ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto = ModelPrintEmbroideryMapper.INSTANCE.queryVo2Dto(queryModelPrintEmbroideryVo);

        //2、查询处理
        PageInfo<ModelPrintEmbroideryViewDto> pageInfo = biz.queryModelPrintEmbroideryPage(queryModelPrintEmbroideryDto);

        List<ModelPrintEmbroideryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelPrintEmbroideryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        getVoList.forEach(f -> f.setKey(f.getId()));

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        //查询确认人信息
        List<TotalVO> totalList = new ArrayList<>(1);
        ModelConfirmQueryDto confirmQueryDto = ModelConfirmQueryDto.builder().modelId(queryModelPrintEmbroideryVo.getModelId()).build();
        confirmQueryDto.setSortColumn("-CreateTime");
        ModelConfirm modelConfirm = modelConfirmBiz.queryByModel(confirmQueryDto);
        if (ObjectUtil.isNotEmpty(modelConfirm)) {
            totalList.add(TotalVO.builder()
                    .title(modelConfirm.getCreateName())
                    .number(CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, modelConfirm.getCreateTime()))
                    .build());
        }

        return RestResult.success(getVoList, page, totalList);
    }

    @PostMapping("/queryList")
    @Operation(summary = "根据条件款式印绣花表列表")
    public RestResult<List<ModelPrintEmbroideryGetVo>> queryList(@RequestBody @Valid ModelPrintEmbroideryQueryVo queryModelPrintEmbroideryVo) {

        //1、信息转换处理
        ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto = ModelPrintEmbroideryMapper.INSTANCE.queryVo2Dto(queryModelPrintEmbroideryVo);

        //2、查询处理
        List<ModelPrintEmbroidery> viewDtoList = biz.queryList(queryModelPrintEmbroideryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelPrintEmbroideryGetVo> getVoList = ModelPrintEmbroideryMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    @PostMapping("/batchSaveOrUpdate")
    @Operation(summary = "批量保存款式印绣花表")
    public RestResult<String> batchSaveOrUpdate(@RequestBody @Valid ModelPrintEmbroideryPostVo postVo) {

        // 1、新增处理
//        List<ModelPrintEmbroideryAddDto> addDtoList = ModelPrintEmbroideryMapper.INSTANCE.postVoList2Dto(postVoList);

        Boolean addFlg = service.batchSaveOrUpdate(postVo.getTableData());

        return addFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @PostMapping("/import")
    @Operation(summary = "款式印绣花导入")
    public RestResult<String> importPrintEmbroidery(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId) {
        Boolean importFlg = service.importPrintEmbroidery(file, modelId);
        return importFlg ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }

    @PostMapping("/exportXls")
    @Operation(summary = "款式印绣花导出")
    public void exportXls(HttpServletResponse response, @RequestBody @Valid ModelPrintEmbroideryQueryVo queryVo) {
        ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto = ModelPrintEmbroideryMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportXls(response, queryModelPrintEmbroideryDto);
    }

    @PostMapping("/compareList")
    @Operation(summary = "根据条件款式印绣花表列表")
    public RestResult<String> compareList(@RequestBody @Valid ModelPrintEmbroideryQueryVo queryModelPrintEmbroideryVo) {

        //1、信息转换处理
        ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto = ModelPrintEmbroideryMapper.INSTANCE.queryVo2Dto(queryModelPrintEmbroideryVo);

        //2、查询处理
        List<ModelPrintEmbroidery> viewDtoList = biz.queryList(queryModelPrintEmbroideryDto);
        Boolean embroidery = service.compareEmbroidery(viewDtoList, queryModelPrintEmbroideryDto);

        return embroidery ? RestResult.success("更新成功") : RestResult.fail("印绣花数据无变化，无需更新。");
    }



    /**
     *  下达任务生成绣印花任务
     *
     * @param putVo 修改参数
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/releaseTask")
    @Operation(summary = "下达任务生成绣印花任务")
    public RestResult<String> releaseTask(@RequestBody @Valid ModelPrintEmbroideryPutVo putVo) {
        // 1、信息转换处理
        ModelPrintEmbroideryModifyDto modifyDto = ModelPrintEmbroideryMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.releaseTask(modifyDto);

        return updateFlg ? RestResult.success("下达成功") : RestResult.fail("下达失败");
    }




}
