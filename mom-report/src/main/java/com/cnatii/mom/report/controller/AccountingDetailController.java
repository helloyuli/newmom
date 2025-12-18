package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.AccountingDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.AccountingDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.AccountingDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.AccountingDetailViewDto;
import com.cnatii.mom.report.biz.AccountingDetailBiz;
import com.cnatii.mom.report.entity.AccountingDetail;
import com.cnatii.mom.report.mapper.AccountingDetailMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.AccountingDetailService;
import com.cnatii.mom.report.vo.input.AccountingDetailPostVo;
import com.cnatii.mom.report.vo.input.AccountingDetailPutVo;
import com.cnatii.mom.report.vo.output.AccountingDetailGetVo;
import com.cnatii.mom.report.vo.query.AccountingDetailQueryVo;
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
 * 核算明细表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/accounting-detail")
@Tag(name = "核算明细表")
public class AccountingDetailController {

    @Resource
    private AccountingDetailBiz biz;

    @Resource
    private AccountingDetailService service;

    /**
     * 生成核算明细表
     *
     * @param postAccountingDetailVo 生成核算明细表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增核算明细表")
    public RestResult<String> add(@RequestBody @Valid AccountingDetailPostVo postAccountingDetailVo) {

        // 1、新增处理
        AccountingDetailAddDto addDto = AccountingDetailMapper.INSTANCE.postVo2Dto(postAccountingDetailVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新核算明细表
     *
     * @param putAccountingDetailVo 更新核算明细表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新核算明细表")
    public RestResult<String> update(@RequestBody @Valid AccountingDetailPutVo putAccountingDetailVo) {

        // 1、更新处理
        AccountingDetailModifyDto modifyDto = AccountingDetailMapper.INSTANCE.putVo2Dto(putAccountingDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除核算明细表
     *
     * @param id 核算明细表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除核算明细表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询核算明细表列表
     *
     * @param queryAccountingDetailVo 查询核算明细表vo
     * @return 核算明细表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询核算明细表列表")
    public RestResult<List<AccountingDetailGetVo>> queryPage(@RequestBody @Valid AccountingDetailQueryVo queryAccountingDetailVo) {

        //1、信息转换处理
        AccountingDetailQueryDto queryAccountingDetailDto = AccountingDetailMapper.INSTANCE.queryVo2Dto(queryAccountingDetailVo);

        //2、查询处理
        PageInfo<AccountingDetailViewDto> pageInfo = service.queryAccountingDetailPage(queryAccountingDetailDto);

        List<AccountingDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = AccountingDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询核算明细表列表（不分页）
     *
     * @param queryAccountingDetailVo 查询核算明细表vo
     * @return 核算明细表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询核算明细表列表")
    public RestResult<List<AccountingDetailGetVo>> queryList(@RequestBody @Valid AccountingDetailQueryVo queryAccountingDetailVo) {

        //1、信息转换处理
        AccountingDetailQueryDto queryAccountingDetailDto = AccountingDetailMapper.INSTANCE.queryVo2Dto(queryAccountingDetailVo);

        //2、查询处理
        List<AccountingDetail> viewDtoList = biz.queryList(queryAccountingDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AccountingDetailGetVo> getVoList = AccountingDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询核算明细表详情
     *
     * @param id 核算明细表ID
     * @return 核算明细表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据核算明细表ID查询核算明细表详情")
    public RestResult<AccountingDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        AccountingDetail viewAccountingDetailDto = biz.queryById(id);
        if (viewAccountingDetailDto == null) {
            return RestResult.success(null);
        }

        AccountingDetailGetVo getAccountingDetailVo = AccountingDetailMapper.INSTANCE.entity2Vo(viewAccountingDetailDto);
        return RestResult.success(getAccountingDetailVo);
    }


    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入表格")
    public RestResult<String> importExcel(@RequestPart("file") MultipartFile file) {
        service.importExcel(file);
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
    public void exportExcel(AccountingDetailQueryVo queryVo, HttpServletResponse response) {
        AccountingDetailQueryDto queryDto = AccountingDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcel(queryDto, response);
    }


    @PostMapping("/dataMatching")
    @Operation(summary = "数据匹配")
    public RestResult<String> dataMatching(@RequestBody AccountingDetailQueryVo queryVo) {
        AccountingDetailQueryDto queryDto = AccountingDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        service.dataMatching(queryDto);
        return RestResult.success("数据匹配成功");
    }

}
