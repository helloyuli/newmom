package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ProcessRouteAddDto;
import com.cnatii.mom.common.product.dto.query.ProcessRouteQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcessRouteViewDto;
import com.cnatii.mom.product.biz.ProcessRouteBiz;
import com.cnatii.mom.product.entity.ProcessRoute;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ProcessRouteMapper;
import com.cnatii.mom.product.service.ProcessRouteService;
import com.cnatii.mom.product.vo.input.ProcessRouteDelVo;
import com.cnatii.mom.product.vo.input.ProcessRoutePostVo;
import com.cnatii.mom.product.vo.output.ProcessRouteGetVo;
import com.cnatii.mom.product.vo.query.ProcessRouteQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
 * 工艺路线表 前端控制器
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/process-route")
@Tag(name = "工艺路线表")
public class ProcessRouteController {

    private final ProcessRouteBiz biz;
    private final ProcessRouteService service;

    @Autowired(required = false)
    public ProcessRouteController(ProcessRouteBiz biz, ProcessRouteService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 批量生成工艺路线
     *
     * @param param 参数
     * @return 新增结果
     */
    @PostMapping("/batchAddOrUpdate")
    @Operation(summary = "批量生成工艺路线")
    public RestResult<String> batchAddOrUpdate(@RequestBody String param) {

        Boolean addFlg = service.batchAddOrUpdate(param);

        return addFlg ? RestResult.success("更新成功") : RestResult.fail("批量更新失败");
    }


    /**
     * 新增or更新单个工艺路线
     *
     * @param processRoutePostVo 更新工艺路线表vo
     * @return 更新结果
     */
    @PostMapping("/addOrUpdate")
    @Operation(summary = "新增or更新单个工艺路线")
    public RestResult<String> addOrUpdate(@RequestBody @Valid ProcessRoutePostVo processRoutePostVo) {
        // 1.信息转换
        ProcessRouteAddDto processRouteAddDto = ProcessRouteMapper.INSTANCE.postVo2Dto(processRoutePostVo);
        // 新增和修改处理
        Boolean updateFlg = service.addOrUpdate(processRouteAddDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除工艺路线表
     *
     * @param id 工艺路线表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除工艺路线表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 批量删除工艺路线表
     *
     * @param delVo 工艺路线表Id
     * @return 删除结果
     */
    @PostMapping("/batchDelete")
    @Operation(summary = "批量删除工艺路线表")
    public RestResult<String> batchDelete(@RequestBody ProcessRouteDelVo delVo) {
        if (delVo == null || CollUtil.isEmpty(delVo.getIdList())) {
            return RestResult.fail("请选择需要删除的数据");
        }

        Boolean deleteFlg = service.batchDelete(delVo.getIdList());
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询工艺路线表列表
     *
     * @param queryProcessRouteVo 查询工艺路线表vo
     * @return 工艺路线表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工艺路线表列表")
    public RestResult<List<ProcessRouteGetVo>> queryPage(@RequestBody @Valid ProcessRouteQueryVo queryProcessRouteVo) {

        //1、信息转换处理
        ProcessRouteQueryDto queryProcessRouteDto = ProcessRouteMapper.INSTANCE.queryVo2Dto(queryProcessRouteVo);

        //2、查询处理
        PageInfo<ProcessRouteViewDto> pageInfo = biz.queryProcessRoutePage(queryProcessRouteDto);

        List<ProcessRouteGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProcessRouteMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询工艺路线表列表（不分页）
     *
     * @param queryProcessRouteVo 查询工艺路线表vo
     * @return 工艺路线表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工艺路线表列表")
    public RestResult<List<ProcessRouteGetVo>> queryList(@RequestBody @Valid ProcessRouteQueryVo queryProcessRouteVo) {

        //1、信息转换处理
        ProcessRouteQueryDto queryProcessRouteDto = ProcessRouteMapper.INSTANCE.queryVo2Dto(queryProcessRouteVo);

        //2、查询处理
        List<ProcessRoute> viewDtoList = biz.queryList(queryProcessRouteDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessRouteGetVo> getVoList = ProcessRouteMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询工艺路线表详情
     *
     * @param id 工艺路线表ID
     * @return 工艺路线表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工艺路线表ID查询工艺路线表详情")
    public RestResult<ProcessRouteGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ProcessRoute viewProcessRouteDto = biz.queryById(id);
        if (viewProcessRouteDto == null) {
            return RestResult.success(null);
        }

        ProcessRouteGetVo getProcessRouteVo = ProcessRouteMapper.INSTANCE.entity2Vo(viewProcessRouteDto);
        return RestResult.success(getProcessRouteVo);
    }


    /**
     * 根据控制码查询下拉选项
     *
     * @param queryVo 查询dto
     * @return {@link RestResult }<{@link ObjectNode }>
     */
    @PostMapping("/optionsControlCode")
    @Operation(summary = "根据控制码查询下拉选项")
    public RestResult<ObjectNode> queryOptionsControlCode(@RequestBody @Valid ProcessRouteQueryVo queryVo) {
        // 信息转换
        ProcessRouteQueryDto queryDto = ProcessRouteMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.optionsControlCode(queryDto));
    }


    /**
     * 根据款式和货号查询工艺路线表详情
     *
     * @param queryVo 工艺路线表
     * @return 工艺路线表信息
     * @Author dsj
     */
    @PostMapping("/queryDetailsByTypeAndArticle")
    @Operation(summary = "根据款式和货号查询工艺路线表详情")
    public RestResult<List<ProcessRouteGetVo>> queryByTypeAndArticle(@RequestBody @Valid ProcessRouteQueryVo queryVo) {
        if (queryVo == null || StrUtil.isBlank(queryVo.getModelId()) || StrUtil.isBlank(queryVo.getArticleNo())) {
            return RestResult.fail("款式ID和货号不可为空");
        }
        
        // 信息转换
        ProcessRouteQueryDto routeQueryDto = ProcessRouteMapper.INSTANCE.queryVo2Dto(queryVo);

        List<ProcessRouteViewDto> processRouteViewVos = service.queryDetailsByTypeAndArticle(routeQueryDto);
        if (CollUtil.isEmpty(processRouteViewVos)) {
            return RestResult.success(null);
        }

        return RestResult.success(ProcessRouteMapper.INSTANCE.viewDtoList2Vo(processRouteViewVos));
    }

    /**
     * excel模板导入-->款维度导入
     *
     * @param
     * @return excel模板导入
     * @Author dsj
     */
    @PostMapping("/importExcel")
    @Operation(summary = "excel模板导入-->款维度导入")
    public RestResult<String> importExcel(@RequestParam("file") MultipartFile file,
                                          @RequestParam("modelId") String modelId) {
        Boolean importExcel = service.importExcel(file, modelId);
        return importExcel ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }



    /**
     * excel模板导入
     *
     * @param
     * @return excel模板导入
     * @Author dsj
     */
    @PostMapping("/batchImportExcel")
    @Operation(summary = "excel批量模板导入")
    public RestResult<String> batchImportExcel(@RequestParam("file") MultipartFile file) {
        Boolean importExcel =  service.batchImportExcel(file);

        return importExcel ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


    /**
     * 推送款式工艺路线
     *
     * @param queryVo 查询工艺路线表vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/pushProcessRout")
    public RestResult<String> pushProcessRout(@RequestBody @Valid ProcessRouteQueryVo queryVo) {
        // 1、信息转换处理
        ProcessRouteQueryDto queryProcessRouteDto = ProcessRouteMapper.INSTANCE.queryVo2Dto(queryVo);

        Boolean pushProcessRout = service.pushProcessRout(queryProcessRouteDto);

        return pushProcessRout ? RestResult.success("推送成功") : RestResult.fail("推送失败");
    }

}
