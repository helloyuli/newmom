package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.BundlePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.BundlePriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.BundlePriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.BundlePriceMaintainViewDto;
import com.cnatii.mom.report.biz.BundlePriceMaintainBiz;
import com.cnatii.mom.report.entity.BundlePriceMaintain;
import com.cnatii.mom.report.mapper.BundlePriceMaintainMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.BundlePriceMaintainService;
import com.cnatii.mom.report.vo.input.BundlePriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.BundlePriceMaintainPutVo;
import com.cnatii.mom.report.vo.output.BundlePriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.BundlePriceMaintainQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 车捆条单价维护表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/bundle-price-maintain")
@Tag(name = "车捆条单价维护表")
public class BundlePriceMaintainController {

    @Resource
    private BundlePriceMaintainBiz biz;

    @Resource
    private BundlePriceMaintainService service;


    /**
     * 生成车捆条单价维护表
     *
     * @param postBundlePriceMaintainVo 生成车捆条单价维护表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增车捆条单价维护表")
    public RestResult<String> add(@RequestBody @Valid BundlePriceMaintainPostVo postBundlePriceMaintainVo) {

        // 1、新增处理
        BundlePriceMaintainAddDto addDto = BundlePriceMaintainMapper.INSTANCE.postVo2Dto(postBundlePriceMaintainVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新车捆条单价维护表
     *
     * @param putBundlePriceMaintainVo 更新车捆条单价维护表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新车捆条单价维护表")
    public RestResult<String> update(@RequestBody @Valid BundlePriceMaintainPutVo putBundlePriceMaintainVo) {

        // 1、更新处理
        BundlePriceMaintainModifyDto modifyDto = BundlePriceMaintainMapper.INSTANCE.putVo2Dto(putBundlePriceMaintainVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除车捆条单价维护表
     *
     * @param id 车捆条单价维护表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除车捆条单价维护表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询车捆条单价维护表列表
     *
     * @param queryBundlePriceMaintainVo 查询车捆条单价维护表vo
     * @return 车捆条单价维护表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询车捆条单价维护表列表")
    public RestResult<List<BundlePriceMaintainGetVo>> queryPage(@RequestBody @Valid BundlePriceMaintainQueryVo queryBundlePriceMaintainVo) {

        //1、信息转换处理
        BundlePriceMaintainQueryDto queryBundlePriceMaintainDto = BundlePriceMaintainMapper.INSTANCE.queryVo2Dto(queryBundlePriceMaintainVo);

        //2、查询处理
        PageInfo<BundlePriceMaintainViewDto> pageInfo = biz.queryBundlePriceMaintainPage(queryBundlePriceMaintainDto);

        List<BundlePriceMaintainGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BundlePriceMaintainMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询车捆条单价维护表列表（不分页）
     *
     * @param queryBundlePriceMaintainVo 查询车捆条单价维护表vo
     * @return 车捆条单价维护表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询车捆条单价维护表列表")
    public RestResult<List<BundlePriceMaintainGetVo>> queryList(@RequestBody @Valid BundlePriceMaintainQueryVo queryBundlePriceMaintainVo) {

        //1、信息转换处理
        BundlePriceMaintainQueryDto queryBundlePriceMaintainDto = BundlePriceMaintainMapper.INSTANCE.queryVo2Dto(queryBundlePriceMaintainVo);

        //2、查询处理
        List<BundlePriceMaintain> viewDtoList = biz.queryList(queryBundlePriceMaintainDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<BundlePriceMaintainGetVo> getVoList = BundlePriceMaintainMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询车捆条单价维护表详情
     *
     * @param id 车捆条单价维护表ID
     * @return 车捆条单价维护表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据车捆条单价维护表ID查询车捆条单价维护表详情")
    public RestResult<BundlePriceMaintainGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        BundlePriceMaintain viewBundlePriceMaintainDto = biz.queryById(id);
        if (viewBundlePriceMaintainDto == null) {
            return RestResult.success(null);
        }

        BundlePriceMaintainGetVo getBundlePriceMaintainVo = BundlePriceMaintainMapper.INSTANCE.entity2Vo(viewBundlePriceMaintainDto);
        return RestResult.success(getBundlePriceMaintainVo);
    }

    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入表格")
    public RestResult<String> importExcel(@RequestPart("file")MultipartFile file){
        service.importExcel(file);
        return RestResult.success("导入成功");
    }


    @PostMapping("/exportExcel")
    @Operation(summary = "导出表格")
    public void exportExcel(@RequestBody BundlePriceMaintainQueryVo queryVo, HttpServletResponse response) {
        BundlePriceMaintainQueryDto queryDto = BundlePriceMaintainMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcel(queryDto, response);
    }

}
