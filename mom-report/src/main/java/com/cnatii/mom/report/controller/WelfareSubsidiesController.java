package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.query.AccountingDetailQueryDto;
import com.cnatii.mom.report.biz.WelfareSubsidiesBiz;
import com.cnatii.mom.common.report.dto.add.WelfareSubsidiesAddDto;
import com.cnatii.mom.common.report.dto.modify.WelfareSubsidiesModifyDto;
import com.cnatii.mom.common.report.dto.query.WelfareSubsidiesQueryDto;
import com.cnatii.mom.common.report.dto.view.WelfareSubsidiesViewDto;
import com.cnatii.mom.report.entity.WelfareSubsidies;
import com.cnatii.mom.report.mapper.AccountingDetailMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.WelfareSubsidiesMapper;
import com.cnatii.mom.report.service.WelfareSubsidiesService;
import com.cnatii.mom.report.vo.input.WelfareSubsidiesPostVo;
import com.cnatii.mom.report.vo.input.WelfareSubsidiesPutVo;
import com.cnatii.mom.report.vo.output.WelfareSubsidiesGetVo;
import com.cnatii.mom.report.vo.query.AccountingDetailQueryVo;
import com.cnatii.mom.report.vo.query.WelfareSubsidiesQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 固定薪及非福利性补贴 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/welfare-subsidies")
@RequiredArgsConstructor
@Tag(name = "固定薪及非福利性补贴")
public class WelfareSubsidiesController {

    private final WelfareSubsidiesBiz biz;
    private final WelfareSubsidiesService service;

    /**
     * 生成固定薪及非福利性补贴
     *
     * @param postWelfareSubsidiesVo 生成固定薪及非福利性补贴vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增固定薪及非福利性补贴")
    public RestResult<String> add(@RequestBody @Valid WelfareSubsidiesPostVo postWelfareSubsidiesVo) {

        // 1、新增处理
        WelfareSubsidiesAddDto addDto = WelfareSubsidiesMapper.INSTANCE.postVo2Dto(postWelfareSubsidiesVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新固定薪及非福利性补贴
     *
     * @param putWelfareSubsidiesVo 更新固定薪及非福利性补贴vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新固定薪及非福利性补贴")
    public RestResult<String> update(@RequestBody @Valid WelfareSubsidiesPutVo putWelfareSubsidiesVo) {

        // 1、更新处理
        WelfareSubsidiesModifyDto modifyDto = WelfareSubsidiesMapper.INSTANCE.putVo2Dto(putWelfareSubsidiesVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除固定薪及非福利性补贴
     *
     * @param id 固定薪及非福利性补贴Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除固定薪及非福利性补贴")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询固定薪及非福利性补贴列表
     *
     * @param queryWelfareSubsidiesVo 查询固定薪及非福利性补贴vo
     * @return 固定薪及非福利性补贴列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询固定薪及非福利性补贴列表")
    public RestResult<List<WelfareSubsidiesGetVo>> queryPage(@RequestBody @Valid WelfareSubsidiesQueryVo queryWelfareSubsidiesVo) {

        //1、信息转换处理
        WelfareSubsidiesQueryDto queryWelfareSubsidiesDto = WelfareSubsidiesMapper.INSTANCE.queryVo2Dto(queryWelfareSubsidiesVo);

        //2、查询处理
        PageInfo<WelfareSubsidiesViewDto> pageInfo = biz.queryWelfareSubsidiesPage(queryWelfareSubsidiesDto);

        List<WelfareSubsidiesGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WelfareSubsidiesMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询固定薪及非福利性补贴列表（不分页）
     *
     * @param queryWelfareSubsidiesVo 查询固定薪及非福利性补贴vo
     * @return 固定薪及非福利性补贴列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询固定薪及非福利性补贴列表")
    public RestResult<List<WelfareSubsidiesGetVo>> queryList(@RequestBody @Valid WelfareSubsidiesQueryVo queryWelfareSubsidiesVo) {

        //1、信息转换处理
        WelfareSubsidiesQueryDto queryWelfareSubsidiesDto = WelfareSubsidiesMapper.INSTANCE.queryVo2Dto(queryWelfareSubsidiesVo);

        //2、查询处理
        List<WelfareSubsidies> viewDtoList = biz.queryList(queryWelfareSubsidiesDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WelfareSubsidiesGetVo> getVoList = WelfareSubsidiesMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询固定薪及非福利性补贴详情
     *
     * @param id 固定薪及非福利性补贴ID
     * @return 固定薪及非福利性补贴信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据固定薪及非福利性补贴ID查询固定薪及非福利性补贴详情")
    public RestResult<WelfareSubsidiesGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WelfareSubsidies viewWelfareSubsidiesDto = biz.queryById(id);
        if (viewWelfareSubsidiesDto == null) {
            return RestResult.success(null);
        }

        WelfareSubsidiesGetVo getWelfareSubsidiesVo = WelfareSubsidiesMapper.INSTANCE.entity2Vo(viewWelfareSubsidiesDto);
        return RestResult.success(getWelfareSubsidiesVo);
    }


    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入表格")
    public RestResult<String> importExcel(@RequestParam("month") String month, @RequestPart("file") MultipartFile file) {
        service.importExcel(month,file);
        return RestResult.success("导入成功");
    }

    /**
     * 导出excel
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "导出excel")
    public void exportExcel(WelfareSubsidiesQueryVo queryVo, HttpServletResponse response) {
        WelfareSubsidiesQueryDto queryDto = WelfareSubsidiesMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcel(queryDto, response);
    }



}
